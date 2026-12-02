// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ye2(gf2 gf2Var, long j, byte b) {
        this.a = b;
        this.b = gf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gf2 gf2Var = this.b;
        switch (b) {
            case 0:
                gf2Var.n = j;
                gf2Var.r = true;
                gf2Var.d0();
                break;
            default:
                gf2Var.i0(j);
                break;
        }
    }
}
