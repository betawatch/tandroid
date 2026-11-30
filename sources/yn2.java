// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yn2 implements ph7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hq7 e;

    public /* synthetic */ yn2(hq7 hq7Var, id idVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = hq7Var;
        this.b = idVar;
        this.c = j;
        this.d = z;
    }

    @Override // ph7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        id idVar = this.b;
        hq7 hq7Var = this.e;
        switch (b) {
            case 0:
                ao2 ao2Var = (ao2) hq7Var;
                idVar.dismiss();
                if (j != 0) {
                    ao2Var.b = -j;
                    ao2Var.c = ao2Var.getMessagesController().M0(Long.valueOf(j));
                    ao2Var.Z(j2, z);
                    break;
                }
                break;
            default:
                hp2 hp2Var = (hp2) hq7Var;
                idVar.dismiss();
                if (j != 0) {
                    hp2Var.G0(ef7.s1(hp2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
