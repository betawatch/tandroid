// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yk6(gl6 gl6Var, int i, byte b) {
        this.a = b;
        this.b = gl6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new yk6(gl6Var, i, (byte) 1));
                break;
            case 1:
                gl6Var.z(i);
                break;
            default:
                gl6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
