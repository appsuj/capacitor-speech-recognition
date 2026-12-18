package app.capgo.speechrecognition;

import android.content.Intent;
import android.speech.ModelDownloadListener;
import android.speech.SpeechRecognizer;
import java.util.concurrent.Executor;

/**
 * API 34-only speech model download bridge.
 *
 * Keep references to ModelDownloadListener out of SpeechRecognitionPlugin so
 * Android 13 can load the plugin class without resolving an API 34 type.
 */
final class Api34ModelDownload {

    interface Callback {
        void onSuccess();

        void onScheduled();

        void onError(int error);
    }

    private Api34ModelDownload() {}

    static void trigger(SpeechRecognizer recognizer, Intent intent, Executor executor, Callback callback) {
        recognizer.triggerModelDownload(
            intent,
            executor,
            new ModelDownloadListener() {
                @Override
                public void onProgress(int completedPercent) {}

                @Override
                public void onSuccess() {
                    callback.onSuccess();
                }

                @Override
                public void onScheduled() {
                    callback.onScheduled();
                }

                @Override
                public void onError(int error) {
                    callback.onError(error);
                }
            }
        );
    }
}
