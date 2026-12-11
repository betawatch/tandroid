// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ vg4(xg4 xg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = xg4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        xg4 xg4Var = this.b;
        switch (b) {
            case 0:
                xg4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                xg4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
