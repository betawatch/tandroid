// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class vo9 extends bo9 {
    public final ep9 c0;
    public final ep9[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo9(fp9 fp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(fp9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        ep9 ep9Var = new ep9(fp9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = ep9Var;
        this.d0 = new ep9[]{ep9Var};
    }

    @Override // bo9
    public final int I() {
        return this.f0;
    }

    @Override // bo9
    public int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + this.f0 + this.g0 + rect.bottom;
    }

    @Override // bo9
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // bo9
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // bo9
    public final kte[] M() {
        return this.d0;
    }

    @Override // bo9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // bo9
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // bo9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        ep9 ep9Var = this.c0;
        if (j0 != 0) {
            ep9Var.c = (this.b.left + j0) - ep9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ep9Var.d(canvas, ep9Var.W);
            canvas.restore();
        } else {
            ep9Var.d(canvas, ep9Var.W);
        }
        canvas.restore();
    }

    @Override // bo9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        ep9 ep9Var = this.c0;
        if (j0 != 0) {
            ep9Var.c = (this.b.left + j0) - ep9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ep9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            ep9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // bo9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.f0);
        boolean t = this.c0.t(motionEvent);
        motionEvent.offsetLocation(j0, this.f0);
        return t;
    }

    @Override // bo9, em7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // bo9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.f0, i3);
        int j0 = j0();
        if (j0 != 0) {
            ep9 ep9Var = this.c0;
            ep9Var.c = (i + j0) - ep9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        ep9 ep9Var = this.c0;
        boolean z = this.e0;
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

    public final void k0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        h0();
    }

    @Override // bo9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bo9.n(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // bo9
    public final boolean v(CharacterStyle characterStyle, int i, un9 un9Var) {
        if (!this.c0.o(characterStyle, un9Var)) {
            return false;
        }
        Rect rect = this.b;
        un9Var.e = (j0() + rect.left) - r0.f;
        un9Var.f = i + rect.top + this.f0;
        return true;
    }

    @Override // bo9
    public final boolean w() {
        return this.e0;
    }
}
