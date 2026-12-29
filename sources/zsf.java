// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zsf extends ly4 {
    public final /* synthetic */ btf m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsf(btf btfVar, Context context) {
        super(context, 1, 4);
        this.m0 = btfVar;
    }

    @Override // ly4
    public final void h() {
        btf btfVar = this.m0;
        if (btfVar.e == this) {
            btfVar.h();
        }
    }

    @Override // ly4, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        super.onSurfaceTextureAvailable(surfaceTexture, round, round);
    }

    @Override // ly4, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        this.H = round;
        this.y = round;
    }

    @Override // ly4, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int round = Math.round(Math.min(getWidth(), getHeight()) * 3.5f);
        if (round > 0) {
            surfaceTexture.setDefaultBufferSize(round, round);
        }
    }

    @Override // ly4, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.m0.y && super.onTouchEvent(motionEvent);
    }
}
