// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xt9 extends tt9 {
    public final wu9 c0;
    public final wu9 d0;
    public final boolean e0;
    public final ike[] f0;

    public xt9(xu9 xu9Var, Rect rect, int i, CharSequence charSequence, CharSequence charSequence2) {
        super(xu9Var, rect, i);
        wu9 wu9Var = !TextUtils.isEmpty(charSequence) ? new wu9(xu9Var, charSequence, this.c) : null;
        this.c0 = wu9Var;
        wu9 wu9Var2 = TextUtils.isEmpty(charSequence2) ? null : new wu9(xu9Var, charSequence2, this.c);
        this.d0 = wu9Var2;
        this.e0 = xu9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (wu9Var != null) {
            arrayList.add(wu9Var);
        }
        if (wu9Var2 != null) {
            arrayList.add(wu9Var2);
        }
        this.f0 = (ike[]) arrayList.toArray(new ike[0]);
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        wu9 wu9Var = this.c0;
        int k0 = k0() + (wu9Var != null ? wu9Var.b.getHeight() : 0) + i;
        wu9 wu9Var2 = this.d0;
        return k0 + (wu9Var2 != null ? wu9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // tt9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        wu9 wu9Var = this.d0;
        if (wu9Var != null) {
            i = wu9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            wu9 wu9Var2 = this.c0;
            if (wu9Var2 != null) {
                return wu9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // tt9
    public final int L() {
        wu9 wu9Var = this.c0;
        int max = wu9Var != null ? Math.max(0, wu9Var.r()) : 0;
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            max = Math.max(max, wu9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // tt9
    public final ike[] M() {
        return this.f0;
    }

    @Override // tt9
    public final void U() {
        wu9 wu9Var = this.c0;
        if (wu9Var != null) {
            wu9Var.k(this.b0);
        }
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            wu9Var2.k(this.b0);
        }
    }

    @Override // tt9
    public final void W() {
        wu9 wu9Var = this.c0;
        if (wu9Var != null) {
            wu9Var.h(this.b0);
        }
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            wu9Var2.h(this.b0);
        }
    }

    @Override // tt9
    public final void X(Canvas canvas) {
        wu9 wu9Var = this.c0;
        if (wu9Var != null) {
            wu9Var.d(canvas, wu9Var.W);
        }
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (wu9Var != null ? wu9Var.b.getHeight() : 0));
            wu9Var2.d(canvas, wu9Var2.W);
            canvas.restore();
        }
    }

    @Override // tt9
    public final boolean Z(MotionEvent motionEvent) {
        wu9 wu9Var = this.c0;
        int height = wu9Var != null ? wu9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (wu9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = wu9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = wu9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // tt9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        wu9 wu9Var = this.c0;
        if (wu9Var != null) {
            wu9Var.c = i - wu9Var.f;
            wu9Var.d = i2;
            wu9Var.e = i3;
        }
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            wu9Var2.c = (j0() + i) - wu9Var2.f;
            wu9Var2.d = k0() + (wu9Var != null ? wu9Var.b.getHeight() : 0) + i2;
            wu9Var2.e = i3;
        }
    }

    public final int j0() {
        wu9 wu9Var = this.d0;
        if (wu9Var == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - wu9Var.r());
    }

    public final int k0() {
        if (this.c0 == null || this.d0 == null) {
            return 0;
        }
        return nm.M(4.0f);
    }

    @Override // tt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        tt9.m(spannableStringBuilder, this.c0, null);
        wu9 wu9Var = this.d0;
        if (wu9Var == null || (staticLayout = wu9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // tt9
    public final boolean w() {
        return false;
    }
}
