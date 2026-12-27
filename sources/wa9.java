// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wa9(kb9 kb9Var, int i, byte b) {
        this.a = b;
        this.b = kb9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kb9 kb9Var = this.b;
        switch (b) {
            case 0:
                kb9Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = kb9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
