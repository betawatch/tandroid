// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w7a implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ f8a a;

    public w7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        f8a f8aVar = this.a;
        f8aVar.u0 = surface;
        f8aVar.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        f8a f8aVar = this.a;
        Surface surface = f8aVar.u0;
        f8aVar.u0 = null;
        hn6 hn6Var = new hn6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!f8aVar.v0 || sharedInstance == null) {
            f8aVar.v0 = false;
            hn6Var.run();
        } else {
            f8aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, hn6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        f8a f8aVar = this.a;
        if (f8aVar.x0) {
            return;
        }
        f8aVar.x0 = true;
        cn.r(f8aVar.P0);
        f8aVar.w.setVisibility(8);
        f8aVar.x.setVisibility(8);
        f8aVar.p();
        f8aVar.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
