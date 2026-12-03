// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vl8 extends pr4 {
    public final vxb f;

    public vl8(wxb wxbVar) {
        super(wxbVar);
        this.f = new vxb();
    }

    @Override // pr4, wxb
    public final txb f(int i, txb txbVar, boolean z) {
        wxb wxbVar = this.e;
        txb f = wxbVar.f(i, txbVar, z);
        if (!wxbVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = txbVar.a;
        Object obj2 = txbVar.b;
        int i2 = txbVar.c;
        long j = txbVar.d;
        long j2 = txbVar.e;
        ea eaVar = ea.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
