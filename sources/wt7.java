// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wt7(xu7 xu7Var, int i, byte b) {
        this.a = b;
        this.b = xu7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        su7 su7Var;
        byte b = this.a;
        int i = this.c;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.e2(i);
                break;
            case 1:
                if (!xu7Var.h && (su7Var = xu7Var.b[i].h) != null) {
                    su7Var.post(new wt7(xu7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                xu7Var.H1(i);
                break;
            case 3:
                xu7Var.J1(i);
                xu7Var.H1(i);
                xu7Var.e2(i);
                break;
            default:
                xu7Var.J1(i);
                xu7Var.H1(i);
                xu7Var.m2();
                xu7Var.j2(i, false);
                break;
        }
    }
}
