// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class wmb {
    public dcc b;
    public db4 c;
    public tz7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final rz7 a = new rz7();
    public qq4 j = new qq4((byte) 28);

    public void a(long j) {
        this.g = j;
    }

    public long b(s68 s68Var) {
        byte[] bArr = s68Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            s68Var.O(4);
            s68Var.I();
        }
        int b = wwe.b(i, s68Var);
        s68Var.N(0);
        return b;
    }

    public abstract boolean c(s68 s68Var, long j, qq4 qq4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new qq4((byte) 28);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
