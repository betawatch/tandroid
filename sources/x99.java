// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x99(la9 la9Var, int i, byte b) {
        this.a = b;
        this.b = la9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        la9 la9Var = this.b;
        switch (b) {
            case 0:
                la9Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = la9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
