// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wd3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ wd3(ce3 ce3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = ce3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        ce3 ce3Var = this.b;
        switch (b) {
            case 0:
                ce3Var.h.d(kmf.a(interruptedException, -9223372036854775807L));
                break;
            default:
                ce3Var.h.d(new kmf(interruptedException));
                break;
        }
    }
}
