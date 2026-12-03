// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z2b b;
    public final /* synthetic */ long c;

    public /* synthetic */ y2b(z2b z2bVar, long j, byte b) {
        this.a = b;
        this.b = z2bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                z2bVar.q.c0(z2bVar.b, z2bVar.c, this.c, true, true, z2bVar.n);
                break;
            default:
                z2bVar.q.c0(z2bVar.b, z2bVar.c, this.c, true, true, z2bVar.n);
                break;
        }
    }
}
