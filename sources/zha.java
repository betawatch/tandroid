// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
