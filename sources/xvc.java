// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;

    public /* synthetic */ xvc(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new xvc(yvcVar, (byte) 1));
                break;
            default:
                yvcVar.a();
                break;
        }
    }
}
