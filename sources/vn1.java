// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ a2a c;
    public final /* synthetic */ String d;

    public /* synthetic */ vn1(hw1 hw1Var, a2a a2aVar, String str, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = a2aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        a2a a2aVar = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                a2aVar.dismiss();
                am.g(str);
                m41.b0(hw1Var).i(jh6.M0(2131745993, null)).j();
                break;
            case 1:
                hw1Var.getClass();
                a2aVar.dismiss();
                am.g(str);
                m41.b0(hw1Var).i(jh6.M0(2131742771, null)).j();
                break;
            case 2:
                a2aVar.dismiss();
                am.g("@".concat(str));
                m41.b0(hw1Var).i(jh6.M0(2131743239, null)).j();
                break;
            default:
                a2aVar.dismiss();
                am.g(str);
                m41.b0(hw1Var).i(jh6.M0(2131752528, null)).j();
                break;
        }
    }
}
