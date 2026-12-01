// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z0d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ b1d b;
    public final /* synthetic */ a1d c;
    public final /* synthetic */ q0d d;

    public /* synthetic */ z0d(b1d b1dVar, q0d q0dVar, a1d a1dVar) {
        this.b = b1dVar;
        this.d = q0dVar;
        this.c = a1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q0d q0dVar = this.d;
        a1d a1dVar = this.c;
        b1d b1dVar = this.b;
        switch (b) {
            case 0:
                if (q0dVar == null) {
                    if (a1dVar.e == null) {
                        b1dVar.e(a1dVar);
                        break;
                    } else {
                        b1dVar.c(a1dVar);
                        break;
                    }
                } else {
                    b1dVar.a(a1dVar, q0dVar);
                    break;
                }
            default:
                b1dVar.a(a1dVar, q0dVar);
                break;
        }
    }

    public /* synthetic */ z0d(b1d b1dVar, a1d a1dVar, q0d q0dVar) {
        this.b = b1dVar;
        this.c = a1dVar;
        this.d = q0dVar;
    }
}
