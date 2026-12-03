// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
