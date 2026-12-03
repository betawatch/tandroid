// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class w1d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ y1d b;
    public final /* synthetic */ x1d c;
    public final /* synthetic */ m1d d;

    public /* synthetic */ w1d(y1d y1dVar, m1d m1dVar, x1d x1dVar) {
        this.b = y1dVar;
        this.d = m1dVar;
        this.c = x1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m1d m1dVar = this.d;
        x1d x1dVar = this.c;
        y1d y1dVar = this.b;
        switch (b) {
            case 0:
                if (m1dVar == null) {
                    if (x1dVar.e == null) {
                        y1dVar.e(x1dVar);
                        break;
                    } else {
                        y1dVar.c(x1dVar);
                        break;
                    }
                } else {
                    y1dVar.a(x1dVar, m1dVar);
                    break;
                }
            default:
                y1dVar.a(x1dVar, m1dVar);
                break;
        }
    }

    public /* synthetic */ w1d(y1d y1dVar, x1d x1dVar, m1d m1dVar) {
        this.b = y1dVar;
        this.c = x1dVar;
        this.d = m1dVar;
    }
}
