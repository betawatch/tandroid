// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zp9(jr9 jr9Var, int i, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.l4(i);
                break;
            case 1:
                jr9Var.k4(i);
                break;
            case 2:
                jr9Var.m4(i);
                break;
            default:
                jr9Var.scrollBy(0, i);
                break;
        }
    }
}
