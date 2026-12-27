// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xz7(y08 y08Var, int i, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t08 t08Var;
        byte b = this.a;
        int i = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.e2(i);
                break;
            case 1:
                if (!y08Var.h && (t08Var = y08Var.b[i].h) != null) {
                    t08Var.post(new xz7(y08Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                y08Var.H1(i);
                break;
            case 3:
                y08Var.J1(i);
                y08Var.H1(i);
                y08Var.e2(i);
                break;
            default:
                y08Var.J1(i);
                y08Var.H1(i);
                y08Var.m2();
                y08Var.j2(i, false);
                break;
        }
    }
}
