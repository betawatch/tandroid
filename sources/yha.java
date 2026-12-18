// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zha b;

    public /* synthetic */ yha(zha zhaVar, byte b) {
        this.a = b;
        this.b = zhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zha zhaVar = this.b;
        switch (b) {
            case 0:
                zhaVar.dismiss();
                break;
            default:
                zhaVar.b();
                break;
        }
    }
}
