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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wr9 extends qr9 {
    public final TL_iv.pageBlockDetails Z;
    public final ts9 a0;
    public final ts9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public e61 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public wr9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(us9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        ts9 ts9Var = new ts9(us9Var, spannableStringBuilder, j10.d(16.0f, this.c - am.M(53.0f), 0));
        this.a0 = ts9Var;
        this.b0 = new ts9[]{ts9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(jwb.w0(us9Var.D() ? jwb.tl : jwb.sl, us9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // qr9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        us9 us9Var = this.a;
        rect.set(i4 - us9Var.S, i3, (us9Var.C + us9Var.T) - rect2.right, j0() + i3);
    }

    @Override // qr9
    public final int D() {
        return 1;
    }

    @Override // qr9
    public final CharSequence E() {
        return jh6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // qr9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? qr9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(jh6.M0(2131753972, null), ", ", jh6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // qr9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // qr9
    public final int K() {
        return L();
    }

    @Override // qr9
    public final int L() {
        Rect rect = this.b;
        return am.M(16.0f) + this.a0.r() + am.M(53.0f) + rect.left + rect.right;
    }

    @Override // qr9
    public final vub[] M() {
        return this.b0;
    }

    @Override // qr9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // qr9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // qr9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // qr9
    public final void X(Canvas canvas) {
        e61 e61Var = this.e0;
        float a = e61Var != null ? e61Var.a(0.02f) : 1.0f;
        us9 us9Var = this.a;
        float f = -us9Var.S;
        int i = us9Var.C + us9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int w0 = jwb.w0(us9Var.D() ? jwb.tl : jwb.sl, us9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(w0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(am.O(22.6f) + f, am.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(am.M(53.0f) + f, am.M(14.0f));
        ts9 ts9Var = this.a0;
        ts9Var.d(canvas, ts9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || us9Var.s) {
            return;
        }
        int w02 = jwb.w0(us9Var.D() ? jwb.vl : jwb.ul, us9Var.D);
        Paint paint = this.d0;
        paint.setColor(w02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // qr9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        us9 us9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            e61 e61Var = this.e0;
            if (e61Var == null && (view = us9Var.Q) != null) {
                e61Var = new e61(view);
                this.e0 = e61Var;
            }
            if (e61Var != null) {
                e61Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                e61 e61Var2 = this.e0;
                if (e61Var2 != null) {
                    e61Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        e61 e61Var3 = this.e0;
        if (e61Var3 != null) {
            e61Var3.c(false);
        }
        View view2 = us9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // qr9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = am.M(53.0f) + (i - this.a.S);
        ts9 ts9Var = this.a0;
        ts9Var.c = M - ts9Var.f;
        ts9Var.d = am.M(14.0f) + i2;
        ts9Var.e = i3;
    }

    public final int j0() {
        return xz6.e(12.66f, this.a0.b.getHeight() + am.M(14.0f), am.M(27.82f));
    }

    public final void k0() {
        us9 us9Var = this.a;
        us9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        us9Var.s = true;
        us9Var.P();
        View view = us9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        td2 td2Var = us9Var.E;
        nd2 nd2Var = us9Var.F;
        if (td2Var == null || nd2Var == null) {
            return;
        }
        nd2Var.v1(td2Var, true, true);
    }

    @Override // qr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        qr9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // qr9
    public final boolean v(CharacterStyle characterStyle, int i, ir9 ir9Var) {
        if (!this.a0.o(characterStyle, ir9Var)) {
            return false;
        }
        Rect rect = this.b;
        ir9Var.e = (am.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        ir9Var.f = am.M(14.0f) + i + rect.top;
        return true;
    }
}
