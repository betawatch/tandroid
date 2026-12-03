// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb2 b;

    public /* synthetic */ xa2(kb2 kb2Var, byte b) {
        this.a = b;
        this.b = kb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kb2 kb2Var = this.b;
        switch (b) {
            case 0:
                kb2Var.d0 = true;
                kb2Var.h0();
                break;
            case 1:
                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(kb2Var.a0));
                kb2Var.e0();
                break;
            case 2:
                kb2Var.g0(false);
                break;
            case 3:
                kb2Var.d0 = true;
                if (kb2Var.b.length() > 0) {
                    kb2Var.c0(kb2Var.b.getText().toString());
                }
                kb2Var.h0();
                break;
            case 4:
                kb2Var.e0();
                break;
            default:
                kb2Var.g0(true);
                break;
        }
    }
}
