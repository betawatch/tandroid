// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xi1 implements stb {
    public final /* synthetic */ yi1 a;

    public xi1(yi1 yi1Var) {
        this.a = yi1Var;
    }

    @Override // stb
    public final boolean b() {
        return this.a.K;
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        wtb.q(f, f2, i, i2);
    }

    @Override // stb
    public final ColorFilter d() {
        return wtb.v3;
    }

    @Override // stb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : wtb.T0(str);
    }

    @Override // stb
    public final boolean f() {
        return mka.C0;
    }

    @Override // stb
    public final int g(int i) {
        return i(i);
    }

    @Override // stb
    public final Drawable getDrawable(String str) {
        yi1 yi1Var = this.a;
        Drawable drawable = yi1Var.y0;
        Drawable drawable2 = yi1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return yi1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return yi1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return yi1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return yi1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(wtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(wtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        stb stbVar = yi1Var.r0;
        return stbVar != null ? stbVar.getDrawable(str) : wtb.P0(str);
    }

    @Override // stb
    public final boolean h() {
        return false;
    }

    @Override // stb
    public final int i(int i) {
        yi1 yi1Var = this.a;
        SparseIntArray sparseIntArray = yi1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        stb stbVar = yi1Var.r0;
        return stbVar != null ? stbVar.i(i) : wtb.w0(null, i, false);
    }

    @Override // stb
    public final int k(int i) {
        return i(i);
    }

    @Override // stb
    public final void j(int i, int i2) {
    }
}
