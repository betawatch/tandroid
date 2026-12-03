// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3b b;
    public final /* synthetic */ long c;

    public /* synthetic */ z2b(a3b a3bVar, long j, byte b) {
        this.a = b;
        this.b = a3bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a3b a3bVar = this.b;
        switch (b) {
            case 0:
                a3bVar.q.c0(a3bVar.b, a3bVar.c, this.c, true, true, a3bVar.n);
                break;
            default:
                a3bVar.q.c0(a3bVar.b, a3bVar.c, this.c, true, true, a3bVar.n);
                break;
        }
    }
}
