// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex7 b;

    public /* synthetic */ vw7(ex7 ex7Var, byte b) {
        this.a = b;
        this.b = ex7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex7 ex7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ex7Var.c();
                break;
            case 1:
                ex7Var.getClass();
                ex7Var.i = new vw7(ex7Var, (byte) 2);
                break;
            default:
                ex7Var.o();
                break;
        }
    }
}
