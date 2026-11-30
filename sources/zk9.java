// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;
    public final /* synthetic */ cb9 c;

    public /* synthetic */ zk9(em9 em9Var, cb9 cb9Var, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = cb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cb9 cb9Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                em9Var.setItemAnimator(cb9Var);
                break;
            case 1:
                em9Var.setItemAnimator(cb9Var);
                break;
            default:
                em9Var.setItemAnimator(cb9Var);
                break;
        }
    }
}
