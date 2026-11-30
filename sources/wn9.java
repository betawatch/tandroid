// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wn9 extends sn9 {
    public final vo9 Z;
    public final vo9 a0;
    public final boolean b0;
    public final iqb[] c0;

    public wn9(wo9 wo9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(wo9Var, rect, i);
        vo9 vo9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new vo9(wo9Var, spannableStringBuilder, this.c) : null;
        this.Z = vo9Var;
        vo9 vo9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new vo9(wo9Var, spannableStringBuilder2, this.c);
        this.a0 = vo9Var2;
        this.b0 = wo9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (vo9Var != null) {
            arrayList.add(vo9Var);
        }
        if (vo9Var2 != null) {
            arrayList.add(vo9Var2);
        }
        this.c0 = (iqb[]) arrayList.toArray(new iqb[0]);
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        vo9 vo9Var = this.Z;
        int k0 = k0() + (vo9Var != null ? vo9Var.b.getHeight() : 0) + i;
        vo9 vo9Var2 = this.a0;
        return k0 + (vo9Var2 != null ? vo9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // sn9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            i = vo9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            vo9 vo9Var2 = this.Z;
            if (vo9Var2 != null) {
                return vo9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // sn9
    public final int L() {
        vo9 vo9Var = this.Z;
        int max = vo9Var != null ? Math.max(0, vo9Var.r()) : 0;
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            max = Math.max(max, vo9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // sn9
    public final iqb[] N() {
        return this.c0;
    }

    @Override // sn9
    public final void U() {
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.k(this.Y);
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.k(this.Y);
        }
    }

    @Override // sn9
    public final void W() {
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.h(this.Y);
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.h(this.Y);
        }
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.d(canvas, vo9Var.T);
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (vo9Var != null ? vo9Var.b.getHeight() : 0));
            vo9Var2.d(canvas, vo9Var2.T);
            canvas.restore();
        }
    }

    @Override // sn9
    public final boolean Z(MotionEvent motionEvent) {
        vo9 vo9Var = this.Z;
        int height = vo9Var != null ? vo9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (vo9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = vo9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = vo9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // sn9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.c = i - vo9Var.f;
            vo9Var.d = i2;
            vo9Var.e = i3;
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.c = (j0() + i) - vo9Var2.f;
            vo9Var2.d = k0() + (vo9Var != null ? vo9Var.b.getHeight() : 0) + i2;
            vo9Var2.e = i3;
        }
    }

    public final int j0() {
        vo9 vo9Var = this.a0;
        if (vo9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - vo9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return hl.M(4.0f);
    }

    @Override // sn9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        sn9.n(spannableStringBuilder, this.Z, null);
        vo9 vo9Var = this.a0;
        if (vo9Var == null || (staticLayout = vo9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // sn9
    public final boolean w() {
        return false;
    }
}
