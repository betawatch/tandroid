// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xw4 {
    public static final l23 k = new l23((byte) 21);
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

    public xw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(xw4 xw4Var, xw4 xw4Var2) {
        long j = xw4Var.d;
        long j2 = xw4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = xw4Var.c;
        return z != xw4Var2.c ? z ? 1 : -1 : Integer.compare(xw4Var2.a, xw4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(xw4 xw4Var) {
        if (this.a != xw4Var.a || this.c != xw4Var.c || this.b != xw4Var.b || this.d != xw4Var.d || this.f != xw4Var.f || this.g != xw4Var.g || this.h != xw4Var.h || this.i != xw4Var.i || this.j != xw4Var.j) {
            return false;
        }
        String str = xw4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
