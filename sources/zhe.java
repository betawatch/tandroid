// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zhe extends TextureView implements TextureView.SurfaceTextureListener {
    public cke a;
    public co4 b;
    public final nm9 c;
    public int d;
    public int e;
    public uqb f;
    public yhe h;
    public int n;
    public int r;
    public po0 s;

    public zhe(cke ckeVar, Context context) {
        super(context);
        this.c = new nm9();
        this.a = ckeVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        nm9 nm9Var = this.c;
        nm9Var.a = f;
        nm9Var.b = f2;
        nm9Var.c = f3;
        nm9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        uo0 uo0Var;
        co4 co4Var = this.b;
        if (co4Var == null || (uo0Var = co4Var.M) == null) {
            return null;
        }
        synchronized (uo0Var.n) {
            if (uo0Var.q) {
                return uo0Var.p;
            }
            return null;
        }
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        if (this.b != null || surfaceTexture == null || this.a == null) {
            return;
        }
        co4 co4Var = new co4(surfaceTexture, new tjd((Object) this, (byte) 21), this.f, this.s, i, i2);
        this.b = co4Var;
        co4Var.f(this.n, this.r);
        co4 co4Var2 = this.b;
        po0 po0Var = this.s;
        uo0 uo0Var = co4Var2.M;
        if (uo0Var != null) {
            po0 po0Var2 = uo0Var.t;
            if (po0Var2 != null && po0Var2.m != null) {
                po0Var2.m = null;
            }
            uo0Var.t = po0Var;
            if (po0Var != null && po0Var.m != uo0Var) {
                po0Var.m = uo0Var;
                po0Var.d();
            }
        }
        int i4 = this.d;
        byte b = 0;
        if (i4 != 0 && (i3 = this.e) != 0) {
            co4 co4Var3 = this.b;
            co4Var3.getClass();
            co4Var3.postRunnable(new zn4(co4Var3, i4, i3, b));
        }
        this.b.b(true, true, false);
        yhe yheVar = this.h;
        if (yheVar != null) {
            yheVar.a(this.b);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        co4 co4Var = this.b;
        if (co4Var == null) {
            return true;
        }
        co4Var.postRunnable(new ao4(co4Var, (byte) 0));
        this.b = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        co4 co4Var = this.b;
        if (co4Var != null) {
            co4Var.postRunnable(new zn4(co4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new u6e(this, (byte) 11));
        }
    }

    public void setDelegate(yhe yheVar) {
        this.h = yheVar;
        co4 co4Var = this.b;
        if (co4Var != null) {
            if (yheVar == null) {
                co4Var.c(null);
            } else {
                yheVar.a(co4Var);
            }
        }
    }

    public void setHDRInfo(uqb uqbVar) {
        this.f = uqbVar;
        co4 co4Var = this.b;
        if (co4Var != null) {
            co4Var.postRunnable(new dn4(co4Var, uqbVar, (byte) 5));
        }
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        co4 co4Var = this.b;
        if (co4Var != null) {
            int width = getWidth();
            int height = getHeight();
            uo0 uo0Var = co4Var.M;
            if (uo0Var != null) {
                Matrix matrix2 = uo0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                uo0Var.c(matrix2);
                co4Var.b(false, false, false);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
