// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq3 b;

    public /* synthetic */ vp3(dq3 dq3Var, byte b) {
        this.a = b;
        this.b = dq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dq3 dq3Var = this.b;
        switch (b) {
            case 0:
                dq3Var.h = true;
                dq3Var.d(null);
                break;
            case 1:
                dq3Var.d(null);
                break;
            case 2:
                dq3Var.d(null);
                break;
            default:
                dq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
