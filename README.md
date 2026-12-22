# DocuMind – AI-Powered PDF Reader

DocuMind is an AI-powered Android application that allows users to upload PDF documents and ask questions about their content. It uses Retrieval-Augmented Generation (RAG) to retrieve relevant information from uploaded documents and generate context-aware answers.

The project combines native Android development with a Python-based AI backend.

## Features

- **PDF Upload:** Select and upload PDF documents from your device.
- **AI-Powered Question Answering:** Ask natural-language questions about uploaded documents.
- **Context-Aware Responses:** Retrieve relevant document content to generate answers.
- **Source References:** Display the source filename and page number associated with answers.
- **Cloud Backend:** Communicate with a remotely hosted FastAPI backend.
- **Asynchronous Operations:** Handle network requests using Kotlin Coroutines.

## Tech Stack

### Android Application
- Kotlin
- Jetpack Compose
- Material 3
- MVVM Architecture
- Retrofit
- OkHttp
- Kotlin Coroutines
- StateFlow

### AI Backend
- Python
- FastAPI
- Google Gemini API
- Gemini Embeddings
- NumPy
- PyPDF
- Neon PostgreSQL
- Render

## Architecture

The Android application follows the MVVM architecture with a separation of responsibilities across the following layers:

```text
com.example.documind
│
├── data
│   ├── remote
│   │   ├── DocuMindApi
│   │   ├── RetrofitClient
│   │   └── model
│   ├── repository
│   │   └── DocuMindRepository
│   └── utils
│       └── PdfUploadHelper
│
├── ui
│   ├── screens
│   │   └── HomeScreen
│   ├── theme
│   └── viewmodel
│       ├── DocuMindViewModel
│       └── DocuMindViewModelFactory
│
└── MainActivity
```

**Layer responsibilities:**

- **UI Layer:** Displays the application interface using Jetpack Compose.
- **ViewModel:** Manages UI state, loading indicators, and application operations.
- **Repository:** Acts as the data-access layer between the ViewModel and API.
- **Remote Data Source:** Handles HTTP communication using Retrofit.
- **Models:** Represent API request and response data.

## AI Processing Workflow

1. User selects a PDF document.
2. Android uploads the PDF to the FastAPI backend.
3. The backend extracts text from the document.
4. Document text is divided into smaller chunks.
5. Gemini generates embeddings for the document chunks.
6. Embeddings and document information are stored in PostgreSQL.
7. User submits a question through the Android application.
8. The backend retrieves relevant document chunks using vector similarity.
9. Gemini generates an answer using the retrieved context.
10. The answer and source references are returned to the Android application.

## Backend Integration

The Android application communicates with the following REST API endpoints:

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/upload-pdf` | Upload and process a PDF |
| POST | `/ask` | Ask questions about uploaded documents |

**Backend URL:**  
https://documind-backend-nwbw.onrender.com

**Backend Repository:**  
https://github.com/Vaishnavi22222/DocuMind-Backend

## Getting Started

### Prerequisites

- Android Studio
- JDK compatible with the project's Gradle configuration
- Android device or emulator
- Internet connection

### Installation

1. Clone the repository:

```bash
git clone <YOUR_ANDROID_REPOSITORY_URL>
```

2. Open the project in Android Studio.

3. Allow Gradle synchronization to complete.

4. Run the application on an Android device or emulator.

The application is configured to communicate with the deployed backend.

## Screenshots

Screenshots of the application will be added here.

## Future Improvements

- Support for multiple PDF documents.
- Improved document management.
- Chat history and conversation management.
- Streaming AI responses.
- Enhanced error handling and retry mechanisms.
- Improved document search and retrieval.

## Author

Developed as a personal project to explore Android development, AI integration, and Retrieval-Augmented Generation (RAG).