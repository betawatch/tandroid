// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zt6 implements Runnable {
    public final /* synthetic */ cw6 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long h;
    public final /* synthetic */ int n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zt6(cw6 cw6Var, long j, boolean z, int i, int i2, int i3, long j2, int i4) {
        this.a = cw6Var;
        this.b = j;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.h = j2;
        this.n = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.b;
        boolean B = nth.B(j);
        boolean z = this.c;
        int i = this.d;
        byte b = this.e;
        boolean z2 = z && (i == -1 || (i == 0 && b == 2)) && !B;
        cw6 cw6Var = this.a;
        long j2 = this.h;
        if (z2 || (this.f == 1 && !B)) {
            cw6Var.g0(b, this.n, j, j2, false);
        }
        if (z2) {
            return;
        }
        if (!z) {
            cw6Var.M1(b, i, j, j2);
        }
        cw6Var.getNotificationCenter().k(ws7.Y, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf((z && i == -1) ? 0 : i), Boolean.valueOf(z), Integer.valueOf(b));
    }
}
