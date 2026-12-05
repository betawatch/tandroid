// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wt9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc9 b;

    public /* synthetic */ wt9(mc9 mc9Var, byte b) {
        this.a = b;
        this.b = mc9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        mc9 mc9Var = this.b;
        switch (b) {
            case 0:
                ((yv9) mc9Var.b).i.post(new ov9(mc9Var, exc, (byte) 0));
                break;
            default:
                ((yv9) mc9Var.b).i.post(new ov9(mc9Var, exc, (byte) 1));
                break;
        }
    }
}
