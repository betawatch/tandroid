// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x7g implements nf0 {
    public final /* synthetic */ a85 a;

    public x7g(a85 a85Var) {
        this.a = a85Var;
    }

    @Override // nf0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        yi9 yi9Var = this.a.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(1, valueOf));
    }
}
