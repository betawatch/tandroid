// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao7 b;

    public /* synthetic */ yn7(ao7 ao7Var, byte b) {
        this.a = b;
        this.b = ao7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ao7 ao7Var = this.b;
        switch (b) {
            case 0:
                ao7Var.A();
                break;
            case 1:
                ao7Var.a();
                break;
            default:
                ao7Var.p(true);
                break;
        }
    }
}
