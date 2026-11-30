// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yn9 extends sn9 {
    public final TL_iv.pageBlockDetails Z;
    public final vo9 a0;
    public final vo9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public w41 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public yn9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(wo9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        vo9 vo9Var = new vo9(wo9Var, spannableStringBuilder, b00.d(16.0f, this.c - hl.M(53.0f), 0));
        this.a0 = vo9Var;
        this.b0 = new vo9[]{vo9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(xrb.v0(wo9Var.D() ? xrb.vl : xrb.ul, wo9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // sn9
    public final void C(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        wo9 wo9Var = this.a;
        rect.set(i4 - wo9Var.S, i3, (wo9Var.C + wo9Var.T) - rect2.right, j0() + i3);
    }

    @Override // sn9
    public final int D() {
        return 1;
    }

    @Override // sn9
    public final CharSequence E() {
        return xd6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // sn9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? sn9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(xd6.M0(2131753972, null), ", ", xd6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // sn9
    public final int K() {
        return L();
    }

    @Override // sn9
    public final int L() {
        Rect rect = this.b;
        return hl.M(16.0f) + this.a0.r() + hl.M(53.0f) + rect.left + rect.right;
    }

    @Override // sn9
    public final iqb[] N() {
        return this.b0;
    }

    @Override // sn9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // sn9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // sn9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        w41 w41Var = this.e0;
        float a = w41Var != null ? w41Var.a(0.02f) : 1.0f;
        wo9 wo9Var = this.a;
        float f = -wo9Var.S;
        int i = wo9Var.C + wo9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int v0 = xrb.v0(wo9Var.D() ? xrb.vl : xrb.ul, wo9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(hl.O(22.6f) + f, hl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(hl.M(53.0f) + f, hl.M(14.0f));
        vo9 vo9Var = this.a0;
        vo9Var.d(canvas, vo9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || wo9Var.s) {
            return;
        }
        int v02 = xrb.v0(wo9Var.D() ? xrb.xl : xrb.wl, wo9Var.D);
        Paint paint = this.d0;
        paint.setColor(v02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // sn9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        wo9 wo9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            w41 w41Var = this.e0;
            if (w41Var == null && (view = wo9Var.Q) != null) {
                w41Var = new w41(view);
                this.e0 = w41Var;
            }
            if (w41Var != null) {
                w41Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                w41 w41Var2 = this.e0;
                if (w41Var2 != null) {
                    w41Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        w41 w41Var3 = this.e0;
        if (w41Var3 != null) {
            w41Var3.c(false);
        }
        View view2 = wo9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // sn9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = hl.M(53.0f) + (i - this.a.S);
        vo9 vo9Var = this.a0;
        vo9Var.c = M - vo9Var.f;
        vo9Var.d = hl.M(14.0f) + i2;
        vo9Var.e = i3;
    }

    public final int j0() {
        return uv6.e(12.66f, this.a0.b.getHeight() + hl.M(14.0f), hl.M(27.82f));
    }

    public final void k0() {
        wo9 wo9Var = this.a;
        wo9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        wo9Var.s = true;
        wo9Var.P();
        View view = wo9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        fc2 fc2Var = wo9Var.E;
        zb2 zb2Var = wo9Var.F;
        if (fc2Var == null || zb2Var == null) {
            return;
        }
        zb2Var.r1(fc2Var, true, true);
    }

    @Override // sn9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // sn9
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        if (!this.a0.o(characterStyle, kn9Var)) {
            return false;
        }
        Rect rect = this.b;
        kn9Var.e = (hl.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        kn9Var.f = hl.M(14.0f) + i + rect.top;
        return true;
    }
}
