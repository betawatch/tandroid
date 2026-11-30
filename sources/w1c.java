// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1c b;

    public /* synthetic */ w1c(x1c x1cVar, byte b) {
        this.a = b;
        this.b = x1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x1c x1cVar = this.b;
        switch (b) {
            case 0:
                x1cVar.F = null;
                if (x1cVar.G != -1) {
                    x1cVar.H.getNotificationCenter().j(x1cVar.G);
                    x1cVar.G = -1;
                    break;
                }
                break;
            default:
                x1cVar.F = null;
                if (x1cVar.G != -1) {
                    x1cVar.H.getNotificationCenter().j(x1cVar.G);
                    x1cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
