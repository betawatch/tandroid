// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class vg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ xg5 c;
    public final /* synthetic */ jy7 d;

    public /* synthetic */ vg5(boolean[] zArr, xg5 xg5Var, jy7 jy7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = xg5Var;
        this.d = jy7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy7 jy7Var = this.d;
        xg5 xg5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!xg5Var.m) {
                        jy7Var.dismiss();
                        break;
                    } else {
                        cn.h3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!xg5Var.m) {
                        jy7Var.dismiss();
                        break;
                    } else {
                        cn.h3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
