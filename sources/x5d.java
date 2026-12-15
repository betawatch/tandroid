// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x5d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z5d b;
    public final /* synthetic */ y5d c;
    public final /* synthetic */ n5d d;

    public /* synthetic */ x5d(z5d z5dVar, n5d n5dVar, y5d y5dVar) {
        this.b = z5dVar;
        this.d = n5dVar;
        this.c = y5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n5d n5dVar = this.d;
        y5d y5dVar = this.c;
        z5d z5dVar = this.b;
        switch (b) {
            case 0:
                if (n5dVar == null) {
                    if (y5dVar.e == null) {
                        z5dVar.e(y5dVar);
                        break;
                    } else {
                        z5dVar.c(y5dVar);
                        break;
                    }
                } else {
                    z5dVar.a(y5dVar, n5dVar);
                    break;
                }
            default:
                z5dVar.a(y5dVar, n5dVar);
                break;
        }
    }

    public /* synthetic */ x5d(z5d z5dVar, y5d y5dVar, n5d n5dVar) {
        this.b = z5dVar;
        this.c = y5dVar;
        this.d = n5dVar;
    }
}
