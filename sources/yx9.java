// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yx9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ hy9 a;

    public yx9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        hy9 hy9Var = this.a;
        hy9Var.r0 = surface;
        hy9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        hy9 hy9Var = this.a;
        Surface surface = hy9Var.r0;
        hy9Var.r0 = null;
        se6 se6Var = new se6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!hy9Var.s0 || sharedInstance == null) {
            hy9Var.s0 = false;
            se6Var.run();
        } else {
            hy9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, se6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        hy9 hy9Var = this.a;
        if (hy9Var.u0) {
            return;
        }
        hy9Var.u0 = true;
        ul.r(hy9Var.M0);
        hy9Var.w.setVisibility(8);
        hy9Var.x.setVisibility(8);
        hy9Var.p();
        hy9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
