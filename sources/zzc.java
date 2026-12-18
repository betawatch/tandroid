// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public interface zzc {
    void onError(b0d b0dVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(pk pkVar);

    void onSeekFinished(pk pkVar);

    void onSeekStarted(pk pkVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
