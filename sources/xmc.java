// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xmc implements ec6, dc6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ vwc c;

    public /* synthetic */ xmc(vwc vwcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = vwcVar;
    }

    @Override // ec6
    public final void a(String str) {
        onc.z0(this.a, str, this.b, this.c);
    }

    @Override // dc6
    public final void j(Exception exc) {
        onc.z0(this.a, "en", this.b, this.c);
    }
}
