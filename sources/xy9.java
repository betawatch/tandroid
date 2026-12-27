// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xy9(ix9 ix9Var, int i, byte b) {
        this.a = b;
        this.b = ix9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                break;
            case 1:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                break;
            case 2:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                break;
            case 3:
                ix9Var.P();
                ix9Var.setSelection(Math.min(i, ix9Var.length()));
                break;
            default:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                break;
        }
    }
}
