// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zs5 {
    public final String a;
    public final Uri b;
    public final Uri c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final ArrayList h;
    public final boolean i;
    public final long j;
    public final long k;
    public final r06 l;
    public final r06 m;
    public final up9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public zs5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        v2h.f(uri == null ? uri2 != null : uri2 == null);
        this.a = str;
        this.b = uri;
        this.c = uri2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = arrayList;
        this.i = z;
        this.j = j5;
        this.k = j6;
        this.l = r06.q(arrayList2);
        this.m = r06.q(arrayList3);
        this.n = r06.x(new u43((byte) 26), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs5)) {
            return false;
        }
        zs5 zs5Var = (zs5) obj;
        return this.d == zs5Var.d && this.e == zs5Var.e && this.f == zs5Var.f && this.g == zs5Var.g && this.i == zs5Var.i && this.j == zs5Var.j && this.k == zs5Var.k && this.o == zs5Var.o && this.r == zs5Var.r && this.s == zs5Var.s && this.a.equals(zs5Var.a) && Objects.equals(this.b, zs5Var.b) && Objects.equals(this.c, zs5Var.c) && this.h.equals(zs5Var.h) && Objects.equals(this.l, zs5Var.l) && Objects.equals(this.m, zs5Var.m) && Objects.equals(this.n, zs5Var.n) && Objects.equals(this.p, zs5Var.p) && Objects.equals(this.q, zs5Var.q) && Objects.equals(this.t, zs5Var.t);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t);
    }
}
