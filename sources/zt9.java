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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zt9 extends tt9 {
    public final TL_iv.pageBlockDetails c0;
    public final wu9 d0;
    public final wu9[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public m61 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public zt9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(xu9Var, rect, i);
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        wu9 wu9Var = new wu9(xu9Var, spannableStringBuilder, h50.d(16.0f, this.c - nm.M(53.0f), 0));
        this.d0 = wu9Var;
        this.e0 = new wu9[]{wu9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(yle.u0(xu9Var.D() ? yle.nl : yle.ml, xu9Var.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // tt9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        xu9 xu9Var = this.a;
        rect.set(i4 - xu9Var.S, i3, (xu9Var.C + xu9Var.T) - rect2.right, j0() + i3);
    }

    @Override // tt9
    public final int C() {
        return 1;
    }

    @Override // tt9
    public final CharSequence D() {
        return fj6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // tt9
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? tt9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(fj6.M0(2131753940, null), ", ", fj6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // tt9
    public final int K() {
        return L();
    }

    @Override // tt9
    public final int L() {
        Rect rect = this.b;
        return nm.M(16.0f) + this.d0.r() + nm.M(53.0f) + rect.left + rect.right;
    }

    @Override // tt9
    public final ike[] M() {
        return this.e0;
    }

    @Override // tt9
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // tt9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // tt9
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // tt9
    public final void X(Canvas canvas) {
        m61 m61Var = this.h0;
        float a = m61Var != null ? m61Var.a(0.02f) : 1.0f;
        xu9 xu9Var = this.a;
        float f = -xu9Var.S;
        int i = xu9Var.C + xu9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = yle.u0(xu9Var.D() ? yle.nl : yle.ml, xu9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(nm.O(22.6f) + f, nm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(nm.M(53.0f) + f, nm.M(14.0f));
        wu9 wu9Var = this.d0;
        wu9Var.d(canvas, wu9Var.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || xu9Var.s) {
            return;
        }
        int u02 = yle.u0(xu9Var.D() ? yle.pl : yle.ol, xu9Var.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // tt9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        xu9 xu9Var = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            m61 m61Var = this.h0;
            if (m61Var == null && (view = xu9Var.Q) != null) {
                m61Var = new m61(view);
                this.h0 = m61Var;
            }
            if (m61Var != null) {
                m61Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                m61 m61Var2 = this.h0;
                if (m61Var2 != null) {
                    m61Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        m61 m61Var3 = this.h0;
        if (m61Var3 != null) {
            m61Var3.c(false);
        }
        View view2 = xu9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // tt9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = nm.M(53.0f) + (i - this.a.S);
        wu9 wu9Var = this.d0;
        wu9Var.c = M - wu9Var.f;
        wu9Var.d = nm.M(14.0f) + i2;
        wu9Var.e = i3;
    }

    public final int j0() {
        return zt6.e(12.66f, this.d0.b.getHeight() + nm.M(14.0f), nm.M(27.82f));
    }

    public final void k0() {
        xu9 xu9Var = this.a;
        xu9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        xu9Var.s = true;
        xu9Var.P();
        View view = xu9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        pd2 pd2Var = xu9Var.E;
        id2 id2Var = xu9Var.F;
        if (pd2Var == null || id2Var == null) {
            return;
        }
        id2Var.y1(pd2Var, true, true);
    }

    @Override // tt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        tt9.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // tt9
    public final boolean v(CharacterStyle characterStyle, int i, lt9 lt9Var) {
        if (!this.d0.o(characterStyle, lt9Var)) {
            return false;
        }
        Rect rect = this.b;
        lt9Var.e = (nm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        lt9Var.f = nm.M(14.0f) + i + rect.top;
        return true;
    }
}
