// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dgb b;

    public /* synthetic */ xfb(dgb dgbVar, byte b) {
        this.a = b;
        this.b = dgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dgb dgbVar = this.b;
        switch (b) {
            case 0:
                dgbVar.b();
                break;
            case 1:
                ul.e3(new xfb(dgbVar, (byte) 0));
                break;
            case 2:
                dgbVar.dismiss();
                break;
            default:
                ax9 ax9Var = dgbVar.I;
                if (ax9Var != null) {
                    ax9Var.a(null);
                    dgbVar.I = null;
                }
                dgbVar.dismiss();
                break;
        }
    }
}
