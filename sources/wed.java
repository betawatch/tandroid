// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wed implements se0 {
    public final /* synthetic */ m45 a;

    public wed(m45 m45Var) {
        this.a = m45Var;
    }

    @Override // se0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ag9 ag9Var = this.a.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(1, valueOf));
    }
}
