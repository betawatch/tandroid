// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public interface y0d {
    void onError(a1d a1dVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(pl plVar);

    void onSeekFinished(pl plVar);

    void onSeekStarted(pl plVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
