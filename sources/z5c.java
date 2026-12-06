// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class z5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6c b;
    public final /* synthetic */ long c;

    public /* synthetic */ z5c(l6c l6cVar, long j, byte b) {
        this.a = b;
        this.b = l6cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                l6cVar.c.put(j, 0);
                l6cVar.getNotificationCenter().k(yt7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                l6cVar.n(0, j, false);
                break;
        }
    }
}
