// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7f b;

    public /* synthetic */ y6f(e7f e7fVar, byte b) {
        this.a = b;
        this.b = e7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e7f e7fVar = this.b;
        switch (b) {
            case 0:
                e7fVar.S1.O(true);
                break;
            default:
                e7fVar.S1.O(false);
                break;
        }
    }
}
