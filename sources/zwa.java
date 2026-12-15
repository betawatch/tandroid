// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxa b;

    public /* synthetic */ zwa(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                bxaVar.W0 = false;
                if (!bxaVar.Z0 && bxaVar.X0) {
                    bxaVar.y(true);
                    break;
                }
                break;
            case 1:
                bxaVar.W0 = false;
                break;
            case 2:
                bxaVar.Z0 = false;
                if (!bxaVar.W0 && bxaVar.X0) {
                    bxaVar.y(true);
                    break;
                }
                break;
            default:
                bxaVar.Z0 = false;
                break;
        }
    }
}
