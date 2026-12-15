// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z26 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ y26(z26 z26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = z26Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        z26 z26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new y26(z26Var, z2, z, (byte) 1));
                break;
            default:
                z26Var.setJoinRequest(z2);
                z26Var.setJoinToSend(z);
                break;
        }
    }
}
