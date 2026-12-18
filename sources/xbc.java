// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ecc b;

    public /* synthetic */ xbc(ecc eccVar, byte b) {
        this.a = b;
        this.b = eccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ecc eccVar = this.b;
        switch (b) {
            case 0:
                eccVar.b(false);
                break;
            case 1:
                eccVar.c();
                break;
            default:
                eccVar.b(false);
                break;
        }
    }
}
