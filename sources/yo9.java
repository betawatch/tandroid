// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yo9(jq9 jq9Var, int i, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.l4(i);
                break;
            case 1:
                jq9Var.k4(i);
                break;
            case 2:
                jq9Var.m4(i);
                break;
            default:
                jq9Var.scrollBy(0, i);
                break;
        }
    }
}
