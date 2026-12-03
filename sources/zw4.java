// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx4 b;

    public /* synthetic */ zw4(cx4 cx4Var, byte b) {
        this.a = b;
        this.b = cx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cx4 cx4Var = this.b;
        switch (b) {
            case 0:
                cx4Var.dismiss();
                break;
            default:
                cx4Var.z0();
                break;
        }
    }
}
