// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;

    public /* synthetic */ x78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.c = null;
                v87 v87Var = a88Var.a;
                if (v87Var != null) {
                    v87Var.b0();
                    break;
                }
                break;
            default:
                a88Var.b();
                break;
        }
    }
}
