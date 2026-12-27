// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ yl4(am4 am4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = am4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        am4 am4Var = this.b;
        switch (b) {
            case 0:
                am4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                am4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
