// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wd4 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final rp2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final td4 p;
    public final hp9 q;

    /* JADX WARN: Multi-variable type inference failed */
    public wd4(hp9 hp9Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, rp2 rp2Var, int i5, int i6, int i7, String str3, String str4, int i8, td4 td4Var) {
        this.q = hp9Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = rp2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = td4Var;
        a(str2, i8, hp9Var, 1);
        a(str4, i8, hp9Var, 2);
    }

    public static void a(String str, int i, hp9 hp9Var, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        xu4 listIterator = hp9Var.listIterator(0);
        while (listIterator.hasNext()) {
            vd4 vd4Var = (vd4) listIterator.next();
            if ((i2 == 1 ? vd4Var.d : vd4Var.e) == null) {
                if (c == 1) {
                    return;
                } else {
                    c = 2;
                }
            } else if (c == 2) {
                return;
            } else {
                c = 1;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wd4)) {
            return false;
        }
        wd4 wd4Var = (wd4) obj;
        return Objects.equals(this.q, wd4Var.q) && this.a == wd4Var.a && this.b == wd4Var.b && this.c == wd4Var.c && this.d == wd4Var.d && this.e == wd4Var.e && Objects.equals(this.f, wd4Var.f) && Objects.equals(this.g, wd4Var.g) && this.h == wd4Var.h && Objects.equals(this.i, wd4Var.i) && this.j == wd4Var.j && this.k == wd4Var.k && this.l == wd4Var.l && Objects.equals(this.m, wd4Var.m) && Objects.equals(this.n, wd4Var.n) && this.o == wd4Var.o && this.p == wd4Var.p;
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
