// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vnf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wnf b;

    public /* synthetic */ vnf(wnf wnfVar, byte b) {
        this.a = b;
        this.b = wnfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wnf wnfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new vnf(wnfVar, (byte) 1));
                break;
            default:
                wnfVar.a();
                break;
        }
    }
}
