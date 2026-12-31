// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ ny9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ wn1(wu1 wu1Var, ny9 ny9Var, String str, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = ny9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ny9 ny9Var = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                ny9Var.dismiss();
                pm.g(str);
                j41.b0(wu1Var).i(rf6.M0(2131745866, null)).j();
                break;
            case 1:
                wu1Var.getClass();
                ny9Var.dismiss();
                pm.g(str);
                j41.b0(wu1Var).i(rf6.M0(2131742608, null)).j();
                break;
            case 2:
                ny9Var.dismiss();
                pm.g(str);
                j41.b0(wu1Var).i(rf6.M0(2131752496, null)).j();
                break;
            default:
                ny9Var.dismiss();
                pm.g("@".concat(str));
                j41.b0(wu1Var).i(rf6.M0(2131743078, null)).j();
                break;
        }
    }
}
