// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ vh2(di2 di2Var, long j, byte b) {
        this.a = b;
        this.b = di2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        di2 di2Var = this.b;
        switch (b) {
            case 0:
                di2Var.n = j;
                di2Var.r = true;
                di2Var.k0();
                break;
            default:
                di2Var.p0(j);
                break;
        }
    }
}
