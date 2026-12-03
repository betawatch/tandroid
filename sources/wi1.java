// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wi1 implements rtb {
    public final /* synthetic */ xi1 a;

    public wi1(xi1 xi1Var) {
        this.a = xi1Var;
    }

    @Override // rtb
    public final boolean b() {
        return this.a.K;
    }

    @Override // rtb
    public final void c(float f, float f2, int i, int i2) {
        wtb.q(f, f2, i, i2);
    }

    @Override // rtb
    public final ColorFilter d() {
        return wtb.v3;
    }

    @Override // rtb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : wtb.T0(str);
    }

    @Override // rtb
    public final boolean f() {
        return lka.C0;
    }

    @Override // rtb
    public final int g(int i) {
        return i(i);
    }

    @Override // rtb
    public final Drawable getDrawable(String str) {
        xi1 xi1Var = this.a;
        Drawable drawable = xi1Var.y0;
        Drawable drawable2 = xi1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return xi1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return xi1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return xi1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return xi1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(wtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(wtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        rtb rtbVar = xi1Var.r0;
        return rtbVar != null ? rtbVar.getDrawable(str) : wtb.P0(str);
    }

    @Override // rtb
    public final boolean h() {
        return false;
    }

    @Override // rtb
    public final int i(int i) {
        xi1 xi1Var = this.a;
        SparseIntArray sparseIntArray = xi1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        rtb rtbVar = xi1Var.r0;
        return rtbVar != null ? rtbVar.i(i) : wtb.w0(null, i, false);
    }

    @Override // rtb
    public final int k(int i) {
        return i(i);
    }

    @Override // rtb
    public final void j(int i, int i2) {
    }
}
