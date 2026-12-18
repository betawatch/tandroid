// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vnb b;

    public /* synthetic */ zmb(vnb vnbVar, byte b) {
        this.a = b;
        this.b = vnbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vnb vnbVar = this.b;
        switch (b) {
            case 0:
                vnbVar.s = true;
                vnbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                vnbVar.R = false;
                vnbVar.S = null;
                break;
        }
    }
}
