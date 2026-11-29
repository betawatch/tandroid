// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yu6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final vu6 c;
    public final pu6 d;
    public final List e;
    public final String f;
    public final kq5 g;
    public final long h;

    static {
        String str = ifc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public yu6(Uri uri, String str, vu6 vu6Var, pu6 pu6Var, List list, String str2, kq5 kq5Var, long j2) {
        this.a = uri;
        this.b = hi7.n(str);
        this.c = vu6Var;
        this.d = pu6Var;
        this.e = list;
        this.f = str2;
        this.g = kq5Var;
        hq5 p2 = kq5.p();
        for (int i2 = 0; i2 < kq5Var.size(); i2++) {
            cv6 cv6Var = (cv6) kq5Var.get(i2);
            bv6 bv6Var = new bv6();
            bv6Var.a = cv6Var.a;
            bv6Var.b = cv6Var.b;
            bv6Var.c = cv6Var.c;
            bv6Var.d = cv6Var.d;
            bv6Var.e = cv6Var.e;
            bv6Var.f = cv6Var.f;
            bv6Var.g = cv6Var.g;
            p2.c(new av6(bv6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu6)) {
            return false;
        }
        yu6 yu6Var = (yu6) obj;
        return this.a.equals(yu6Var.a) && Objects.equals(this.b, yu6Var.b) && Objects.equals(this.c, yu6Var.c) && Objects.equals(this.d, yu6Var.d) && this.e.equals(yu6Var.e) && Objects.equals(this.f, yu6Var.f) && this.g.equals(yu6Var.g) && this.h == yu6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        vu6 vu6Var = this.c;
        int hashCode3 = (hashCode2 + (vu6Var == null ? 0 : vu6Var.hashCode())) * 31;
        pu6 pu6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (pu6Var == null ? 0 : pu6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
