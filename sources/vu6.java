// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vu6 {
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
    public final oq5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final kq5 g;
    public final byte[] h;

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

    public vu6(uu6 uu6Var) {
        kze.p((uu6Var.f && uu6Var.b == null) ? false : true);
        UUID uuid = uu6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = uu6Var.b;
        this.c = uu6Var.c;
        this.d = uu6Var.d;
        this.f = uu6Var.f;
        this.e = uu6Var.e;
        this.g = uu6Var.g;
        byte[] bArr = uu6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu6)) {
            return false;
        }
        vu6 vu6Var = (vu6) obj;
        return this.a.equals(vu6Var.a) && Objects.equals(this.b, vu6Var.b) && Objects.equals(this.c, vu6Var.c) && this.d == vu6Var.d && this.f == vu6Var.f && this.e == vu6Var.e && this.g.equals(vu6Var.g) && Arrays.equals(this.h, vu6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
