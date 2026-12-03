// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yw6 {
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
    public final vw6 c;
    public final pw6 d;
    public final List e;
    public final String f;
    public final ks5 g;
    public final long h;

    static {
        String str = hic.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public yw6(Uri uri, String str, vw6 vw6Var, pw6 pw6Var, List list, String str2, ks5 ks5Var, long j2) {
        this.a = uri;
        this.b = jk7.n(str);
        this.c = vw6Var;
        this.d = pw6Var;
        this.e = list;
        this.f = str2;
        this.g = ks5Var;
        hs5 p2 = ks5.p();
        for (int i2 = 0; i2 < ks5Var.size(); i2++) {
            cx6 cx6Var = (cx6) ks5Var.get(i2);
            bx6 bx6Var = new bx6();
            bx6Var.a = cx6Var.a;
            bx6Var.b = cx6Var.b;
            bx6Var.c = cx6Var.c;
            bx6Var.d = cx6Var.d;
            bx6Var.e = cx6Var.e;
            bx6Var.f = cx6Var.f;
            bx6Var.g = cx6Var.g;
            p2.c(new ax6(bx6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw6)) {
            return false;
        }
        yw6 yw6Var = (yw6) obj;
        return this.a.equals(yw6Var.a) && Objects.equals(this.b, yw6Var.b) && Objects.equals(this.c, yw6Var.c) && Objects.equals(this.d, yw6Var.d) && this.e.equals(yw6Var.e) && Objects.equals(this.f, yw6Var.f) && this.g.equals(yw6Var.g) && this.h == yw6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        vw6 vw6Var = this.c;
        int hashCode3 = (hashCode2 + (vw6Var == null ? 0 : vw6Var.hashCode())) * 31;
        pw6 pw6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (pw6Var == null ? 0 : pw6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
