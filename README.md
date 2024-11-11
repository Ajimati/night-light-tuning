# night-light-tuning

Helps you pick a match threshold for the residents from your own photos instead of guessing.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- [ ] Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- [ ] Plug in an arm64 phone and run the `app` configuration.
- [ ] Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## Questions

### Why check a face if you read plates?

Plates tell you which car, not which person. This is the second factor for the cases where that matters.

### What does equal-error mean?

The point where false accepts and false rejects are about equal. It is a neutral starting value, not a final answer.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Nothing in this project makes a network call.

### Is this production ready?

Still being filled in. The roadmap below is what I intend to do next.

## Files

- `(unit test) TunerMathTest.kt`
- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Tuner.kt`
- `TunerMath.kt`
- `Ui.kt`

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
