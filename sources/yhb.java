// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class yhb {
    public c7c b;
    public m94 c;
    public tv7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final rv7 a = new rv7();
    public xhb j = new xhb((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(n28 n28Var) {
        byte[] bArr = n28Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            n28Var.O(4);
            n28Var.I();
        }
        int b = lre.b(i, n28Var);
        n28Var.N(0);
        return b;
    }

    public abstract boolean c(n28 n28Var, long j, xhb xhbVar);

    public void d(boolean z) {
        if (z) {
            this.j = new xhb((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
