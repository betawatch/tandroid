// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public interface zmc {
    void onError(bnc bncVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ck ckVar);

    void onSeekFinished(ck ckVar);

    void onSeekStarted(ck ckVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
