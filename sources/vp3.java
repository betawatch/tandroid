// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                dq3Var.g = true;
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
