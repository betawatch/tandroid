// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class vf0 extends View {
    public tre H;
    private Path I;
    public ColorMatrixColorFilter J;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public en e;
    public ColorFilter f;
    public md0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public vf0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver d = d();
        this.a = d;
        d.q1 = 0.0f;
        d.C1 = true;
        d.k1 = new tf0(this, (byte) 0);
    }

    public final void b() {
        Bitmap m;
        if (!this.r || this.b.m() != null || this.a.m() == null || (m = this.a.m()) == null || m.isRecycled()) {
            return;
        }
        this.b.d0(Utilities.E(m, false));
        invalidate();
    }

    public final void c() {
        this.a.f();
    }

    public ImageReceiver d() {
        return new ImageReceiver(this);
    }

    public final void e(Canvas canvas) {
        float measuredWidth;
        float measuredHeight;
        int i;
        if (this.H == null) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        int i2 = this.c;
        if (i2 == -1 || (i = this.d) == -1) {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        } else {
            measuredWidth = i2;
            measuredHeight = i;
        }
        float M = this.H.c + pm.M(18.0f);
        float M2 = pm.M(28.0f);
        float f = (measuredWidth - M) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = pm.P;
        float f3 = M2 / 2.0f;
        rectF.set(f, f2 - f3, M + f, f2 + f3);
        this.I.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.I);
        ImageReceiver imageReceiver = this.b;
        if (imageReceiver != null && this.s) {
            imageReceiver.r1 = this.J;
            float alpha = imageReceiver.getAlpha();
            this.b.setAlpha(1.0f);
            this.b.g(canvas);
            this.b.setAlpha(alpha);
            this.b.r1 = null;
        }
        this.H.c(f + pm.M(9.0f), f2, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final void g() {
        if (this.r) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.e0(null);
            b();
        }
    }

    public en getAnimatedEmojiDrawable() {
        return this.e;
    }

    public md0 getAvatarDrawable() {
        md0 md0Var = this.h;
        if (md0Var != null) {
            return md0Var;
        }
        md0 md0Var2 = new md0((ave) null);
        this.h = md0Var2;
        return md0Var2;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.a1;
    }

    public final void h(TLObject tLObject, md0 md0Var) {
        this.a.S(tLObject, md0Var, null);
        g();
    }

    public final void i(int i, long j, vo5 vo5Var, vo5 vo5Var2, Object obj, String str, String str2, String str3) {
        this.a.X(vo5Var, str, vo5Var2, str2, null, j, str3, obj, i);
        g();
    }

    public final void j(vo5 vo5Var, String str, vo5 vo5Var2, String str2, int i, Object obj) {
        l(vo5Var, str, vo5Var2, str2, null, null, i, obj);
    }

    public final void k(vo5 vo5Var, String str, vo5 vo5Var2, String str2, Drawable drawable, Object obj) {
        this.a.W(vo5Var, str, vo5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        g();
    }

    public final void l(vo5 vo5Var, String str, vo5 vo5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.X(vo5Var, str, vo5Var2, str2, drawable, i, str3, obj, 0);
        g();
    }

    public final void m(vo5 vo5Var, String str, Drawable drawable, Object obj) {
        l(vo5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void n(vo5 vo5Var, String str, String str2, Drawable drawable, Object obj) {
        l(vo5Var, str, null, null, drawable, str2, 0, obj);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        if (this.x) {
            this.a.H();
        }
        if (this.s) {
            this.b.H();
        }
        en enVar = this.e;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        if (this.x) {
            this.a.J();
        }
        if (this.s) {
            this.b.J();
        }
        en enVar = this.e;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        ColorFilter colorFilter;
        en enVar = this.e;
        ImageReceiver imageReceiver = enVar != null ? enVar.k : this.a;
        if (imageReceiver != null) {
            if (enVar != null && (colorFilter = this.f) != null) {
                enVar.setColorFilter(colorFilter);
            }
            int i2 = this.c;
            if (i2 == -1 || (i = this.d) == -1) {
                imageReceiver.g0(0.0f, 0.0f, getWidth(), getHeight());
                if (this.s) {
                    this.b.g0(0.0f, 0.0f, getWidth(), getHeight());
                }
            } else if (this.w) {
                imageReceiver.g0(0.0f, 0.0f, i2, i);
                if (this.s) {
                    this.b.g0(0.0f, 0.0f, this.c, this.d);
                }
            } else {
                float width = (getWidth() - this.c) / 2;
                int height = getHeight();
                imageReceiver.g0(width, (height - r3) / 2, this.c, this.d);
                if (this.s) {
                    ImageReceiver imageReceiver2 = this.b;
                    float width2 = (getWidth() - this.c) / 2;
                    int height2 = getHeight();
                    imageReceiver2.g0(width2, (height2 - r4) / 2, this.c, this.d);
                }
            }
            imageReceiver.g(canvas);
            if (this.s) {
                this.b.g(canvas);
            }
        }
    }

    public final void p(String str, String str2, Drawable drawable) {
        l(vo5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(vo5 vo5Var, String str, Drawable drawable, Object obj) {
        l(vo5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.m0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.m0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(en enVar) {
        en enVar2 = this.e;
        if (enVar2 == enVar) {
            return;
        }
        if (this.n && enVar2 != null) {
            enVar2.o(this);
        }
        this.e = enVar;
        if (this.n && enVar != null) {
            enVar.b(this);
        }
        invalidate();
    }

    public void setAspectFit(boolean z) {
        this.a.V0 = z;
    }

    public void setBlurAllowed(boolean z) {
        if (this.n) {
            fce.b("You should call setBlurAllowed(...) only when detached!");
            return;
        }
        this.s = z;
        if (z) {
            this.b = new ImageReceiver(null);
        }
    }

    public void setBlurredText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.H = null;
            return;
        }
        this.H = new tre(charSequence, 16.5f, pm.o());
        if (this.J == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            pm.h(colorMatrix, -0.2f);
            this.J = new ColorMatrixColorFilter(colorMatrix);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.a.r1 = colorFilter;
    }

    public void setEmojiColorFilter(ColorFilter colorFilter) {
        this.f = colorFilter;
        invalidate();
    }

    public void setHasBlur(boolean z) {
        if (z && !this.s) {
            fce.b("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
            return;
        }
        this.r = z;
        if (!z) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.e0(null);
        }
        b();
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.a.d0(bitmap);
        g();
    }

    public void setImageDrawable(Drawable drawable) {
        this.a.e0(drawable);
        g();
    }

    public void setImageResource(int i) {
        this.a.e0(getResources().getDrawable(i));
        invalidate();
        g();
    }

    public void setLayerNum(int i) {
        this.a.k0(i);
    }

    public void setRoundRadius(int i) {
        this.a.o0(i);
        if (this.s) {
            this.b.o0(i);
        }
        invalidate();
    }

    public final void t(int i, int i2, int i3, int i4) {
        this.a.p0(i, i2, i3, i4);
        if (this.s) {
            this.b.p0(i, i2, i3, i4);
        }
        invalidate();
    }

    public final void u(int i, int i2) {
        this.c = i;
        this.d = i2;
        invalidate();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a.s() || drawable == this.a.W || super.verifyDrawable(drawable);
    }
}
