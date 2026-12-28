// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class xs9 extends bs9 {
    public final et9 c0;
    public final et9 d0;
    public final et9[] e0;
    public final boolean f0;

    public xs9(ft9 ft9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(ft9Var, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        et9 et9Var = new et9(ft9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = et9Var;
        et9 et9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new et9(ft9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = et9Var2;
        this.e0 = et9Var2 == null ? new et9[]{et9Var} : new et9[]{et9Var, et9Var2};
    }

    @Override // bs9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        et9 et9Var = this.d0;
        return j0 + (et9Var != null ? et9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // bs9
    public final int K() {
        et9 et9Var = this.d0;
        if (et9Var == null) {
            et9Var = this.c0;
        }
        Rect rect = this.b;
        return et9Var.q() + rect.left + rect.right;
    }

    @Override // bs9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        et9 et9Var = this.d0;
        return Math.max(r, et9Var != null ? et9Var.r() : 0) + i + rect.right;
    }

    @Override // bs9
    public final mhe[] M() {
        return this.e0;
    }

    @Override // bs9
    public final void U() {
        this.c0.k(this.b0);
        et9 et9Var = this.d0;
        if (et9Var != null) {
            et9Var.k(this.b0);
        }
    }

    @Override // bs9
    public final void W() {
        this.c0.h(this.b0);
        et9 et9Var = this.d0;
        if (et9Var != null) {
            et9Var.h(this.b0);
        }
    }

    @Override // bs9
    public final void X(Canvas canvas) {
        canvas.save();
        et9 et9Var = this.c0;
        canvas.translate(k0(et9Var), 0.0f);
        et9Var.d(canvas, et9Var.W);
        canvas.restore();
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            canvas.save();
            canvas.translate(k0(et9Var2), j0() + et9Var.b.getHeight());
            et9Var2.d(canvas, et9Var2.W);
            canvas.restore();
        }
    }

    @Override // bs9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        et9 et9Var = this.c0;
        int height = et9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            et9Var = this.d0;
            if (et9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(et9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(et9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = et9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // bs9, fp7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // bs9
    public final void a0(int i, int i2, int i3) {
        et9 et9Var = this.c0;
        et9Var.c = (k0(et9Var) + i) - et9Var.f;
        et9Var.d = i2;
        et9Var.e = i3;
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            et9Var2.c = (k0(et9Var2) + i) - et9Var2.f;
            et9Var2.d = j0() + et9Var.b.getHeight() + i2;
            et9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return nm.M(2.0f);
        }
        return 0;
    }

    public final int k0(et9 et9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        ft9 ft9Var = this.a;
        if (z) {
            M = (((ft9Var.C + ft9Var.T) - ft9Var.S) - et9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!ft9Var.H()) {
                return 0;
            }
            M = (((ft9Var.C + ft9Var.T) - nm.M(14.0f)) - rect.right) - rect.left;
            r = et9Var.r();
        }
        return M - r;
    }

    @Override // bs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bs9.m(spannableStringBuilder, null, this.e0);
    }

    @Override // bs9
    public final boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        boolean o = this.c0.o(characterStyle, tr9Var);
        Rect rect = this.b;
        if (o) {
            tr9Var.e = (k0(r0) + rect.left) - r0.f;
            tr9Var.f = i + rect.top;
            return true;
        }
        et9 et9Var = this.d0;
        if (et9Var == null || !et9Var.o(characterStyle, tr9Var)) {
            return false;
        }
        tr9Var.e = (k0(et9Var) + rect.left) - et9Var.f;
        tr9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // bs9
    public final boolean w() {
        return this.f0;
    }
}
