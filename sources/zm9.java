// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zm9(nl9 nl9Var, int i, byte b) {
        this.a = b;
        this.b = nl9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                break;
            case 1:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                break;
            case 2:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                break;
            case 3:
                nl9Var.P();
                nl9Var.setSelection(Math.min(i, nl9Var.length()));
                break;
            default:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                break;
        }
    }
}
