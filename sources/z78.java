// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ocb b;

    public /* synthetic */ z78(ocb ocbVar, byte b) {
        this.a = b;
        this.b = ocbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ocb ocbVar = this.b;
        switch (b) {
            case 0:
                ocbVar.dismiss();
                break;
            case 1:
                ocbVar.dismiss();
                break;
            default:
                ocbVar.onBackPressed();
                break;
        }
    }
}
