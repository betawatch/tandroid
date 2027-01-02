// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xlf extends TextureView implements TextureView.SurfaceTextureListener {
    public aof a;
    public jg4 b;
    public final z69 c;
    public int d;
    public int e;
    public r5b f;
    public wlf h;
    public int n;
    public int r;
    public kn0 s;

    public xlf(aof aofVar, Context context) {
        super(context);
        this.c = new z69();
        this.a = aofVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        z69 z69Var = this.c;
        z69Var.a = f;
        z69Var.b = f2;
        z69Var.c = f3;
        z69Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        pn0 pn0Var;
        jg4 jg4Var = this.b;
        if (jg4Var == null || (pn0Var = jg4Var.M) == null) {
            return null;
        }
        synchronized (pn0Var.n) {
            if (pn0Var.q) {
                return pn0Var.p;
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
        jg4 jg4Var = new jg4(surfaceTexture, new d4b((Object) this, (byte) 27), this.f, this.s, i, i2);
        this.b = jg4Var;
        jg4Var.f(this.n, this.r);
        jg4 jg4Var2 = this.b;
        kn0 kn0Var = this.s;
        pn0 pn0Var = jg4Var2.M;
        if (pn0Var != null) {
            kn0 kn0Var2 = pn0Var.t;
            if (kn0Var2 != null && kn0Var2.m != null) {
                kn0Var2.m = null;
            }
            pn0Var.t = kn0Var;
            if (kn0Var != null && kn0Var.m != pn0Var) {
                kn0Var.m = pn0Var;
                kn0Var.d();
            }
        }
        int i4 = this.d;
        byte b = 0;
        if (i4 != 0 && (i3 = this.e) != 0) {
            jg4 jg4Var3 = this.b;
            jg4Var3.getClass();
            jg4Var3.postRunnable(new gg4(jg4Var3, i4, i3, b));
        }
        this.b.b(true, true, false);
        wlf wlfVar = this.h;
        if (wlfVar != null) {
            wlfVar.a(this.b);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        jg4 jg4Var = this.b;
        if (jg4Var == null) {
            return true;
        }
        jg4Var.postRunnable(new hg4(jg4Var, (byte) 0));
        this.b = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        jg4 jg4Var = this.b;
        if (jg4Var != null) {
            jg4Var.postRunnable(new gg4(jg4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new t9f(this, (byte) 17));
        }
    }

    public void setDelegate(wlf wlfVar) {
        this.h = wlfVar;
        jg4 jg4Var = this.b;
        if (jg4Var != null) {
            if (wlfVar == null) {
                jg4Var.c(null);
            } else {
                wlfVar.a(jg4Var);
            }
        }
    }

    public void setHDRInfo(r5b r5bVar) {
        this.f = r5bVar;
        jg4 jg4Var = this.b;
        if (jg4Var != null) {
            jg4Var.postRunnable(new of4(jg4Var, r5bVar, (byte) 5));
        }
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        jg4 jg4Var = this.b;
        if (jg4Var != null) {
            int width = getWidth();
            int height = getHeight();
            pn0 pn0Var = jg4Var.M;
            if (pn0Var != null) {
                Matrix matrix2 = pn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                pn0Var.c(matrix2);
                jg4Var.b(false, false, false);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
