// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bv6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vr6(bv6 bv6Var, int i, boolean z, boolean z2) {
        this.b = bv6Var;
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
        bv6 bv6Var = this.b;
        switch (b) {
            case 0:
                bv6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = bv6Var.N;
                bv6Var.N = z3;
                bv6Var.c2(z2, z, true);
                bv6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ vr6(bv6 bv6Var, boolean z, boolean z2, boolean z3) {
        this.b = bv6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
