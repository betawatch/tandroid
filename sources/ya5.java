// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ya5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ab5 c;
    public final /* synthetic */ gr7 d;

    public /* synthetic */ ya5(boolean[] zArr, ab5 ab5Var, gr7 gr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ab5Var;
        this.d = gr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gr7 gr7Var = this.d;
        ab5 ab5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!ab5Var.m) {
                        gr7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!ab5Var.m) {
                        gr7Var.dismiss();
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
