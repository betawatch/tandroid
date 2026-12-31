// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zv4 {
    public static final m03 k = new m03(22);
    public final int a;
    public final int b;
    public final boolean c;
    public final long d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;

    public zv4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = j;
        this.e = str;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = j2;
    }

    public static int a(zv4 zv4Var, zv4 zv4Var2) {
        long j = zv4Var.d;
        long j2 = zv4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = zv4Var.c;
        return z != zv4Var2.c ? z ? 1 : -1 : Integer.compare(zv4Var2.a, zv4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(zv4 zv4Var) {
        if (this.a != zv4Var.a || this.c != zv4Var.c || this.b != zv4Var.b || this.d != zv4Var.d || this.f != zv4Var.f || this.g != zv4Var.g || this.h != zv4Var.h || this.i != zv4Var.i || this.j != zv4Var.j) {
            return false;
        }
        String str = zv4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(zv4 zv4Var) {
        return this.a == zv4Var.a && this.c == zv4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
