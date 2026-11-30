// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zad implements pd0 {
    public final /* synthetic */ e25 a;

    public zad(e25 e25Var) {
        this.a = e25Var;
    }

    @Override // pd0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        qc9 qc9Var = this.a.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(1, valueOf));
    }
}
