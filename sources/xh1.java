// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xh1 implements trb {
    public final /* synthetic */ yh1 a;

    public xh1(yh1 yh1Var) {
        this.a = yh1Var;
    }

    @Override // trb
    public final boolean a() {
        return this.a.K;
    }

    @Override // trb
    public final void b(float f, float f2, int i, int i2) {
        xrb.q(f, f2, i, i2);
    }

    @Override // trb
    public final ColorFilter c() {
        return xrb.v3;
    }

    @Override // trb
    public final Paint d(String str) {
        return str.equals("paintDivider") ? this.a.z0 : xrb.T0(str);
    }

    @Override // trb
    public final boolean e() {
        return qia.D0;
    }

    @Override // trb
    public final int f(int i) {
        return h(i);
    }

    @Override // trb
    public final boolean g() {
        return false;
    }

    @Override // trb
    public final Drawable getDrawable(String str) {
        yh1 yh1Var = this.a;
        Drawable drawable = yh1Var.y0;
        Drawable drawable2 = yh1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return yh1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return yh1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return yh1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return yh1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(xrb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(xrb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        trb trbVar = yh1Var.r0;
        return trbVar != null ? trbVar.getDrawable(str) : xrb.P0(str);
    }

    @Override // trb
    public final int h(int i) {
        yh1 yh1Var = this.a;
        SparseIntArray sparseIntArray = yh1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        trb trbVar = yh1Var.r0;
        return trbVar != null ? trbVar.h(i) : xrb.w0(null, i, false);
    }

    @Override // trb
    public final int j(int i) {
        return h(i);
    }

    @Override // trb
    public final void i(int i, int i2) {
    }
}
