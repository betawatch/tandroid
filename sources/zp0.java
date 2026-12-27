// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq0 b;

    public /* synthetic */ zp0(oq0 oq0Var, byte b) {
        this.a = b;
        this.b = oq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oq0 oq0Var = this.b;
        switch (b) {
            case 0:
                oq0Var.a(null);
                break;
            default:
                an.h3(new zp0(oq0Var, (byte) 0));
                break;
        }
    }
}
