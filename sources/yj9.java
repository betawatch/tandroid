// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yj9(mi9 mi9Var, int i, byte b) {
        this.a = b;
        this.b = mi9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mi9 mi9Var = this.b;
        switch (b) {
            case 0:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                break;
            case 1:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                break;
            case 2:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                break;
            case 3:
                mi9Var.O();
                mi9Var.setSelection(Math.min(i, mi9Var.length()));
                break;
            default:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                break;
        }
    }
}
