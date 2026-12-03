// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx4 b;

    public /* synthetic */ zw4(cx4 cx4Var, byte b) {
        this.a = b;
        this.b = cx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cx4 cx4Var = this.b;
        switch (b) {
            case 0:
                cx4Var.dismiss();
                break;
            default:
                cx4Var.z0();
                break;
        }
    }
}
