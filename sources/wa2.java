// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p04 b;

    public /* synthetic */ wa2(p04 p04Var, byte b) {
        this.a = b;
        this.b = p04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p04 p04Var = this.b;
        switch (b) {
            case 0:
                o04 o04Var = p04Var.d;
                o04Var.requestFocus();
                an.J3(o04Var);
                break;
            default:
                an.x1(p04Var.d);
                break;
        }
    }
}
