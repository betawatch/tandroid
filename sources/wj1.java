// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wj1 extends zn5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final zn5[] f;

    public wj1(String str, boolean z, boolean z2, String[] strArr, zn5[] zn5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = zn5VarArr;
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
