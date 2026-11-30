// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ypa b;

    public /* synthetic */ wpa(ypa ypaVar, byte b) {
        this.a = b;
        this.b = ypaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ypa ypaVar = this.b;
        switch (b) {
            case 0:
                ypaVar.W0 = false;
                if (!ypaVar.Z0 && ypaVar.X0) {
                    ypaVar.x(true);
                    break;
                }
                break;
            case 1:
                ypaVar.W0 = false;
                break;
            case 2:
                ypaVar.Z0 = false;
                if (!ypaVar.W0 && ypaVar.X0) {
                    ypaVar.x(true);
                    break;
                }
                break;
            default:
                ypaVar.Z0 = false;
                break;
        }
    }
}
