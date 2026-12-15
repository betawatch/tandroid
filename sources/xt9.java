// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class xt9 extends bt9 {
    public final fu9 Z;
    public final fu9 a0;
    public final fu9[] b0;
    public final boolean c0;

    public xt9(gu9 gu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(gu9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        fu9 fu9Var = new fu9(gu9Var, spannableStringBuilder, this.c, alignment);
        this.Z = fu9Var;
        fu9 fu9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new fu9(gu9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = fu9Var2;
        this.b0 = fu9Var2 == null ? new fu9[]{fu9Var} : new fu9[]{fu9Var, fu9Var2};
    }

    @Override // bt9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        fu9 fu9Var = this.a0;
        return j0 + (fu9Var != null ? fu9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // bt9
    public final int K() {
        fu9 fu9Var = this.a0;
        if (fu9Var == null) {
            fu9Var = this.Z;
        }
        Rect rect = this.b;
        return fu9Var.q() + rect.left + rect.right;
    }

    @Override // bt9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        fu9 fu9Var = this.a0;
        return Math.max(r, fu9Var != null ? fu9Var.r() : 0) + i + rect.right;
    }

    @Override // bt9
    public final twb[] M() {
        return this.b0;
    }

    @Override // bt9
    public final void U() {
        this.Z.k(this.Y);
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            fu9Var.k(this.Y);
        }
    }

    @Override // bt9
    public final void W() {
        this.Z.h(this.Y);
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            fu9Var.h(this.Y);
        }
    }

    @Override // bt9
    public final void X(Canvas canvas) {
        canvas.save();
        fu9 fu9Var = this.Z;
        canvas.translate(k0(fu9Var), 0.0f);
        fu9Var.d(canvas, fu9Var.T);
        canvas.restore();
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            canvas.save();
            canvas.translate(k0(fu9Var2), j0() + fu9Var.b.getHeight());
            fu9Var2.d(canvas, fu9Var2.T);
            canvas.restore();
        }
    }

    @Override // bt9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        fu9 fu9Var = this.Z;
        int height = fu9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            fu9Var = this.a0;
            if (fu9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(fu9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(fu9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = fu9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // bt9, hp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // bt9
    public final void a0(int i, int i2, int i3) {
        fu9 fu9Var = this.Z;
        fu9Var.c = (k0(fu9Var) + i) - fu9Var.f;
        fu9Var.d = i2;
        fu9Var.e = i3;
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.c = (k0(fu9Var2) + i) - fu9Var2.f;
            fu9Var2.d = j0() + fu9Var.b.getHeight() + i2;
            fu9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(fu9 fu9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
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

    @Override // bt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bt9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // bt9
    public final boolean v(CharacterStyle characterStyle, int i, ts9 ts9Var) {
        boolean o = this.Z.o(characterStyle, ts9Var);
        Rect rect = this.b;
        if (o) {
            ts9Var.e = (k0(r0) + rect.left) - r0.f;
            ts9Var.f = i + rect.top;
            return true;
        }
        fu9 fu9Var = this.a0;
        if (fu9Var == null || !fu9Var.o(characterStyle, ts9Var)) {
            return false;
        }
        ts9Var.e = (k0(fu9Var) + rect.left) - fu9Var.f;
        ts9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // bt9
    public final boolean w() {
        return this.c0;
    }
}
