// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x8c implements a36, z26 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ iic c;

    public /* synthetic */ x8c(iic iicVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = iicVar;
    }

    @Override // a36
    public final void a(String str) {
        o9c.y0(this.a, str, this.b, this.c);
    }

    @Override // z26
    public final void l(Exception exc) {
        o9c.y0(this.a, "en", this.b, this.c);
    }
}
