// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aia b;

    public /* synthetic */ zha(aia aiaVar, byte b) {
        this.a = b;
        this.b = aiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aia aiaVar = this.b;
        switch (b) {
            case 0:
                if (aiaVar.x) {
                    aiaVar.d();
                    break;
                }
                break;
            default:
                aiaVar.invalidateSelf();
                break;
        }
    }
}
