// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xn2 implements mg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ap7 e;

    public /* synthetic */ xn2(ap7 ap7Var, hd hdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = ap7Var;
        this.b = hdVar;
        this.c = j;
        this.d = z;
    }

    @Override // mg7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        hd hdVar = this.b;
        ap7 ap7Var = this.e;
        switch (b) {
            case 0:
                zn2 zn2Var = (zn2) ap7Var;
                hdVar.dismiss();
                if (j != 0) {
                    zn2Var.b = -j;
                    zn2Var.c = zn2Var.getMessagesController().M0(Long.valueOf(j));
                    zn2Var.Y(j2, z);
                    break;
                }
                break;
            default:
                gp2 gp2Var = (gp2) ap7Var;
                hdVar.dismiss();
                if (j != 0) {
                    gp2Var.G0(ce7.s1(gp2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
