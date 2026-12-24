// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zk1 implements h8c {
    public final /* synthetic */ al1 a;

    public zk1(al1 al1Var) {
        this.a = al1Var;
    }

    @Override // h8c
    public final boolean a() {
        return this.a.N;
    }

    @Override // h8c
    public final ColorFilter b() {
        return l8c.p3;
    }

    @Override // h8c
    public final Paint c(String str) {
        return str.equals("paintDivider") ? this.a.C0 : l8c.W0(str);
    }

    @Override // h8c
    public final mra d() {
        return l8c.X;
    }

    @Override // h8c
    public final boolean e() {
        return yxa.B0;
    }

    @Override // h8c
    public final int f(int i) {
        return h(i);
    }

    @Override // h8c
    public final boolean g() {
        return false;
    }

    @Override // h8c
    public final Drawable getDrawable(String str) {
        al1 al1Var = this.a;
        Drawable drawable = al1Var.B0;
        Drawable drawable2 = al1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return al1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return al1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return al1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return al1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(l8c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        }
        if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(l8c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        }
        h8c h8cVar = al1Var.u0;
        return h8cVar != null ? h8cVar.getDrawable(str) : l8c.R0(str);
    }

    @Override // h8c
    public final int h(int i) {
        al1 al1Var = this.a;
        SparseIntArray sparseIntArray = al1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        h8c h8cVar = al1Var.u0;
        return h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false);
    }

    @Override // h8c
    public final int j(int i) {
        return h(i);
    }

    @Override // h8c
    public final void i(int i, int i2) {
    }
}
