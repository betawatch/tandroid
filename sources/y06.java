// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z06 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ y06(z06 z06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = z06Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        z06 z06Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new y06(z06Var, z2, z, (byte) 1));
                break;
            default:
                z06Var.setJoinRequest(z2);
                z06Var.setJoinToSend(z);
                break;
        }
    }
}
