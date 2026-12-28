// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zo3(dp3 dp3Var, int i, byte b) {
        this.a = b;
        this.b = dp3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                dp3 dp3Var = this.b;
                dp3Var.postOnAnimation(new zo3(dp3Var, this.c, b));
                break;
            default:
                dp3 dp3Var2 = this.b;
                int i = this.c;
                if (dp3Var2.e && !dp3Var2.r && i == dp3Var2.I) {
                    dp3Var2.y = true;
                    dp3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
