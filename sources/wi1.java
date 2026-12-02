// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wi1 implements stb {
    public final /* synthetic */ xi1 a;

    public wi1(xi1 xi1Var) {
        this.a = xi1Var;
    }

    @Override // stb
    public final boolean b() {
        return this.a.K;
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        xtb.q(f, f2, i, i2);
    }

    @Override // stb
    public final ColorFilter d() {
        return xtb.v3;
    }

    @Override // stb
    public final Paint e(String str) {
        return str.equals("paintDivider") ? this.a.z0 : xtb.T0(str);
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
            drawable2.setColorFilter(i(xtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(xtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        stb stbVar = xi1Var.r0;
        return stbVar != null ? stbVar.getDrawable(str) : xtb.P0(str);
    }

    @Override // stb
    public final boolean h() {
        return false;
    }

    @Override // stb
    public final int i(int i) {
        xi1 xi1Var = this.a;
        SparseIntArray sparseIntArray = xi1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        stb stbVar = xi1Var.r0;
        return stbVar != null ? stbVar.i(i) : xtb.w0(null, i, false);
    }

    @Override // stb
    public final int k(int i) {
        return i(i);
    }

    @Override // stb
    public final void j(int i, int i2) {
    }
}
