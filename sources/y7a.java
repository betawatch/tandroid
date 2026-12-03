// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8a b;

    public /* synthetic */ y7a(d8a d8aVar, byte b) {
        this.a = b;
        this.b = d8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                d8aVar.Y0(true);
                break;
            case 1:
                d8aVar.d1(true, false);
                break;
            case 2:
                d8aVar.T0();
                break;
            case 3:
                d8aVar.d1(true, false);
                break;
            case 4:
                d8aVar.d1(true, false);
                break;
            case 5:
                d8aVar.d1(true, false);
                break;
            case 6:
                d8aVar.V1.clear();
                d8aVar.W1.clear();
                d8aVar.dismiss();
                break;
            default:
                d8aVar.dismiss();
                break;
        }
    }
}
