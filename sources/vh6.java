// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yk6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vh6(yk6 yk6Var, int i, boolean z, boolean z2) {
        this.b = yk6Var;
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
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                yk6Var.K1(z3, z2, z);
                break;
            default:
                boolean z4 = yk6Var.K;
                yk6Var.K = z3;
                yk6Var.K1(z2, z, true);
                yk6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ vh6(yk6 yk6Var, boolean z, boolean z2, boolean z3) {
        this.b = yk6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
