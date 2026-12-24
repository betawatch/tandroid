// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class w48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h58 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ w48(h58 h58Var, long j, long j2, byte b) {
        this.a = b;
        this.b = h58Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.J = j2;
                h58Var.K = j;
                break;
            default:
                h58Var.i(j2, j);
                break;
        }
    }
}
