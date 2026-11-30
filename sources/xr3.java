// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr3 b;
    public final /* synthetic */ as3 c;

    public /* synthetic */ xr3(zr3 zr3Var, as3 as3Var, byte b) {
        this.a = b;
        this.b = zr3Var;
        this.c = as3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        as3 as3Var = this.c;
        zr3 zr3Var = this.b;
        switch (b) {
            case 0:
                as3Var.I(zr3Var.a, zr3Var.b);
                break;
            default:
                as3Var.y(zr3Var.a, zr3Var.b);
                break;
        }
    }
}
