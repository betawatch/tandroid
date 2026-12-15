// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class vt9 extends bt9 {
    public final fu9 Z;
    public final fu9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt9(gu9 gu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(gu9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        fu9 fu9Var = new fu9(gu9Var, spannableStringBuilder, this.c, alignment);
        this.Z = fu9Var;
        this.a0 = new fu9[]{fu9Var};
    }

    @Override // bt9
    public final int I() {
        return this.c0;
    }

    @Override // bt9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // bt9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // bt9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // bt9
    public final twb[] M() {
        return this.a0;
    }

    @Override // bt9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // bt9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // bt9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        fu9 fu9Var = this.Z;
        if (j0 != 0) {
            fu9Var.c = (this.b.left + j0) - fu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            fu9Var.d(canvas, fu9Var.T);
            canvas.restore();
        } else {
            fu9Var.d(canvas, fu9Var.T);
        }
        canvas.restore();
    }

    @Override // bt9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        fu9 fu9Var = this.Z;
        if (j0 != 0) {
            fu9Var.c = (this.b.left + j0) - fu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            fu9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            fu9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // bt9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // bt9, hp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // bt9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            fu9 fu9Var = this.Z;
            fu9Var.c = (i + j0) - fu9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        fu9 fu9Var = this.Z;
        boolean z = this.b0;
        gu9 gu9Var = this.a;
        if (z) {
            M = (((gu9Var.C + gu9Var.T) - gu9Var.S) - fu9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!gu9Var.H()) {
                return 0;
            }
            M = (((gu9Var.C + gu9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = fu9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // bt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bt9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // bt9
    public final boolean v(CharacterStyle characterStyle, int i, ts9 ts9Var) {
        if (!this.Z.o(characterStyle, ts9Var)) {
            return false;
        }
        Rect rect = this.b;
        ts9Var.e = (j0() + rect.left) - r0.f;
        ts9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // bt9
    public final boolean w() {
        return this.b0;
    }
}
