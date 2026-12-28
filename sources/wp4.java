// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zie b;

    public /* synthetic */ wp4(zie zieVar, byte b) {
        this.a = b;
        this.b = zieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zie zieVar = this.b;
        switch (b) {
            case 0:
                yv7.e().k(yv7.C4, zieVar, Boolean.TRUE, null, -1);
                break;
            default:
                zieVar.r();
                break;
        }
    }
}
