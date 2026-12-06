// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7c b;

    public /* synthetic */ z6c(a7c a7cVar, byte b) {
        this.a = b;
        this.b = a7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a7c a7cVar = this.b;
        switch (b) {
            case 0:
                a7cVar.F = null;
                if (a7cVar.G != -1) {
                    a7cVar.H.getNotificationCenter().j(a7cVar.G);
                    a7cVar.G = -1;
                    break;
                }
                break;
            default:
                a7cVar.F = null;
                if (a7cVar.G != -1) {
                    a7cVar.H.getNotificationCenter().j(a7cVar.G);
                    a7cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
