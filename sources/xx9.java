// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xx9(jw9 jw9Var, int i, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                jw9Var.P();
                jw9Var.setSelection(Math.max(0, Math.min(i, jw9Var.length())));
                break;
            case 1:
                jw9Var.P();
                jw9Var.setSelection(Math.max(0, Math.min(i, jw9Var.length())));
                break;
            case 2:
                jw9Var.P();
                jw9Var.setSelection(Math.max(0, Math.min(i, jw9Var.length())));
                break;
            case 3:
                jw9Var.P();
                jw9Var.setSelection(Math.min(i, jw9Var.length()));
                break;
            default:
                jw9Var.P();
                jw9Var.setSelection(Math.max(0, Math.min(i, jw9Var.length())));
                break;
        }
    }
}
