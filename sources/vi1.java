// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vi1 implements wqb {
    public final /* synthetic */ wi1 a;

    public vi1(wi1 wi1Var) {
        this.a = wi1Var;
    }

    @Override // wqb
    public final boolean a() {
        return this.a.K;
    }

    @Override // wqb
    public final void b(float f, float f2, int i, int i2) {
        brb.q(f, f2, i, i2);
    }

    @Override // wqb
    public final ColorFilter c() {
        return brb.v3;
    }

    @Override // wqb
    public final Paint d(String str) {
        return str.equals("paintDivider") ? this.a.z0 : brb.T0(str);
    }

    @Override // wqb
    public final boolean e() {
        return rha.D0;
    }

    @Override // wqb
    public final int f(int i) {
        return h(i);
    }

    @Override // wqb
    public final boolean g() {
        return false;
    }

    @Override // wqb
    public final Drawable getDrawable(String str) {
        wi1 wi1Var = this.a;
        Drawable drawable = wi1Var.y0;
        Drawable drawable2 = wi1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return wi1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return wi1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return wi1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return wi1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(brb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(brb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        wqb wqbVar = wi1Var.r0;
        return wqbVar != null ? wqbVar.getDrawable(str) : brb.P0(str);
    }

    @Override // wqb
    public final int h(int i) {
        wi1 wi1Var = this.a;
        SparseIntArray sparseIntArray = wi1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        wqb wqbVar = wi1Var.r0;
        return wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false);
    }

    @Override // wqb
    public final int j(int i) {
        return h(i);
    }

    @Override // wqb
    public final void i(int i, int i2) {
    }
}
