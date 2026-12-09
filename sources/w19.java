// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k29 b;
    public final /* synthetic */ int c;

    public /* synthetic */ w19(k29 k29Var, int i, byte b) {
        this.a = b;
        this.b = k29Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                k29Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = k29Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
