// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ye9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ nn0 a;
    public final /* synthetic */ cf9 b;

    public ye9(cf9 cf9Var, nn0 nn0Var) {
        this.b = cf9Var;
        this.a = nn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            cf9 cf9Var = this.b;
            if (cf9Var.d == null) {
                af9 af9Var = new af9(cf9Var, surfaceTexture, this.a);
                cf9Var.d = af9Var;
                af9Var.n = i;
                af9Var.r = i2;
                cf9Var.i();
                cf9Var.post(new xe9(this, (byte) 1));
                q38 q38Var = cf9Var.c;
                if (q38Var.v) {
                    q38Var.f.f(new o38(q38Var, q38Var.w, (byte) 0));
                    q38Var.w = null;
                    q38Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        cf9 cf9Var = this.b;
        if (cf9Var.d != null && !cf9Var.H) {
            q38 q38Var = cf9Var.c;
            q38Var.f.f(new dr7(q38Var, new xe9(this, (byte) 2), (byte) 20));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        cf9 cf9Var = this.b;
        af9 af9Var = cf9Var.d;
        if (af9Var == null) {
            return;
        }
        af9Var.n = i;
        af9Var.r = i2;
        cf9Var.i();
        af9 af9Var2 = cf9Var.d;
        af9Var2.postRunnable(af9Var2.x);
        cf9Var.d.postRunnable(new xe9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
