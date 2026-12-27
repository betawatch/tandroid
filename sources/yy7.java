// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz7 b;

    public /* synthetic */ yy7(dz7 dz7Var, byte b) {
        this.a = b;
        this.b = dz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dz7 dz7Var = this.b;
        switch (b) {
            case 0:
                an.x1(dz7Var.k1);
                break;
            default:
                an.J3(dz7Var.l1.getEditText());
                break;
        }
    }
}
