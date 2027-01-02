// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xe6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ xe6(df6 df6Var, Integer num, byte b) {
        this.a = b;
        this.b = df6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                if (!df6Var.b.isEmpty()) {
                    pm.h3(new xe6(df6Var, num, b2));
                    break;
                }
                break;
            default:
                df6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
