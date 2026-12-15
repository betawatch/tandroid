// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zn5 {
    public final is4 a;
    public final String b;
    public final String c;

    public zn5(is4 is4Var, String str, String str2) {
        hs4 a = is4Var.a();
        a.a = null;
        a.l = null;
        this.a = new is4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn5)) {
            return false;
        }
        zn5 zn5Var = (zn5) obj;
        return this.a.equals(zn5Var.a) && Objects.equals(this.b, zn5Var.b) && Objects.equals(this.c, zn5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
