// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ev6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yr6(ev6 ev6Var, int i, boolean z, boolean z2) {
        this.b = ev6Var;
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
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                ev6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = ev6Var.N;
                ev6Var.N = z3;
                ev6Var.c2(z2, z, true);
                ev6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ yr6(ev6 ev6Var, boolean z, boolean z2, boolean z3) {
        this.b = ev6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
