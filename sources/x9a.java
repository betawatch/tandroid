// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9a b;

    public /* synthetic */ x9a(y9a y9aVar, byte b) {
        this.a = b;
        this.b = y9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y9a y9aVar = this.b;
        switch (b) {
            case 0:
                y9aVar.dismiss();
                break;
            default:
                y9aVar.b();
                break;
        }
    }
}
