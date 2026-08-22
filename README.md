BudgetAI 

API inteligente para gerenciar finanças pessoais através de comandos de áudio.

Tecnologias
* Java 21
* Spring Boot 3
* Spring AI
* Groq Cloud (Whisper Large v3)
* PostgreSQL

Endpoints

| Método | URL | Descrição |
| :--- | :--- | :--- |
| `POST` | `/audio/processar` | Recebe arquivo de áudio (`.wav`/`.mp3`), transcreve e salva a transação |

Como rodar

1. Clone o repositório
2. Configure a chave da Groq em `application.properties`
3. Execute a classe `BudgetAiApplication`
4. Envie uma requisição no Postman para `http://localhost:8080/audio/processar`

Exemplo de envio (form-data)

* **Key:** `file` (tipo File)
* **Value:** `audio.wav` *(fala gravada: "Adicione 100 reais de restaurante como despesa")*

Exemplo de resposta

```text
Transcrição: Adicione 100 reais de restaurante como despesa.
Status: Transação de R$ 100.0 (Restaurante) salva com sucesso!