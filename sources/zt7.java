// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu7 b;
    public final /* synthetic */ k3a c;
    public final /* synthetic */ String d;

    public /* synthetic */ zt7(cu7 cu7Var, k3a k3aVar, String str, byte b) {
        this.a = b;
        this.b = cu7Var;
        this.c = k3aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        k3a k3aVar = this.c;
        cu7 cu7Var = this.b;
        switch (b) {
            case 0:
                k3aVar.dismiss();
                bm.g(str);
                m41.b0(cu7Var.a).i(ii6.M0(2131742754, null)).j();
                break;
            case 1:
                cu7Var.getClass();
                k3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(cu7Var.a).i(ii6.M0(2131743223, null)).j();
                break;
            case 2:
                k3aVar.dismiss();
                bm.g(str);
                m41.b0(cu7Var.a).i(ii6.M0(2131752528, null)).j();
                break;
            default:
                k3aVar.dismiss();
                bm.g(str);
                m41.b0(cu7Var.a).i(ii6.M0(2131745977, null)).j();
                break;
        }
    }
}
