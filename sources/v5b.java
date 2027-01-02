// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b6b b;

    public /* synthetic */ v5b(b6b b6bVar, byte b) {
        this.a = b;
        this.b = b6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b6b b6bVar = this.b;
        switch (b) {
            case 0:
                b6bVar.b();
                break;
            case 1:
                pm.h3(new v5b(b6bVar, (byte) 0));
                break;
            case 2:
                b6bVar.dismiss();
                break;
            default:
                tg9 tg9Var = b6bVar.L;
                if (tg9Var != null) {
                    tg9Var.a(null);
                    b6bVar.L = null;
                }
                b6bVar.dismiss();
                break;
        }
    }
}
