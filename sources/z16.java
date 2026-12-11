// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b26 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ z16(b26 b26Var, boolean z, byte b) {
        this.a = b;
        this.b = b26Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b26 b26Var = this.b;
        switch (b) {
            case 0:
                am.f3(new z16(b26Var, z, (byte) 1));
                break;
            default:
                b26Var.setJoinRequest(z);
                break;
        }
    }
}
