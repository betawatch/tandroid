// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ak6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xg6(ak6 ak6Var, int i, boolean z, boolean z2) {
        this.b = ak6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                ak6Var.K1(z3, z2, z);
                break;
            default:
                boolean z4 = ak6Var.K;
                ak6Var.K = z3;
                ak6Var.K1(z2, z, true);
                ak6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ xg6(ak6 ak6Var, boolean z, boolean z2, boolean z3) {
        this.b = ak6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
