// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5a b;

    public /* synthetic */ z4a(e5a e5aVar, byte b) {
        this.a = b;
        this.b = e5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                e5aVar.e1(true);
                break;
            case 1:
                e5aVar.j1(true, false);
                break;
            case 2:
                e5aVar.Z0();
                break;
            case 3:
                e5aVar.j1(true, false);
                break;
            case 4:
                e5aVar.j1(true, false);
                break;
            case 5:
                e5aVar.j1(true, false);
                break;
            case 6:
                e5aVar.Z1.clear();
                e5aVar.a2.clear();
                e5aVar.dismiss();
                break;
            default:
                e5aVar.dismiss();
                break;
        }
    }
}
