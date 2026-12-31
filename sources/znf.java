// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public interface znf {
    void onError(bof bofVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(cl clVar);

    void onSeekFinished(cl clVar);

    void onSeekStarted(cl clVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
