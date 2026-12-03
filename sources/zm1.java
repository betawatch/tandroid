// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ zm1(cw1 cw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.U9(j2, j);
                break;
            default:
                cw1Var.s9(j2, j);
                break;
        }
    }
}
