// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ we1(xe1 xe1Var, boolean z, byte b) {
        this.a = b;
        this.b = xe1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xe1 xe1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    xe1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    xe1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
