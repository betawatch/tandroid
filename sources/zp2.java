// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zp2 implements tl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nv7 e;

    public /* synthetic */ zp2(nv7 nv7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = nv7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override // tl7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        nv7 nv7Var = this.e;
        switch (b) {
            case 0:
                bq2 bq2Var = (bq2) nv7Var;
                deVar.dismiss();
                if (j != 0) {
                    bq2Var.b = -j;
                    bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
                    bq2Var.b0(j2, z);
                    break;
                }
                break;
            default:
                ir2 ir2Var = (ir2) nv7Var;
                deVar.dismiss();
                if (j != 0) {
                    ir2Var.A0(lj7.s1(ir2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
