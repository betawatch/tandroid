// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public interface wff {
    void onError(yff yffVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(al alVar);

    void onSeekFinished(al alVar);

    void onSeekStarted(al alVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
