package com.itera.pam.p10

actual fun geminiApiKey(): String = System.getenv("GEMINI_API_KEY").orEmpty()