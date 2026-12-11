// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vw4 {
    public static final j23 k = new j23((byte) 21);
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

    public vw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(vw4 vw4Var, vw4 vw4Var2) {
        long j = vw4Var.d;
        long j2 = vw4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = vw4Var.c;
        return z != vw4Var2.c ? z ? 1 : -1 : Integer.compare(vw4Var2.a, vw4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(vw4 vw4Var) {
        if (this.a != vw4Var.a || this.c != vw4Var.c || this.b != vw4Var.b || this.d != vw4Var.d || this.f != vw4Var.f || this.g != vw4Var.g || this.h != vw4Var.h || this.i != vw4Var.i || this.j != vw4Var.j) {
            return false;
        }
        String str = vw4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
