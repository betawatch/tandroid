// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wj1 extends vm5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final vm5[] f;

    public wj1(String str, boolean z, boolean z2, String[] strArr, vm5[] vm5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = vm5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wj1.class != obj.getClass()) {
            return false;
        }
        wj1 wj1Var = (wj1) obj;
        return this.c == wj1Var.c && this.d == wj1Var.d && this.b.equals(wj1Var.b) && Arrays.equals(this.e, wj1Var.e) && Arrays.equals(this.f, wj1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
