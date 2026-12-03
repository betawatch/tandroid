// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
