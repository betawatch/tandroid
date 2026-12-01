// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xvc b;

    public /* synthetic */ wvc(xvc xvcVar, byte b) {
        this.a = b;
        this.b = xvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xvc xvcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new wvc(xvcVar, (byte) 1));
                break;
            default:
                xvcVar.a();
                break;
        }
    }
}
