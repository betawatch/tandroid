// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu7 b;

    public /* synthetic */ xu7(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                zu7Var.A();
                break;
            case 1:
                zu7Var.a();
                break;
            default:
                zu7Var.p(true);
                break;
        }
    }
}
