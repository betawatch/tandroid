// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch9 b;

    public /* synthetic */ zg9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                vg9 vg9Var = ch9Var.c;
                if (!vg9Var.k.isEmpty()) {
                    vg9Var.k.clear();
                    vg9Var.p();
                    break;
                }
                break;
            case 1:
                vg9 vg9Var2 = ch9Var.c;
                if (!vg9Var2.l.isEmpty()) {
                    vg9Var2.l.clear();
                    vg9Var2.p();
                    break;
                }
                break;
            case 2:
                vg9 vg9Var3 = ch9Var.c;
                if (!vg9Var3.m.isEmpty()) {
                    vg9Var3.m.clear();
                    vg9Var3.p();
                    break;
                }
                break;
            case 3:
                ch9Var.c.t(ug9.a);
                break;
            case 4:
                ch9Var.c.t(ug9.b);
                break;
            default:
                ch9Var.c.t(ug9.c);
                break;
        }
    }
}
