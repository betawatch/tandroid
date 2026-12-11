// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r9c b;

    public /* synthetic */ z8c(r9c r9cVar, byte b) {
        this.a = b;
        this.b = r9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r9c r9cVar = this.b;
        switch (b) {
            case 0:
                if (r9cVar.i()) {
                    r9cVar.j();
                    break;
                }
                break;
            default:
                h9c h9cVar = r9cVar.K;
                h9cVar.G1(true);
                f9c f9cVar = r9cVar.y;
                f9cVar.G1(true);
                r9cVar.N.a(true, true);
                am.Y3(f9cVar);
                am.Y3(h9cVar);
                break;
        }
    }
}
