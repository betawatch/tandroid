// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class yf6 implements oz9, TextureView.SurfaceTextureListener {
    public final om8 a;
    public volatile Surface b;
    public boolean c;

    public yf6(om8 om8Var) {
        this.a = om8Var;
        om8Var.setSurfaceTextureListener(this);
        SurfaceTexture surfaceTexture = om8Var.getSurfaceTexture();
        if (surfaceTexture != null) {
            this.b = new Surface(surfaceTexture);
        }
    }

    @Override // oz9
    public final boolean b() {
        return true;
    }

    public final void c(SurfaceTexture surfaceTexture) {
        if (this.c) {
            if (surfaceTexture != null) {
                jy9.I(this, new l66(surfaceTexture, (byte) 9));
            }
        } else {
            this.c = true;
            Surface surface = this.b;
            this.b = null;
            jy9.I(this, new xf6(surface, surfaceTexture, (byte) 1));
        }
    }

    @Override // oz9
    public final Surface getSurface() {
        return this.b;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.c) {
            return;
        }
        this.b = new Surface(surfaceTexture);
        jy9.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (this.c) {
            return false;
        }
        Surface surface = this.b;
        this.b = null;
        jy9.I(this, new xf6(surface, surfaceTexture, (byte) 0));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // oz9
    public final void a(int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
