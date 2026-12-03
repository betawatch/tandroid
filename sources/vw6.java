// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vw6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final os5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final ks5 g;
    public final byte[] h;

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

    public vw6(uw6 uw6Var) {
        v2f.p((uw6Var.f && uw6Var.b == null) ? false : true);
        UUID uuid = uw6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = uw6Var.b;
        this.c = uw6Var.c;
        this.d = uw6Var.d;
        this.f = uw6Var.f;
        this.e = uw6Var.e;
        this.g = uw6Var.g;
        byte[] bArr = uw6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw6)) {
            return false;
        }
        vw6 vw6Var = (vw6) obj;
        return this.a.equals(vw6Var.a) && Objects.equals(this.b, vw6Var.b) && Objects.equals(this.c, vw6Var.c) && this.d == vw6Var.d && this.f == vw6Var.f && this.e == vw6Var.e && this.g.equals(vw6Var.g) && Arrays.equals(this.h, vw6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
