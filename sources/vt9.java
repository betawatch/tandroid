// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class vt9 extends zs9 {
    public final cu9 Z;
    public final cu9 a0;
    public final cu9[] b0;
    public final boolean c0;

    public vt9(du9 du9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(du9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        cu9 cu9Var = new cu9(du9Var, spannableStringBuilder, this.c, alignment);
        this.Z = cu9Var;
        cu9 cu9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new cu9(du9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = cu9Var2;
        this.b0 = cu9Var2 == null ? new cu9[]{cu9Var} : new cu9[]{cu9Var, cu9Var2};
    }

    @Override // zs9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        cu9 cu9Var = this.a0;
        return j0 + (cu9Var != null ? cu9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // zs9
    public final int K() {
        cu9 cu9Var = this.a0;
        if (cu9Var == null) {
            cu9Var = this.Z;
        }
        Rect rect = this.b;
        return cu9Var.q() + rect.left + rect.right;
    }

    @Override // zs9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        cu9 cu9Var = this.a0;
        return Math.max(r, cu9Var != null ? cu9Var.r() : 0) + i + rect.right;
    }

    @Override // zs9
    public final rwb[] M() {
        return this.b0;
    }

    @Override // zs9
    public final void U() {
        this.Z.k(this.Y);
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            cu9Var.k(this.Y);
        }
    }

    @Override // zs9
    public final void W() {
        this.Z.h(this.Y);
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            cu9Var.h(this.Y);
        }
    }

    @Override // zs9
    public final void X(Canvas canvas) {
        canvas.save();
        cu9 cu9Var = this.Z;
        canvas.translate(k0(cu9Var), 0.0f);
        cu9Var.d(canvas, cu9Var.T);
        canvas.restore();
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            canvas.save();
            canvas.translate(k0(cu9Var2), j0() + cu9Var.b.getHeight());
            cu9Var2.d(canvas, cu9Var2.T);
            canvas.restore();
        }
    }

    @Override // zs9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        cu9 cu9Var = this.Z;
        int height = cu9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            cu9Var = this.a0;
            if (cu9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(cu9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(cu9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = cu9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // zs9, fp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // zs9
    public final void a0(int i, int i2, int i3) {
        cu9 cu9Var = this.Z;
        cu9Var.c = (k0(cu9Var) + i) - cu9Var.f;
        cu9Var.d = i2;
        cu9Var.e = i3;
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.c = (k0(cu9Var2) + i) - cu9Var2.f;
            cu9Var2.d = j0() + cu9Var.b.getHeight() + i2;
            cu9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(cu9 cu9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        du9 du9Var = this.a;
        if (z) {
            M = (((du9Var.C + du9Var.T) - du9Var.S) - cu9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!du9Var.H()) {
                return 0;
            }
            M = (((du9Var.C + du9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = cu9Var.r();
        }
        return M - r;
    }

    @Override // zs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        zs9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // zs9
    public final boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        boolean o = this.Z.o(characterStyle, rs9Var);
        Rect rect = this.b;
        if (o) {
            rs9Var.e = (k0(r0) + rect.left) - r0.f;
            rs9Var.f = i + rect.top;
            return true;
        }
        cu9 cu9Var = this.a0;
        if (cu9Var == null || !cu9Var.o(characterStyle, rs9Var)) {
            return false;
        }
        rs9Var.e = (k0(cu9Var) + rect.left) - cu9Var.f;
        rs9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // zs9
    public final boolean w() {
        return this.c0;
    }
}
