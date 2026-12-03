// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vtb b;

    public /* synthetic */ wn4(vtb vtbVar, byte b) {
        this.a = b;
        this.b = vtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vtb vtbVar = this.b;
        switch (b) {
            case 0:
                ds7.e().k(ds7.w4, vtbVar, Boolean.TRUE, null, -1);
                break;
            default:
                vtbVar.r();
                break;
        }
    }
}
