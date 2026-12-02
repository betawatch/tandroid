// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
