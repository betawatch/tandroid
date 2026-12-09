// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ wg4(yg4 yg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = yg4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                yg4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                yg4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
