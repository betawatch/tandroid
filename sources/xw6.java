// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xw6 {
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
    public final uw6 c;
    public final ow6 d;
    public final List e;
    public final String f;
    public final js5 g;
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

    public xw6(Uri uri, String str, uw6 uw6Var, ow6 ow6Var, List list, String str2, js5 js5Var, long j2) {
        this.a = uri;
        this.b = jk7.n(str);
        this.c = uw6Var;
        this.d = ow6Var;
        this.e = list;
        this.f = str2;
        this.g = js5Var;
        gs5 p2 = js5.p();
        for (int i2 = 0; i2 < js5Var.size(); i2++) {
            bx6 bx6Var = (bx6) js5Var.get(i2);
            ax6 ax6Var = new ax6();
            ax6Var.a = bx6Var.a;
            ax6Var.b = bx6Var.b;
            ax6Var.c = bx6Var.c;
            ax6Var.d = bx6Var.d;
            ax6Var.e = bx6Var.e;
            ax6Var.f = bx6Var.f;
            ax6Var.g = bx6Var.g;
            p2.c(new zw6(ax6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xw6)) {
            return false;
        }
        xw6 xw6Var = (xw6) obj;
        return this.a.equals(xw6Var.a) && Objects.equals(this.b, xw6Var.b) && Objects.equals(this.c, xw6Var.c) && Objects.equals(this.d, xw6Var.d) && this.e.equals(xw6Var.e) && Objects.equals(this.f, xw6Var.f) && this.g.equals(xw6Var.g) && this.h == xw6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        uw6 uw6Var = this.c;
        int hashCode3 = (hashCode2 + (uw6Var == null ? 0 : uw6Var.hashCode())) * 31;
        ow6 ow6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (ow6Var == null ? 0 : ow6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
