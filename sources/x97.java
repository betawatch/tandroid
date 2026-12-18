// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na7 b;

    public /* synthetic */ x97(na7 na7Var, byte b) {
        this.a = b;
        this.b = na7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                na7Var.m0(new x97(na7Var, (byte) 1));
                break;
            default:
                na7Var.p0();
                break;
        }
    }
}
