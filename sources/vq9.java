// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vq9 extends rq9 {
    public final ur9 Z;
    public final ur9 a0;
    public final boolean b0;
    public final wtb[] c0;

    public vq9(vr9 vr9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(vr9Var, rect, i);
        ur9 ur9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new ur9(vr9Var, spannableStringBuilder, this.c) : null;
        this.Z = ur9Var;
        ur9 ur9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new ur9(vr9Var, spannableStringBuilder2, this.c);
        this.a0 = ur9Var2;
        this.b0 = vr9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (ur9Var != null) {
            arrayList.add(ur9Var);
        }
        if (ur9Var2 != null) {
            arrayList.add(ur9Var2);
        }
        this.c0 = (wtb[]) arrayList.toArray(new wtb[0]);
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        ur9 ur9Var = this.Z;
        int k0 = k0() + (ur9Var != null ? ur9Var.b.getHeight() : 0) + i;
        ur9 ur9Var2 = this.a0;
        return k0 + (ur9Var2 != null ? ur9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // rq9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        ur9 ur9Var = this.a0;
        if (ur9Var != null) {
            i = ur9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            ur9 ur9Var2 = this.Z;
            if (ur9Var2 != null) {
                return ur9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // rq9
    public final int L() {
        ur9 ur9Var = this.Z;
        int max = ur9Var != null ? Math.max(0, ur9Var.r()) : 0;
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 != null) {
            max = Math.max(max, ur9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // rq9
    public final wtb[] M() {
        return this.c0;
    }

    @Override // rq9
    public final void U() {
        ur9 ur9Var = this.Z;
        if (ur9Var != null) {
            ur9Var.k(this.Y);
        }
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 != null) {
            ur9Var2.k(this.Y);
        }
    }

    @Override // rq9
    public final void W() {
        ur9 ur9Var = this.Z;
        if (ur9Var != null) {
            ur9Var.h(this.Y);
        }
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 != null) {
            ur9Var2.h(this.Y);
        }
    }

    @Override // rq9
    public final void X(Canvas canvas) {
        ur9 ur9Var = this.Z;
        if (ur9Var != null) {
            ur9Var.d(canvas, ur9Var.T);
        }
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (ur9Var != null ? ur9Var.b.getHeight() : 0));
            ur9Var2.d(canvas, ur9Var2.T);
            canvas.restore();
        }
    }

    @Override // rq9
    public final boolean Z(MotionEvent motionEvent) {
        ur9 ur9Var = this.Z;
        int height = ur9Var != null ? ur9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (ur9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = ur9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = ur9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // rq9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        ur9 ur9Var = this.Z;
        if (ur9Var != null) {
            ur9Var.c = i - ur9Var.f;
            ur9Var.d = i2;
            ur9Var.e = i3;
        }
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 != null) {
            ur9Var2.c = (j0() + i) - ur9Var2.f;
            ur9Var2.d = k0() + (ur9Var != null ? ur9Var.b.getHeight() : 0) + i2;
            ur9Var2.e = i3;
        }
    }

    public final int j0() {
        ur9 ur9Var = this.a0;
        if (ur9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - ur9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return pl.M(4.0f);
    }

    @Override // rq9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        rq9.n(spannableStringBuilder, this.Z, null);
        ur9 ur9Var = this.a0;
        if (ur9Var == null || (staticLayout = ur9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // rq9
    public final boolean w() {
        return false;
    }
}
