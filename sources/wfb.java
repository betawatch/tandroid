// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;
    public final /* synthetic */ long c;

    public /* synthetic */ wfb(xfb xfbVar, long j, byte b) {
        this.a = b;
        this.b = xfbVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.q.c0(xfbVar.b, xfbVar.c, this.c, true, true, xfbVar.n);
                break;
            default:
                xfbVar.q.c0(xfbVar.b, xfbVar.c, this.c, true, true, xfbVar.n);
                break;
        }
    }
}
