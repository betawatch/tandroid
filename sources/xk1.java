// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xk1 implements z6c {
    public final /* synthetic */ yk1 a;

    public xk1(yk1 yk1Var) {
        this.a = yk1Var;
    }

    @Override // z6c
    public final boolean a() {
        return this.a.N;
    }

    @Override // z6c
    public final ColorFilter b() {
        return d7c.p3;
    }

    @Override // z6c
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : d7c.W0(str);
    }

    @Override // z6c
    public final mqa d() {
        return d7c.X;
    }

    @Override // z6c
    public final boolean e() {
        return xwa.B0;
    }

    @Override // z6c
    public final int f(int i) {
        return h(i);
    }

    @Override // z6c
    public final boolean g() {
        return false;
    }

    @Override // z6c
    public final Drawable getDrawable(String str) {
        yk1 yk1Var = this.a;
        Drawable drawable = yk1Var.B0;
        Drawable drawable2 = yk1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return yk1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return yk1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return yk1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return yk1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(d7c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(d7c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        z6c z6cVar = yk1Var.u0;
        return z6cVar != null ? z6cVar.getDrawable(str) : d7c.R0(str);
    }

    @Override // z6c
    public final int h(int i) {
        yk1 yk1Var = this.a;
        SparseIntArray sparseIntArray = yk1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        z6c z6cVar = yk1Var.u0;
        return z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false);
    }

    @Override // z6c
    public final int j(int i) {
        return h(i);
    }

    @Override // z6c
    public final void i(int i, int i2) {
    }
}
