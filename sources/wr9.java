// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class wr9 extends cr9 {
    public final fs9 Z;
    public final fs9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr9(gs9 gs9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(gs9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        fs9 fs9Var = new fs9(gs9Var, spannableStringBuilder, this.c, alignment);
        this.Z = fs9Var;
        this.a0 = new fs9[]{fs9Var};
    }

    @Override // cr9
    public final int I() {
        return this.c0;
    }

    @Override // cr9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // cr9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // cr9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // cr9
    public final dub[] M() {
        return this.a0;
    }

    @Override // cr9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // cr9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // cr9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        fs9 fs9Var = this.Z;
        if (j0 != 0) {
            fs9Var.c = (this.b.left + j0) - fs9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            fs9Var.d(canvas, fs9Var.T);
            canvas.restore();
        } else {
            fs9Var.d(canvas, fs9Var.T);
        }
        canvas.restore();
    }

    @Override // cr9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        fs9 fs9Var = this.Z;
        if (j0 != 0) {
            fs9Var.c = (this.b.left + j0) - fs9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            fs9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            fs9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // cr9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // cr9, ln7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // cr9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            fs9 fs9Var = this.Z;
            fs9Var.c = (i + j0) - fs9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        fs9 fs9Var = this.Z;
        boolean z = this.b0;
        gs9 gs9Var = this.a;
        if (z) {
            M = (((gs9Var.C + gs9Var.T) - gs9Var.S) - fs9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!gs9Var.H()) {
                return 0;
            }
            M = (((gs9Var.C + gs9Var.T) - ul.M(14.0f)) - rect.right) - rect.left;
            r = fs9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // cr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        cr9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // cr9
    public final boolean v(CharacterStyle characterStyle, int i, uq9 uq9Var) {
        if (!this.Z.o(characterStyle, uq9Var)) {
            return false;
        }
        Rect rect = this.b;
        uq9Var.e = (j0() + rect.left) - r0.f;
        uq9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // cr9
    public final boolean w() {
        return this.b0;
    }
}
