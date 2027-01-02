// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface ynf {
    void onError(aof aofVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(cl clVar);

    void onSeekFinished(cl clVar);

    void onSeekStarted(cl clVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
