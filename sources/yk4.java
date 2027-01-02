// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class yk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl4 b;
    public final /* synthetic */ tg9 c;

    public /* synthetic */ yk4(dl4 dl4Var, tg9 tg9Var, byte b) {
        this.a = b;
        this.b = dl4Var;
        this.c = tg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tg9 tg9Var = this.c;
        dl4 dl4Var = this.b;
        dl4Var.getClass();
        switch (b) {
            case 0:
                pm.i3(new yk4(dl4Var, tg9Var, (byte) 1), 320L);
                break;
            default:
                tg9Var.a(new ik3(dl4Var, (byte) 9));
                break;
        }
    }
}
