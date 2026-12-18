// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e63 b;
    public final /* synthetic */ s35 c;

    public /* synthetic */ x63(e63 e63Var, s35 s35Var, byte b) {
        this.a = b;
        this.b = e63Var;
        this.c = s35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                e63Var.b(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new r35("No provider data returned", (byte) 2);
                }
                e63Var.b(obj);
                break;
            default:
                e63Var.b(obj);
                break;
        }
    }
}
