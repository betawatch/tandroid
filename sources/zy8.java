// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz8 b;

    public /* synthetic */ zy8(jz8 jz8Var, byte b) {
        this.a = b;
        this.b = jz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz8 jz8Var = this.b;
        switch (b) {
            case 0:
                jz8Var.b();
                break;
            case 1:
                jz8Var.c();
                break;
            case 2:
                jz8Var.f(false);
                break;
            default:
                jz8Var.d();
                break;
        }
    }
}
