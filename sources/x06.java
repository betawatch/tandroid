// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ x06(z06 z06Var, boolean z, byte b) {
        this.a = b;
        this.b = z06Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        z06 z06Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new x06(z06Var, z, (byte) 1));
                break;
            default:
                z06Var.setJoinRequest(z);
                break;
        }
    }
}
