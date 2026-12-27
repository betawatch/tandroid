// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q04 b;

    public /* synthetic */ xa2(q04 q04Var, byte b) {
        this.a = b;
        this.b = q04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q04 q04Var = this.b;
        switch (b) {
            case 0:
                p04 p04Var = q04Var.d;
                p04Var.requestFocus();
                an.J3(p04Var);
                break;
            default:
                an.x1(q04Var.d);
                break;
        }
    }
}
