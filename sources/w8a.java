// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w8a implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ f9a a;

    public w8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        f9a f9aVar = this.a;
        f9aVar.u0 = surface;
        f9aVar.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        f9a f9aVar = this.a;
        Surface surface = f9aVar.u0;
        f9aVar.u0 = null;
        kn6 kn6Var = new kn6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!f9aVar.v0 || sharedInstance == null) {
            f9aVar.v0 = false;
            kn6Var.run();
        } else {
            f9aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, kn6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        f9a f9aVar = this.a;
        if (f9aVar.x0) {
            return;
        }
        f9aVar.x0 = true;
        cn.r(f9aVar.P0);
        f9aVar.w.setVisibility(8);
        f9aVar.x.setVisibility(8);
        f9aVar.p();
        f9aVar.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
