package com.springia.budget_ai.controller;

import com.springia.budget_ai.entity.Transaction;
import com.springia.budget_ai.service.TransactionService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/audio")
public class AudioController {

    private final OpenAiAudioTranscriptionModel transcriptionModel;
    private final ChatClient chatClient;
    private final TransactionService transactionService;

    public AudioController(OpenAiAudioTranscriptionModel transcriptionModel,
                           ChatClient.Builder chatClientBuilder,
                           TransactionService transactionService) {
        this.transcriptionModel = transcriptionModel;
        this.chatClient = chatClientBuilder.build();
        this.transactionService = transactionService;
    }

    @PostMapping(value = "/processar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> processarAudio(@RequestParam("file") MultipartFile file) throws IOException {
        // 1. Transcreve o áudio para texto
        ByteArrayResource resource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };
        String textoTranscrito = transcriptionModel.call(new AudioTranscriptionPrompt(resource)).getResult().getOutput();

        // 2. Processa a intenção com a IA sem dependência de Tool Calling
        String prompt = """
                Extraia a descrição e o valor da seguinte frase: "%s".
                Responda APENAS no formato: Descricao | Valor
                Exemplo: Restaurante | 100.0
                """.formatted(textoTranscrito);

        String respostaIA = chatClient.prompt().user(prompt).call().content();

        // 3. Salva a transação no banco de dados
        try {
            String[] partes = respostaIA.split("\\|");
            String descricao = partes[0].trim();
            Double valor = Double.parseDouble(partes[1].trim());

            Transaction t = new Transaction();
            t.setDescricao(descricao);
            t.setValor(valor);
            transactionService.salvar(t);

            return ResponseEntity.ok("Transcrição: " + textoTranscrito +
                    "\nStatus: Transação de R$ " + valor + " (" + descricao + ") salva com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.ok("Transcrição: " + textoTranscrito +
                    "\nResposta da IA: " + respostaIA);
        }
    }
}