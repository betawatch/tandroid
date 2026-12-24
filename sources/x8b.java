// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8b b;
    public final /* synthetic */ long c;

    public /* synthetic */ x8b(y8b y8bVar, long j, byte b) {
        this.a = b;
        this.b = y8bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y8b y8bVar = this.b;
        switch (b) {
            case 0:
                y8bVar.q.c0(y8bVar.b, y8bVar.c, this.c, true, true, y8bVar.n);
                break;
            default:
                y8bVar.q.c0(y8bVar.b, y8bVar.c, this.c, true, true, y8bVar.n);
                break;
        }
    }
}
