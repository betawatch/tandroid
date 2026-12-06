// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class wv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ wv9(jw9 jw9Var, Exception exc, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                jw9Var.h(exc);
                break;
            case 1:
                jw9Var.h(exc);
                break;
            case 2:
                jw9Var.h(exc);
                break;
            default:
                jw9Var.h(exc);
                break;
        }
    }
}
