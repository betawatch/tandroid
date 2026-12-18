// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xcd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ add b;

    public /* synthetic */ xcd(add addVar, byte b) {
        this.a = b;
        this.b = addVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        add addVar = this.b;
        switch (b) {
            case 0:
                addVar.i();
                break;
            default:
                Runnable runnable = addVar.g0;
                addVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
