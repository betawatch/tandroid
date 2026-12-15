// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wz9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ f0a a;

    public wz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        f0a f0aVar = this.a;
        f0aVar.r0 = surface;
        f0aVar.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        f0a f0aVar = this.a;
        Surface surface = f0aVar.r0;
        f0aVar.r0 = null;
        xg6 xg6Var = new xg6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!f0aVar.s0 || sharedInstance == null) {
            f0aVar.s0 = false;
            xg6Var.run();
        } else {
            f0aVar.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, xg6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        f0a f0aVar = this.a;
        if (f0aVar.u0) {
            return;
        }
        f0aVar.u0 = true;
        bm.r(f0aVar.M0);
        f0aVar.w.setVisibility(8);
        f0aVar.x.setVisibility(8);
        f0aVar.p();
        f0aVar.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
