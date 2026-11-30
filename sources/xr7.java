// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xr7 extends d1a {
    public final /* synthetic */ cs7 d;

    public xr7(cs7 cs7Var) {
        this.d = cs7Var;
    }

    @Override // d1a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // d1a
    public final CharSequence d() {
        cs7 cs7Var = this.d;
        hfc hfcVar = cs7Var.v0;
        int i = cs7Var.I;
        return hfcVar != null ? (CharSequence) hfcVar.a(Integer.valueOf(i)) : cs7Var.d(i);
    }
}
