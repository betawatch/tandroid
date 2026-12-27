// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yr2 implements gs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ m28 e;

    public /* synthetic */ yr2(m28 m28Var, df dfVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = m28Var;
        this.b = dfVar;
        this.c = j;
        this.d = z;
    }

    @Override // gs7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        df dfVar = this.b;
        m28 m28Var = this.e;
        switch (b) {
            case 0:
                as2 as2Var = (as2) m28Var;
                dfVar.dismiss();
                if (j != 0) {
                    as2Var.b = -j;
                    as2Var.c = as2Var.getMessagesController().O0(Long.valueOf(j));
                    as2Var.i0(j2, z);
                    break;
                }
                break;
            default:
                ht2 ht2Var = (ht2) m28Var;
                dfVar.dismiss();
                if (j != 0) {
                    ht2Var.B0(wp7.w1(ht2Var.a).O0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
