// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zu7 extends c4a {
    public final /* synthetic */ ev7 d;

    public zu7(ev7 ev7Var) {
        this.d = ev7Var;
    }

    @Override // c4a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // c4a
    public final CharSequence d() {
        ev7 ev7Var = this.d;
        qic qicVar = ev7Var.v0;
        int i = ev7Var.I;
        return qicVar != null ? (CharSequence) qicVar.a(Integer.valueOf(i)) : ev7Var.d(i);
    }
}
