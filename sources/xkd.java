// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xkd implements ye0 {
    public final /* synthetic */ t65 a;

    public xkd(t65 t65Var) {
        this.a = t65Var;
    }

    @Override // ye0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        yj9 yj9Var = this.a.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(1, valueOf));
    }
}
