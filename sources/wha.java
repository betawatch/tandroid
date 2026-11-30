// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sla b;
    public final /* synthetic */ int c;

    public /* synthetic */ wha(sla slaVar, int i, byte b) {
        this.a = b;
        this.b = slaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sla slaVar = this.b;
        switch (b) {
            case 0:
                slaVar.U0(i, slaVar.m1, slaVar.y1);
                break;
            case 1:
                slaVar.n1(i, false);
                break;
            case 2:
                slaVar.o1(i);
                break;
            case 3:
                slaVar.V0(i, slaVar.m1, slaVar.y1);
                break;
            default:
                slaVar.o1(i);
                break;
        }
    }
}
