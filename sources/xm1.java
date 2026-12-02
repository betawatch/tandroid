// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xm1(bw1 bw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.U9(j2, j);
                break;
            default:
                bw1Var.s9(j2, j);
                break;
        }
    }
}
