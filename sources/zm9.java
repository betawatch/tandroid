// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zm9 extends vm9 {
    public final yn9 X;
    public final yn9 Y;
    public final boolean Z;
    public final mpb[] a0;

    public zm9(zn9 zn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(zn9Var, rect, i);
        yn9 yn9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new yn9(zn9Var, spannableStringBuilder, this.c) : null;
        this.X = yn9Var;
        yn9 yn9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new yn9(zn9Var, spannableStringBuilder2, this.c);
        this.Y = yn9Var2;
        this.Z = zn9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (yn9Var != null) {
            arrayList.add(yn9Var);
        }
        if (yn9Var2 != null) {
            arrayList.add(yn9Var2);
        }
        this.a0 = (mpb[]) arrayList.toArray(new mpb[0]);
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        int i = rect.top;
        yn9 yn9Var = this.X;
        int i0 = i0() + (yn9Var != null ? yn9Var.b.getHeight() : 0) + i;
        yn9 yn9Var2 = this.Y;
        return i0 + (yn9Var2 != null ? yn9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // vm9
    public final int I() {
        int i;
        int i2;
        Rect rect = this.b;
        yn9 yn9Var = this.Y;
        if (yn9Var != null) {
            i = yn9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            yn9 yn9Var2 = this.X;
            if (yn9Var2 != null) {
                return yn9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // vm9
    public final int J() {
        yn9 yn9Var = this.X;
        int max = yn9Var != null ? Math.max(0, yn9Var.r()) : 0;
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            max = Math.max(max, yn9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.a0;
    }

    @Override // vm9
    public final void S() {
        yn9 yn9Var = this.X;
        if (yn9Var != null) {
            yn9Var.i(this.W);
        }
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            yn9Var2.i(this.W);
        }
    }

    @Override // vm9
    public final void U() {
        yn9 yn9Var = this.X;
        if (yn9Var != null) {
            yn9Var.f(this.W);
        }
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            yn9Var2.f(this.W);
        }
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        yn9 yn9Var = this.X;
        if (yn9Var != null) {
            yn9Var.d(canvas, yn9Var.T);
        }
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            canvas.save();
            canvas.translate(h0(), i0() + (yn9Var != null ? yn9Var.b.getHeight() : 0));
            yn9Var2.d(canvas, yn9Var2.T);
            canvas.restore();
        }
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        yn9 yn9Var = this.X;
        int height = yn9Var != null ? yn9Var.b.getHeight() : 0;
        int i0 = i0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (yn9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = yn9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 == null || f < height + i0) {
            return false;
        }
        int h0 = h0();
        motionEvent.offsetLocation(-h0, -r6);
        boolean t2 = yn9Var2.t(motionEvent);
        motionEvent.offsetLocation(h0, i + height + i0);
        return t2;
    }

    @Override // vm9
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        yn9 yn9Var = this.X;
        if (yn9Var != null) {
            yn9Var.c = i - yn9Var.f;
            yn9Var.d = i2;
            yn9Var.e = i3;
        }
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            yn9Var2.c = (h0() + i) - yn9Var2.f;
            yn9Var2.d = i0() + (yn9Var != null ? yn9Var.b.getHeight() : 0) + i2;
            yn9Var2.e = i3;
        }
    }

    public final int h0() {
        yn9 yn9Var = this.Y;
        if (yn9Var == null || !this.Z) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - yn9Var.r());
    }

    public final int i0() {
        if (this.X == null || this.Y == null) {
            return 0;
        }
        return hm.L(4.0f);
    }

    @Override // vm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        vm9.k(spannableStringBuilder, this.X, null);
        yn9 yn9Var = this.Y;
        if (yn9Var == null || (staticLayout = yn9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // vm9
    public final boolean u() {
        return false;
    }
}
