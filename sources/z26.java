// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a36 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ z26(a36 a36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = a36Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        a36 a36Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new z26(a36Var, z2, z, (byte) 1));
                break;
            default:
                a36Var.setJoinRequest(z2);
                a36Var.setJoinToSend(z);
                break;
        }
    }
}
