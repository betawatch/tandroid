// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xh1 implements kqb {
    public final /* synthetic */ yh1 a;

    public xh1(yh1 yh1Var) {
        this.a = yh1Var;
    }

    @Override // kqb
    public final boolean a() {
        return this.a.K;
    }

    @Override // kqb
    public final void b(float f, float f2, int i, int i2) {
        pqb.q(f, f2, i, i2);
    }

    @Override // kqb
    public final ColorFilter c() {
        return pqb.v3;
    }

    @Override // kqb
    public final Paint d(String str) {
        return str.equals("paintDivider") ? this.a.z0 : pqb.T0(str);
    }

    @Override // kqb
    public final boolean e() {
        return kha.D0;
    }

    @Override // kqb
    public final int f(int i) {
        return h(i);
    }

    @Override // kqb
    public final boolean g() {
        return false;
    }

    @Override // kqb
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
            drawable2.setColorFilter(h(pqb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(pqb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        kqb kqbVar = yh1Var.r0;
        return kqbVar != null ? kqbVar.getDrawable(str) : pqb.P0(str);
    }

    @Override // kqb
    public final int h(int i) {
        yh1 yh1Var = this.a;
        SparseIntArray sparseIntArray = yh1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        kqb kqbVar = yh1Var.r0;
        return kqbVar != null ? kqbVar.h(i) : pqb.w0(null, i, false);
    }

    @Override // kqb
    public final int j(int i) {
        return h(i);
    }

    @Override // kqb
    public final void i(int i, int i2) {
    }
}
