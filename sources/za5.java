// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class za5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ bb5 c;
    public final /* synthetic */ hr7 d;

    public /* synthetic */ za5(boolean[] zArr, bb5 bb5Var, hr7 hr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = bb5Var;
        this.d = hr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hr7 hr7Var = this.d;
        bb5 bb5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!bb5Var.m) {
                        hr7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!bb5Var.m) {
                        hr7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
