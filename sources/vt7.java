// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt7 b;
    public final /* synthetic */ g3a c;
    public final /* synthetic */ String d;

    public /* synthetic */ vt7(yt7 yt7Var, g3a g3aVar, String str, byte b) {
        this.a = b;
        this.b = yt7Var;
        this.c = g3aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        g3a g3aVar = this.c;
        yt7 yt7Var = this.b;
        switch (b) {
            case 0:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(yt7Var.a).i(fi6.M0(2131742754, null)).j();
                break;
            case 1:
                yt7Var.getClass();
                g3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(yt7Var.a).i(fi6.M0(2131743223, null)).j();
                break;
            case 2:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(yt7Var.a).i(fi6.M0(2131752528, null)).j();
                break;
            default:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(yt7Var.a).i(fi6.M0(2131745977, null)).j();
                break;
        }
    }
}
