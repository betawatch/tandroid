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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vg0 extends View {
    public vmd H;
    private Path I;
    public ColorMatrixColorFilter J;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public pn e;
    public ColorFilter f;
    public je0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public vg0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver d = d();
        this.a = d;
        d.q1 = 0.0f;
        d.C1 = true;
        d.k1 = new tg0(this, (byte) 0);
    }

    public final void b() {
        Bitmap m;
        if (!this.r || this.b.m() != null || this.a.m() == null || (m = this.a.m()) == null || m.isRecycled()) {
            return;
        }
        this.b.e0(Utilities.D(m, false));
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
        float M = this.H.c + an.M(18.0f);
        float M2 = an.M(28.0f);
        float f = (measuredWidth - M) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = an.P;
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
        this.H.c(f + an.M(9.0f), f2, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final void f() {
        if (this.r) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.f0(null);
            b();
        }
    }

    public final void g(TLObject tLObject, je0 je0Var) {
        this.a.T(tLObject, je0Var, null);
        f();
    }

    public pn getAnimatedEmojiDrawable() {
        return this.e;
    }

    public je0 getAvatarDrawable() {
        je0 je0Var = this.h;
        if (je0Var != null) {
            return je0Var;
        }
        je0 je0Var2 = new je0((bqd) null);
        this.h = je0Var2;
        return je0Var2;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.a1;
    }

    public final void h(int i, long j, mz5 mz5Var, mz5 mz5Var2, Object obj, String str, String str2, String str3) {
        this.a.Y(mz5Var, str, mz5Var2, str2, null, j, str3, obj, i);
        f();
    }

    public final void j(mz5 mz5Var, String str, mz5 mz5Var2, String str2, int i, Object obj) {
        l(mz5Var, str, mz5Var2, str2, null, null, i, obj);
    }

    public final void k(mz5 mz5Var, String str, mz5 mz5Var2, String str2, Drawable drawable, Object obj) {
        this.a.X(mz5Var, str, mz5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        f();
    }

    public final void l(mz5 mz5Var, String str, mz5 mz5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.Y(mz5Var, str, mz5Var2, str2, drawable, i, str3, obj, 0);
        f();
    }

    public final void m(mz5 mz5Var, String str, Drawable drawable, Object obj) {
        l(mz5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void o(mz5 mz5Var, String str, String str2, Drawable drawable, Object obj) {
        l(mz5Var, str, null, null, drawable, str2, 0, obj);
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
        pn pnVar = this.e;
        if (pnVar != null) {
            pnVar.b(this);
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
        pn pnVar = this.e;
        if (pnVar != null) {
            pnVar.o(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        ColorFilter colorFilter;
        pn pnVar = this.e;
        ImageReceiver imageReceiver = pnVar != null ? pnVar.k : this.a;
        if (imageReceiver != null) {
            if (pnVar != null && (colorFilter = this.f) != null) {
                pnVar.setColorFilter(colorFilter);
            }
            int i2 = this.c;
            if (i2 == -1 || (i = this.d) == -1) {
                imageReceiver.h0(0.0f, 0.0f, getWidth(), getHeight());
                if (this.s) {
                    this.b.h0(0.0f, 0.0f, getWidth(), getHeight());
                }
            } else if (this.w) {
                imageReceiver.h0(0.0f, 0.0f, i2, i);
                if (this.s) {
                    this.b.h0(0.0f, 0.0f, this.c, this.d);
                }
            } else {
                float width = (getWidth() - this.c) / 2;
                int height = getHeight();
                imageReceiver.h0(width, (height - r3) / 2, this.c, this.d);
                if (this.s) {
                    ImageReceiver imageReceiver2 = this.b;
                    float width2 = (getWidth() - this.c) / 2;
                    int height2 = getHeight();
                    imageReceiver2.h0(width2, (height2 - r4) / 2, this.c, this.d);
                }
            }
            imageReceiver.g(canvas);
            if (this.s) {
                this.b.g(canvas);
            }
        }
    }

    public final void p(String str, String str2, Drawable drawable) {
        l(mz5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(mz5 mz5Var, String str, Drawable drawable, Object obj) {
        l(mz5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.n0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.n0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(pn pnVar) {
        pn pnVar2 = this.e;
        if (pnVar2 == pnVar) {
            return;
        }
        if (this.n && pnVar2 != null) {
            pnVar2.o(this);
        }
        this.e = pnVar;
        if (this.n && pnVar != null) {
            pnVar.b(this);
        }
        invalidate();
    }

    public void setAspectFit(boolean z) {
        this.a.V0 = z;
    }

    public void setBlurAllowed(boolean z) {
        if (this.n) {
            ujd.b("You should call setBlurAllowed(...) only when detached!");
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
        this.H = new vmd(charSequence, 16.5f, an.o());
        if (this.J == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            an.h(colorMatrix, -0.2f);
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
            ujd.b("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
            return;
        }
        this.r = z;
        if (!z) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.f0(null);
        }
        b();
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.a.e0(bitmap);
        f();
    }

    public void setImageDrawable(Drawable drawable) {
        this.a.f0(drawable);
        f();
    }

    public void setImageResource(int i) {
        this.a.f0(getResources().getDrawable(i));
        invalidate();
        f();
    }

    public void setLayerNum(int i) {
        this.a.l0(i);
    }

    public void setRoundRadius(int i) {
        this.a.p0(i);
        if (this.s) {
            this.b.p0(i);
        }
        invalidate();
    }

    public final void t(int i, int i2, int i3, int i4) {
        this.a.q0(i, i2, i3, i4);
        if (this.s) {
            this.b.q0(i, i2, i3, i4);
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
