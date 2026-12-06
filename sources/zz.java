// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j00 b;

    public /* synthetic */ zz(j00 j00Var, byte b) {
        this.a = b;
        this.b = j00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j00 j00Var = this.b;
        switch (b) {
            case 0:
                j00Var.onBackPressed();
                break;
            default:
                j00Var.V0();
                break;
        }
    }
}
