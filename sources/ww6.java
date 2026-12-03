// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ww6 {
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
    public final tw6 c;
    public final nw6 d;
    public final List e;
    public final String f;
    public final is5 g;
    public final long h;

    static {
        String str = gic.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ww6(Uri uri, String str, tw6 tw6Var, nw6 nw6Var, List list, String str2, is5 is5Var, long j2) {
        this.a = uri;
        this.b = ik7.n(str);
        this.c = tw6Var;
        this.d = nw6Var;
        this.e = list;
        this.f = str2;
        this.g = is5Var;
        fs5 p2 = is5.p();
        for (int i2 = 0; i2 < is5Var.size(); i2++) {
            ax6 ax6Var = (ax6) is5Var.get(i2);
            zw6 zw6Var = new zw6();
            zw6Var.a = ax6Var.a;
            zw6Var.b = ax6Var.b;
            zw6Var.c = ax6Var.c;
            zw6Var.d = ax6Var.d;
            zw6Var.e = ax6Var.e;
            zw6Var.f = ax6Var.f;
            zw6Var.g = ax6Var.g;
            p2.c(new yw6(zw6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww6)) {
            return false;
        }
        ww6 ww6Var = (ww6) obj;
        return this.a.equals(ww6Var.a) && Objects.equals(this.b, ww6Var.b) && Objects.equals(this.c, ww6Var.c) && Objects.equals(this.d, ww6Var.d) && this.e.equals(ww6Var.e) && Objects.equals(this.f, ww6Var.f) && this.g.equals(ww6Var.g) && this.h == ww6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        tw6 tw6Var = this.c;
        int hashCode3 = (hashCode2 + (tw6Var == null ? 0 : tw6Var.hashCode())) * 31;
        nw6 nw6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (nw6Var == null ? 0 : nw6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
