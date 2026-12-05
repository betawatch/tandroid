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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xq9 extends rq9 {
    public final TL_iv.pageBlockDetails Z;
    public final ur9 a0;
    public final ur9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public u51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public xq9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(vr9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        ur9 ur9Var = new ur9(vr9Var, spannableStringBuilder, a10.d(16.0f, this.c - pl.M(53.0f), 0));
        this.a0 = ur9Var;
        this.b0 = new ur9[]{ur9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(lvb.v0(vr9Var.D() ? lvb.vl : lvb.ul, vr9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // rq9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        vr9 vr9Var = this.a;
        rect.set(i4 - vr9Var.S, i3, (vr9Var.C + vr9Var.T) - rect2.right, j0() + i3);
    }

    @Override // rq9
    public final int D() {
        return 1;
    }

    @Override // rq9
    public final CharSequence E() {
        return ag6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // rq9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? rq9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(ag6.M0(2131753972, null), ", ", ag6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // rq9
    public final int K() {
        return L();
    }

    @Override // rq9
    public final int L() {
        Rect rect = this.b;
        return pl.M(16.0f) + this.a0.r() + pl.M(53.0f) + rect.left + rect.right;
    }

    @Override // rq9
    public final wtb[] M() {
        return this.b0;
    }

    @Override // rq9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // rq9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // rq9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // rq9
    public final void X(Canvas canvas) {
        u51 u51Var = this.e0;
        float a = u51Var != null ? u51Var.a(0.02f) : 1.0f;
        vr9 vr9Var = this.a;
        float f = -vr9Var.S;
        int i = vr9Var.C + vr9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int v0 = lvb.v0(vr9Var.D() ? lvb.vl : lvb.ul, vr9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(pl.O(22.6f) + f, pl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(pl.M(53.0f) + f, pl.M(14.0f));
        ur9 ur9Var = this.a0;
        ur9Var.d(canvas, ur9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || vr9Var.s) {
            return;
        }
        int v02 = lvb.v0(vr9Var.D() ? lvb.xl : lvb.wl, vr9Var.D);
        Paint paint = this.d0;
        paint.setColor(v02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // rq9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        vr9 vr9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            u51 u51Var = this.e0;
            if (u51Var == null && (view = vr9Var.Q) != null) {
                u51Var = new u51(view);
                this.e0 = u51Var;
            }
            if (u51Var != null) {
                u51Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                u51 u51Var2 = this.e0;
                if (u51Var2 != null) {
                    u51Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        u51 u51Var3 = this.e0;
        if (u51Var3 != null) {
            u51Var3.c(false);
        }
        View view2 = vr9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // rq9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = pl.M(53.0f) + (i - this.a.S);
        ur9 ur9Var = this.a0;
        ur9Var.c = M - ur9Var.f;
        ur9Var.d = pl.M(14.0f) + i2;
        ur9Var.e = i3;
    }

    public final int j0() {
        return wx6.e(12.66f, this.a0.b.getHeight() + pl.M(14.0f), pl.M(27.82f));
    }

    public final void k0() {
        vr9 vr9Var = this.a;
        vr9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        vr9Var.s = true;
        vr9Var.P();
        View view = vr9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        ld2 ld2Var = vr9Var.E;
        fd2 fd2Var = vr9Var.F;
        if (ld2Var == null || fd2Var == null) {
            return;
        }
        fd2Var.s1(ld2Var, true, true);
    }

    @Override // rq9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        rq9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // rq9
    public final boolean v(CharacterStyle characterStyle, int i, jq9 jq9Var) {
        if (!this.a0.o(characterStyle, jq9Var)) {
            return false;
        }
        Rect rect = this.b;
        jq9Var.e = (pl.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        jq9Var.f = pl.M(14.0f) + i + rect.top;
        return true;
    }
}
