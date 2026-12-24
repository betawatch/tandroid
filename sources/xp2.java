// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xp2 implements ym7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ tw7 e;

    public /* synthetic */ xp2(tw7 tw7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = tw7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override // ym7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                zp2 zp2Var = (zp2) tw7Var;
                deVar.dismiss();
                if (j != 0) {
                    zp2Var.b = -j;
                    zp2Var.c = zp2Var.getMessagesController().M0(Long.valueOf(j));
                    zp2Var.a0(j2, z);
                    break;
                }
                break;
            default:
                gr2 gr2Var = (gr2) tw7Var;
                deVar.dismiss();
                if (j != 0) {
                    gr2Var.B0(pk7.u1(gr2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
