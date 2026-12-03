// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vtb b;

    public /* synthetic */ yn4(vtb vtbVar, byte b) {
        this.a = b;
        this.b = vtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vtb vtbVar = this.b;
        switch (b) {
            case 0:
                es7.e().k(es7.w4, vtbVar, Boolean.TRUE, null, -1);
                break;
            default:
                vtbVar.r();
                break;
        }
    }
}
