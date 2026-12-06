// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class zv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ zv9(sg9 sg9Var, Exception exc, byte b) {
        this.a = b;
        this.b = sg9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        sg9 sg9Var = this.b;
        switch (b) {
            case 0:
                ((jw9) sg9Var.b).h(exc);
                break;
            default:
                jw9 jw9Var = (jw9) sg9Var.b;
                jw9Var.m.a("recording segment interrupted in state=".concat(to9.A(jw9Var.b0)), exc);
                int i = jw9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        jw9Var.E = true;
                        break;
                    }
                } else {
                    jw9Var.q();
                    break;
                }
                break;
        }
    }
}
