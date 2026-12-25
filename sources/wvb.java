// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class wvb {
    public llc b;
    public tf4 c;
    public y68 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final w68 a = new w68();
    public t7b j = new t7b((byte) 2, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(yd8 yd8Var) {
        byte[] bArr = yd8Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            yd8Var.O(4);
            yd8Var.I();
        }
        int b = t9f.b(i, yd8Var);
        yd8Var.N(0);
        return b;
    }

    public abstract boolean c(yd8 yd8Var, long j, t7b t7bVar);

    public void d(boolean z) {
        if (z) {
            this.j = new t7b((byte) 2, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
