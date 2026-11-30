// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ afa b;

    public /* synthetic */ zea(afa afaVar, byte b) {
        this.a = b;
        this.b = afaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        afa afaVar = this.b;
        switch (b) {
            case 0:
                if (afaVar.x) {
                    afaVar.d();
                    break;
                }
                break;
            default:
                afaVar.invalidateSelf();
                break;
        }
    }
}
