// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y47 {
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
    public final yz5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final uz5 g;
    public final byte[] h;

    static {
        String str = ovc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public y47(x47 x47Var) {
        nif.q((x47Var.f && x47Var.b == null) ? false : true);
        UUID uuid = x47Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = x47Var.b;
        this.c = x47Var.c;
        this.d = x47Var.d;
        this.f = x47Var.f;
        this.e = x47Var.e;
        this.g = x47Var.g;
        byte[] bArr = x47Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y47)) {
            return false;
        }
        y47 y47Var = (y47) obj;
        return this.a.equals(y47Var.a) && Objects.equals(this.b, y47Var.b) && Objects.equals(this.c, y47Var.c) && this.d == y47Var.d && this.f == y47Var.f && this.e == y47Var.e && this.g.equals(y47Var.g) && Arrays.equals(this.h, y47Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
