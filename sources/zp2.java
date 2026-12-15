// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp2 implements ql7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ kv7 e;

    public /* synthetic */ zp2(kv7 kv7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = kv7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override // ql7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        kv7 kv7Var = this.e;
        switch (b) {
            case 0:
                bq2 bq2Var = (bq2) kv7Var;
                deVar.dismiss();
                if (j != 0) {
                    bq2Var.b = -j;
                    bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
                    bq2Var.b0(j2, z);
                    break;
                }
                break;
            default:
                ir2 ir2Var = (ir2) kv7Var;
                deVar.dismiss();
                if (j != 0) {
                    ir2Var.A0(ij7.s1(ir2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
