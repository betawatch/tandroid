// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
