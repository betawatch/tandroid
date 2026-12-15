// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x26 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ w26(x26 x26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = x26Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        x26 x26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new w26(x26Var, z2, z, (byte) 1));
                break;
            default:
                x26Var.setJoinRequest(z2);
                x26Var.setJoinToSend(z);
                break;
        }
    }
}
