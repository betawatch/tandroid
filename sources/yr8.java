// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds8 b;

    public /* synthetic */ yr8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                ul2 ul2Var = ds8Var.h;
                if (ul2Var != null) {
                    ul2Var.close();
                    break;
                }
                break;
            default:
                ds8Var.a();
                break;
        }
    }
}
