// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class xo9 extends bo9 {
    public final ep9 c0;
    public final ep9 d0;
    public final ep9[] e0;
    public final boolean f0;

    public xo9(fp9 fp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(fp9Var, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        ep9 ep9Var = new ep9(fp9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = ep9Var;
        ep9 ep9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new ep9(fp9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = ep9Var2;
        this.e0 = ep9Var2 == null ? new ep9[]{ep9Var} : new ep9[]{ep9Var, ep9Var2};
    }

    @Override // bo9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        ep9 ep9Var = this.d0;
        return j0 + (ep9Var != null ? ep9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // bo9
    public final int K() {
        ep9 ep9Var = this.d0;
        if (ep9Var == null) {
            ep9Var = this.c0;
        }
        Rect rect = this.b;
        return ep9Var.q() + rect.left + rect.right;
    }

    @Override // bo9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        ep9 ep9Var = this.d0;
        return Math.max(r, ep9Var != null ? ep9Var.r() : 0) + i + rect.right;
    }

    @Override // bo9
    public final kte[] M() {
        return this.e0;
    }

    @Override // bo9
    public final void U() {
        this.c0.k(this.b0);
        ep9 ep9Var = this.d0;
        if (ep9Var != null) {
            ep9Var.k(this.b0);
        }
    }

    @Override // bo9
    public final void W() {
        this.c0.h(this.b0);
        ep9 ep9Var = this.d0;
        if (ep9Var != null) {
            ep9Var.h(this.b0);
        }
    }

    @Override // bo9
    public final void X(Canvas canvas) {
        canvas.save();
        ep9 ep9Var = this.c0;
        canvas.translate(k0(ep9Var), 0.0f);
        ep9Var.d(canvas, ep9Var.W);
        canvas.restore();
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            canvas.save();
            canvas.translate(k0(ep9Var2), j0() + ep9Var.b.getHeight());
            ep9Var2.d(canvas, ep9Var2.W);
            canvas.restore();
        }
    }

    @Override // bo9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        ep9 ep9Var = this.c0;
        int height = ep9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            ep9Var = this.d0;
            if (ep9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(ep9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(ep9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = ep9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // bo9, em7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // bo9
    public final void a0(int i, int i2, int i3) {
        ep9 ep9Var = this.c0;
        ep9Var.c = (k0(ep9Var) + i) - ep9Var.f;
        ep9Var.d = i2;
        ep9Var.e = i3;
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            ep9Var2.c = (k0(ep9Var2) + i) - ep9Var2.f;
            ep9Var2.d = j0() + ep9Var.b.getHeight() + i2;
            ep9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return pm.M(2.0f);
        }
        return 0;
    }

    public final int k0(ep9 ep9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        fp9 fp9Var = this.a;
        if (z) {
            M = (((fp9Var.C + fp9Var.T) - fp9Var.S) - ep9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!fp9Var.H()) {
                return 0;
            }
            M = (((fp9Var.C + fp9Var.T) - pm.M(14.0f)) - rect.right) - rect.left;
            r = ep9Var.r();
        }
        return M - r;
    }

    @Override // bo9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bo9.n(spannableStringBuilder, null, this.e0);
    }

    @Override // bo9
    public final boolean v(CharacterStyle characterStyle, int i, un9 un9Var) {
        boolean o = this.c0.o(characterStyle, un9Var);
        Rect rect = this.b;
        if (o) {
            un9Var.e = (k0(r0) + rect.left) - r0.f;
            un9Var.f = i + rect.top;
            return true;
        }
        ep9 ep9Var = this.d0;
        if (ep9Var == null || !ep9Var.o(characterStyle, un9Var)) {
            return false;
        }
        un9Var.e = (k0(ep9Var) + rect.left) - ep9Var.f;
        un9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // bo9
    public final boolean w() {
        return this.f0;
    }
}
