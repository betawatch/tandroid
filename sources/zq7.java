// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr7 b;

    public /* synthetic */ zq7(fr7 fr7Var, byte b) {
        this.a = b;
        this.b = fr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fr7 fr7Var = this.b;
        switch (b) {
            case 0:
                am.w1(fr7Var.h1);
                break;
            default:
                am.H3(fr7Var.i1.getEditText());
                break;
        }
    }
}
