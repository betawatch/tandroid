// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xz7 extends u8a {
    public final /* synthetic */ c08 d;

    public xz7(c08 c08Var) {
        this.d = c08Var;
    }

    @Override // u8a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // u8a
    public final CharSequence d() {
        c08 c08Var = this.d;
        vbf vbfVar = c08Var.y0;
        int i = c08Var.L;
        return vbfVar != null ? (CharSequence) vbfVar.a(Integer.valueOf(i)) : c08Var.d(i);
    }
}
