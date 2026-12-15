// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z26 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ x26(z26 z26Var, boolean z, byte b) {
        this.a = b;
        this.b = z26Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        z26 z26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new x26(z26Var, z, (byte) 1));
                break;
            default:
                z26Var.setJoinRequest(z);
                break;
        }
    }
}
