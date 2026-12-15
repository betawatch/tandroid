// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s58 b;
    public final /* synthetic */ oy9 c;

    public /* synthetic */ x48(s58 s58Var, oy9 oy9Var, byte b) {
        this.a = b;
        this.b = s58Var;
        this.c = oy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy9 oy9Var = this.c;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.x0(oy9Var, true);
                break;
            default:
                s58Var.v0(oy9Var);
                break;
        }
    }
}
