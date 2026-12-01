// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q6c b;

    public /* synthetic */ z5c(q6c q6cVar, byte b) {
        this.a = b;
        this.b = q6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q6c q6cVar = this.b;
        switch (b) {
            case 0:
                if (q6cVar.i()) {
                    q6cVar.j();
                    break;
                }
                break;
            default:
                g6c g6cVar = q6cVar.K;
                g6cVar.F1(true);
                e6c e6cVar = q6cVar.y;
                e6cVar.F1(true);
                q6cVar.N.a(true, true);
                gl.W3(e6cVar);
                gl.W3(g6cVar);
                break;
        }
    }
}
