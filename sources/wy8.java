// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wy8(lz8 lz8Var, int i, byte b) {
        this.a = b;
        this.b = lz8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lz8 lz8Var = this.b;
        switch (b) {
            case 0:
                lz8Var.f.scrollBy(0, i);
                break;
            default:
                wa waVar = lz8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
