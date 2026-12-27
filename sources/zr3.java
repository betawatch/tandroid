// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zr3(ds3 ds3Var, int i, byte b) {
        this.a = b;
        this.b = ds3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ds3 ds3Var = this.b;
                ds3Var.postOnAnimation(new zr3(ds3Var, this.c, b));
                break;
            default:
                ds3 ds3Var2 = this.b;
                int i = this.c;
                if (ds3Var2.e && !ds3Var2.r && i == ds3Var2.I) {
                    ds3Var2.y = true;
                    ds3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
