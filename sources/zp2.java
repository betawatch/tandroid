// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zp2 implements ul7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ov7 e;

    public /* synthetic */ zp2(ov7 ov7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = ov7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override // ul7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        ov7 ov7Var = this.e;
        switch (b) {
            case 0:
                bq2 bq2Var = (bq2) ov7Var;
                deVar.dismiss();
                if (j != 0) {
                    bq2Var.b = -j;
                    bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
                    bq2Var.b0(j2, z);
                    break;
                }
                break;
            default:
                ir2 ir2Var = (ir2) ov7Var;
                deVar.dismiss();
                if (j != 0) {
                    ir2Var.A0(mj7.s1(ir2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
