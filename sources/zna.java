// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ zna(uqa uqaVar, boolean z, byte b) {
        this.a = b;
        this.b = uqaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uqaVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    uqaVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
