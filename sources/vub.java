// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vub implements atb {
    public atb a;
    public final SparseIntArray b = new SparseIntArray();
    public final Paint c = new Paint(3);
    public final Paint d = new Paint(3);
    public final Paint e;
    public final TextPaint f;
    public final TextPaint g;
    public final TextPaint h;
    public Bitmap i;
    public BitmapShader j;
    public Matrix k;
    public final /* synthetic */ uvb l;
    public final /* synthetic */ uvb m;

    public vub(uvb uvbVar) {
        this.m = uvbVar;
        this.l = uvbVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(gl.M(Math.max(16, wja.S0) - 2));
        textPaint2.setTextSize(gl.M(Math.max(16, wja.S0) - 2));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint3.setTypeface(gl.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = etb.cd;
        int i2 = i(i);
        int i3 = i(etb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof tk7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && wja.o() != 0 && mb6.e(32)) {
            Bitmap bitmap = z ? ((tk7) drawable).k : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
            if (this.i != bitmap) {
                this.i = bitmap;
                Bitmap bitmap2 = this.i;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.j = new BitmapShader(bitmap2, tileMode, tileMode);
                if (this.k == null) {
                    this.k = new Matrix();
                }
            }
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.h.setColor(-1);
        } else {
            this.i = null;
            this.j = null;
            int i4 = etb.Zc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(etb.ad);
        }
        Paint paint = this.c;
        paint.setColor(i2);
        Paint paint2 = this.d;
        paint2.setColor(i3);
        if (this.j == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            paint.setColorFilter(null);
            paint.setShader(null);
            paint2.setColorFilter(null);
            paint2.setShader(null);
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        if (z) {
            if (((tk7) drawable).q >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                gl.m2(colorMatrix, b() ? 0.97f : 0.92f);
                gl.h(colorMatrix, b() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                gl.m2(colorMatrix, b() ? 0.4f : 0.8f);
                gl.h(colorMatrix, b() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            gl.m2(colorMatrix, b() ? 0.9f : 0.84f);
            gl.h(colorMatrix, b() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((tk7) drawable).q;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                gl.m2(colorMatrix, 0.97f);
                gl.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                gl.m2(colorMatrix, 0.35f);
                gl.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            gl.m2(colorMatrix, 0.97f);
            gl.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(or7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        gl.m2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(or7.d4);
    }

    @Override // atb
    public final boolean b() {
        mvb mvbVar = this.m.r1;
        if (mvbVar != null) {
            return mvbVar.b();
        }
        mvb mvbVar2 = this.l.r1;
        if (mvbVar2 != null) {
            return mvbVar2.b();
        }
        atb atbVar = this.a;
        return atbVar != null ? atbVar.b() : etb.I.o();
    }

    @Override // atb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            etb.q(f, f2, i, i2);
        } else {
            etb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // atb
    public final ColorFilter d() {
        return etb.v3;
    }

    @Override // atb
    public final Paint e(String str) {
        str.getClass();
        switch (str) {
            case "paintChatActionText2":
                return this.g;
            case "paintChatActionBackground":
                return this.c;
            case "paintChatBotButton":
                return this.h;
            case "paintChatActionBackgroundDarken":
                return this.e;
            case "paintChatActionBackgroundSelected":
                return this.d;
            case "paintChatActionText":
                return this.f;
            default:
                atb atbVar = this.a;
                return atbVar != null ? atbVar.e(str) : etb.T0(str);
        }
    }

    @Override // atb
    public final boolean f() {
        return wja.D0;
    }

    @Override // atb
    public final int g(int i) {
        return i(i);
    }

    @Override // atb
    public final Drawable getDrawable(String str) {
        atb atbVar = this.a;
        return atbVar != null ? atbVar.getDrawable(str) : etb.P0(str);
    }

    @Override // atb
    public final boolean h() {
        atb atbVar = this.a;
        return atbVar != null ? atbVar.h() : etb.b1();
    }

    @Override // atb
    public final int i(int i) {
        atb atbVar = this.a;
        return atbVar != null ? atbVar.i(i) : etb.w0(null, i, false);
    }

    @Override // atb
    public final int k(int i) {
        atb atbVar = this.a;
        return atbVar != null ? atbVar.k(i) : i(i);
    }

    @Override // atb
    public final void j(int i, int i2) {
    }
}
