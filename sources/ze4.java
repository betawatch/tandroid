// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ze4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ze4(hf4 hf4Var, int i, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                vf4 vf4Var = hf4Var.g0;
                if (vf4Var != null) {
                    vf4Var.b(hf4Var, i);
                }
                hf4Var.g();
                break;
            case 1:
                hf4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                hf4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                hf4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
