// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb2 b;

    public /* synthetic */ wa2(jb2 jb2Var, byte b) {
        this.a = b;
        this.b = jb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jb2 jb2Var = this.b;
        switch (b) {
            case 0:
                jb2Var.d0 = true;
                jb2Var.h0();
                break;
            case 1:
                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(jb2Var.a0));
                jb2Var.e0();
                break;
            case 2:
                jb2Var.g0(false);
                break;
            case 3:
                jb2Var.d0 = true;
                if (jb2Var.b.length() > 0) {
                    jb2Var.c0(jb2Var.b.getText().toString());
                }
                jb2Var.h0();
                break;
            case 4:
                jb2Var.e0();
                break;
            default:
                jb2Var.g0(true);
                break;
        }
    }
}
