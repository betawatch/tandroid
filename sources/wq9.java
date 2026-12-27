// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wq9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ po0 a;
    public final /* synthetic */ ar9 b;

    public wq9(ar9 ar9Var, po0 po0Var) {
        this.b = ar9Var;
        this.a = po0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ar9 ar9Var = this.b;
            if (ar9Var.d == null) {
                yq9 yq9Var = new yq9(ar9Var, surfaceTexture, this.a);
                ar9Var.d = yq9Var;
                yq9Var.n = i;
                yq9Var.r = i2;
                ar9Var.i();
                ar9Var.post(new vq9(this, (byte) 1));
                cd8 cd8Var = ar9Var.c;
                if (cd8Var.v) {
                    cd8Var.f.f(new ad8(cd8Var, cd8Var.w, (byte) 0));
                    cd8Var.w = null;
                    cd8Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ar9 ar9Var = this.b;
        if (ar9Var.d != null && !ar9Var.H) {
            cd8 cd8Var = ar9Var.c;
            cd8Var.f.f(new n18(cd8Var, new vq9(this, (byte) 2), (byte) 15));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ar9 ar9Var = this.b;
        yq9 yq9Var = ar9Var.d;
        if (yq9Var == null) {
            return;
        }
        yq9Var.n = i;
        yq9Var.r = i2;
        ar9Var.i();
        yq9 yq9Var2 = ar9Var.d;
        yq9Var2.postRunnable(yq9Var2.x);
        ar9Var.d.postRunnable(new vq9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
