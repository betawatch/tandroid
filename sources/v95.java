// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class v95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ x95 c;
    public final /* synthetic */ no7 d;

    public /* synthetic */ v95(boolean[] zArr, x95 x95Var, no7 no7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = x95Var;
        this.d = no7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        no7 no7Var = this.d;
        x95 x95Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!x95Var.m) {
                        no7Var.dismiss();
                        break;
                    } else {
                        pm.i3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!x95Var.m) {
                        no7Var.dismiss();
                        break;
                    } else {
                        pm.i3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
