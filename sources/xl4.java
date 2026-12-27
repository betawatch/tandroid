// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class xl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ xl4(zl4 zl4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = zl4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        zl4 zl4Var = this.b;
        switch (b) {
            case 0:
                zl4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                zl4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
