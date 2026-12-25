// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class w9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ long c;

    public /* synthetic */ w9b(ndb ndbVar, long j, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.Y1(j);
                break;
            case 1:
                ndbVar.Y1(j);
                break;
            case 2:
                u9b u9bVar = ndbVar.y3;
                ndbVar.D2(1, true, null);
                if (j > 0) {
                    cn.r(u9bVar);
                    cn.g3(u9bVar);
                    break;
                }
                break;
            case 3:
                ndbVar.Y1(j);
                break;
            case 4:
                thb thbVar = new thb(ndbVar.getContext(), ndbVar.K0, this.c, 10, null, new xab(ndbVar, new boolean[]{false}, (byte) 6), 0L);
                thbVar.setOnDismissListener(new fbb(ndbVar, (byte) 0));
                thbVar.show();
                break;
            case 5:
                ndbVar.Y1(j);
                break;
            case 6:
                ndbVar.U1(j);
                break;
            case 7:
                ndbVar.Y1(j);
                break;
            case 8:
                ndbVar.U1(j);
                break;
            case 9:
                ndbVar.Y1(j);
                break;
            case 10:
                ndbVar.U1(j);
                break;
            case 11:
                ndbVar.Y1(j);
                break;
            default:
                ndbVar.U1(j);
                break;
        }
    }
}
