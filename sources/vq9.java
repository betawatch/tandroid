// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq9 b;

    public /* synthetic */ vq9(wq9 wq9Var, byte b) {
        this.a = b;
        this.b = wq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wq9 wq9Var = this.b;
        switch (b) {
            case 0:
                yq9 yq9Var = wq9Var.b.d;
                if (yq9Var != null) {
                    yq9Var.postRunnable(yq9Var.x);
                    break;
                }
                break;
            case 1:
                yq9 yq9Var2 = wq9Var.b.d;
                if (yq9Var2 != null) {
                    yq9Var2.postRunnable(yq9Var2.x);
                    break;
                }
                break;
            default:
                ar9 ar9Var = wq9Var.b;
                yq9 yq9Var3 = ar9Var.d;
                yq9Var3.getClass();
                yq9Var3.postRunnable(new xq9(yq9Var3, (byte) 1));
                ar9Var.d = null;
                break;
        }
    }
}
