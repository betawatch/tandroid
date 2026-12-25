// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class y57 {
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
    public final v57 c;
    public final p57 d;
    public final List e;
    public final String f;
    public final x06 g;
    public final long h;

    static {
        String str = swc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public y57(Uri uri, String str, v57 v57Var, p57 p57Var, List list, String str2, x06 x06Var, long j2) {
        this.a = uri;
        this.b = lt7.n(str);
        this.c = v57Var;
        this.d = p57Var;
        this.e = list;
        this.f = str2;
        this.g = x06Var;
        v06 p2 = x06.p();
        for (int i2 = 0; i2 < x06Var.size(); i2++) {
            c67 c67Var = (c67) x06Var.get(i2);
            b67 b67Var = new b67();
            b67Var.a = c67Var.a;
            b67Var.b = c67Var.b;
            b67Var.c = c67Var.c;
            b67Var.d = c67Var.d;
            b67Var.e = c67Var.e;
            b67Var.f = c67Var.f;
            b67Var.g = c67Var.g;
            p2.c(new a67(b67Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y57)) {
            return false;
        }
        y57 y57Var = (y57) obj;
        return this.a.equals(y57Var.a) && Objects.equals(this.b, y57Var.b) && Objects.equals(this.c, y57Var.c) && Objects.equals(this.d, y57Var.d) && this.e.equals(y57Var.e) && Objects.equals(this.f, y57Var.f) && this.g.equals(y57Var.g) && this.h == y57Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        v57 v57Var = this.c;
        int hashCode3 = (hashCode2 + (v57Var == null ? 0 : v57Var.hashCode())) * 31;
        p57 p57Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (p57Var == null ? 0 : p57Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
