// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6c b;

    public /* synthetic */ x5c(o6c o6cVar, byte b) {
        this.a = b;
        this.b = o6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o6c o6cVar = this.b;
        switch (b) {
            case 0:
                if (o6cVar.i()) {
                    o6cVar.j();
                    break;
                }
                break;
            default:
                e6c e6cVar = o6cVar.K;
                e6cVar.F1(true);
                c6c c6cVar = o6cVar.y;
                c6cVar.F1(true);
                o6cVar.N.a(true, true);
                gl.W3(c6cVar);
                gl.W3(e6cVar);
                break;
        }
    }
}
