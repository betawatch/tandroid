// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu7 b;
    public final /* synthetic */ j3a c;
    public final /* synthetic */ String d;

    public /* synthetic */ yt7(bu7 bu7Var, j3a j3aVar, String str, byte b) {
        this.a = b;
        this.b = bu7Var;
        this.c = j3aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        j3a j3aVar = this.c;
        bu7 bu7Var = this.b;
        switch (b) {
            case 0:
                j3aVar.dismiss();
                bm.g(str);
                m41.b0(bu7Var.a).i(hi6.M0(2131742754, null)).j();
                break;
            case 1:
                bu7Var.getClass();
                j3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(bu7Var.a).i(hi6.M0(2131743223, null)).j();
                break;
            case 2:
                j3aVar.dismiss();
                bm.g(str);
                m41.b0(bu7Var.a).i(hi6.M0(2131752528, null)).j();
                break;
            default:
                j3aVar.dismiss();
                bm.g(str);
                m41.b0(bu7Var.a).i(hi6.M0(2131745977, null)).j();
                break;
        }
    }
}
