// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zr2 implements us7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ a38 e;

    public /* synthetic */ zr2(a38 a38Var, df dfVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = a38Var;
        this.b = dfVar;
        this.c = j;
        this.d = z;
    }

    @Override // us7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        df dfVar = this.b;
        a38 a38Var = this.e;
        switch (b) {
            case 0:
                bs2 bs2Var = (bs2) a38Var;
                dfVar.dismiss();
                if (j != 0) {
                    bs2Var.b = -j;
                    bs2Var.c = bs2Var.getMessagesController().O0(Long.valueOf(j));
                    bs2Var.i0(j2, z);
                    break;
                }
                break;
            default:
                it2 it2Var = (it2) a38Var;
                dfVar.dismiss();
                if (j != 0) {
                    it2Var.B0(kq7.w1(it2Var.a).O0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
