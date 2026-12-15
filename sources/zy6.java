// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zy6 {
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
    public final av5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final wu5 g;
    public final byte[] h;

    static {
        String str = gmc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public zy6(yy6 yy6Var) {
        a7f.p((yy6Var.f && yy6Var.b == null) ? false : true);
        UUID uuid = yy6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = yy6Var.b;
        this.c = yy6Var.c;
        this.d = yy6Var.d;
        this.f = yy6Var.f;
        this.e = yy6Var.e;
        this.g = yy6Var.g;
        byte[] bArr = yy6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy6)) {
            return false;
        }
        zy6 zy6Var = (zy6) obj;
        return this.a.equals(zy6Var.a) && Objects.equals(this.b, zy6Var.b) && Objects.equals(this.c, zy6Var.c) && this.d == zy6Var.d && this.f == zy6Var.f && this.e == zy6Var.e && this.g.equals(zy6Var.g) && Arrays.equals(this.h, zy6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
