// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a06 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ zz5(a06 a06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = a06Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        a06 a06Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new zz5(a06Var, z2, z, (byte) 1));
                break;
            default:
                a06Var.setJoinRequest(z2);
                a06Var.setJoinToSend(z);
                break;
        }
    }
}
