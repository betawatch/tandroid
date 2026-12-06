// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class va7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb7 b;

    public /* synthetic */ va7(kb7 kb7Var, byte b) {
        this.a = b;
        this.b = kb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        kb7 kb7Var = this.b;
        switch (b) {
            case 0:
                kb7Var.l();
                break;
            case 1:
                kb7Var.getClass();
                zwa.f(false);
                zwa zwaVar = kb7Var.i0;
                if (zwaVar != null) {
                    zwaVar.b(kb7Var.F);
                }
                ul.e3(new va7(kb7Var, b2));
                break;
            case 2:
                zwa.f(false);
                zwa zwaVar2 = kb7Var.i0;
                if (zwaVar2 != null) {
                    zwaVar2.b(kb7Var.F);
                }
                ul.e3(new va7(kb7Var, (byte) 3));
                break;
            default:
                kb7Var.k();
                break;
        }
    }
}
