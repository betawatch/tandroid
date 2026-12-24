// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cp6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wl6(cp6 cp6Var, int i, boolean z, boolean z2) {
        this.b = cp6Var;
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
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                cp6Var.V1(z3, z2, z);
                break;
            default:
                boolean z4 = cp6Var.K;
                cp6Var.K = z3;
                cp6Var.V1(z2, z, true);
                cp6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ wl6(cp6 cp6Var, boolean z, boolean z2, boolean z3) {
        this.b = cp6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
