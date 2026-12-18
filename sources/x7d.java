// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c8d b;
    public final /* synthetic */ int c;

    public /* synthetic */ x7d(c8d c8dVar, int i, byte b) {
        this.a = b;
        this.b = c8dVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        c8d c8dVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new x7d(c8dVar, i, (byte) 2));
                break;
            case 1:
                cm.f3(new x7d(c8dVar, i, (byte) 3));
                break;
            case 2:
                c8dVar.c(i);
                break;
            default:
                c8dVar.a(i);
                break;
        }
    }
}
