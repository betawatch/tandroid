// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ycd extends m15 {
    public final /* synthetic */ add m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ycd(add addVar, Context context) {
        super(context, 1, 4);
        this.m0 = addVar;
    }

    @Override // m15
    public final void h() {
        add addVar = this.m0;
        if (addVar.e == this) {
            addVar.h();
        }
    }

    @Override // m15, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        super.onSurfaceTextureAvailable(surfaceTexture, round, round);
    }

    @Override // m15, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        this.H = round;
        this.y = round;
    }

    @Override // m15, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int round = Math.round(Math.min(getWidth(), getHeight()) * 3.5f);
        if (round > 0) {
            surfaceTexture.setDefaultBufferSize(round, round);
        }
    }

    @Override // m15, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.m0.y && super.onTouchEvent(motionEvent);
    }
}
