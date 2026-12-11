// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zf7(tv2 tv2Var, int i, byte b) {
        this.a = b;
        this.b = tv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tv2 tv2Var = this.b;
        switch (b) {
            case 0:
                tv2Var.accept(Integer.valueOf(i));
                break;
            default:
                tv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
