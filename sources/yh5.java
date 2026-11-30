// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yh5 {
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
    public final op5 l;
    public final op5 m;
    public final rb9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public yh5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        yye.f(uri == null ? uri2 != null : uri2 == null);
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
        this.l = op5.q(arrayList2);
        this.m = op5.q(arrayList3);
        this.n = op5.w(new o03((byte) 23), arrayList4);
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
        if (!(obj instanceof yh5)) {
            return false;
        }
        yh5 yh5Var = (yh5) obj;
        return this.d == yh5Var.d && this.e == yh5Var.e && this.f == yh5Var.f && this.g == yh5Var.g && this.i == yh5Var.i && this.j == yh5Var.j && this.k == yh5Var.k && this.o == yh5Var.o && this.r == yh5Var.r && this.s == yh5Var.s && this.a.equals(yh5Var.a) && Objects.equals(this.b, yh5Var.b) && Objects.equals(this.c, yh5Var.c) && this.h.equals(yh5Var.h) && Objects.equals(this.l, yh5Var.l) && Objects.equals(this.m, yh5Var.m) && Objects.equals(this.n, yh5Var.n) && Objects.equals(this.p, yh5Var.p) && Objects.equals(this.q, yh5Var.q) && Objects.equals(this.t, yh5Var.t);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t);
    }
}
