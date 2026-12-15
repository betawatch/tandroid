// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zp2 implements wl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ qv7 e;

    public /* synthetic */ zp2(qv7 qv7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = qv7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override // wl7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        qv7 qv7Var = this.e;
        switch (b) {
            case 0:
                bq2 bq2Var = (bq2) qv7Var;
                deVar.dismiss();
                if (j != 0) {
                    bq2Var.b = -j;
                    bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
                    bq2Var.b0(j2, z);
                    break;
                }
                break;
            default:
                ir2 ir2Var = (ir2) qv7Var;
                deVar.dismiss();
                if (j != 0) {
                    ir2Var.A0(oj7.s1(ir2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
