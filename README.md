# MIHU — Project ECLIPSE

Native Android AI companion and personal assistant.

## Project principles
- Kotlin + Jetpack Compose native Android application.
- Gemini is the only conversational AI provider.
- API credentials must never be committed to this repository or embedded in the APK.
- User-controlled permissions for microphone, camera, gallery, overlay, notifications, and screen capture.
- Transparent Android system consent for screen capture and other protected capabilities.
- Persistent user-editable memory stored separately from Gemini prompts.
- No covert monitoring, hidden background access, or unconfirmed external actions.

## Build
The Android app will be built with Gradle and GitHub Actions. A release APK will only be described as ready after a successful build and artifact verification.

## Planned modules
- Native chat and voice interface
- Gemini client through a secure backend
- Local conversation and memory store
- Permission-aware floating assistant
- User-initiated camera and screen sharing
- Android intents for supported app and website launching
- Opt-in daily check-in notifications
- Task planner with confirmation gates for external or sensitive actions

## Status
Project initialization started. Features will be implemented and validated incrementally; unsupported or unimplemented features will be clearly identified.
