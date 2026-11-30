// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zd0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zd0(sv4 sv4Var, Object obj, byte b) {
        this.a = b;
        this.b = sv4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        sv4 sv4Var = this.b;
        switch (b) {
            case 0:
                if (sv4Var.a == 0) {
                    sv4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = sv4Var.a - 1;
                sv4Var.a = i;
                if (i == 0) {
                    sv4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
