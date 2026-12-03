// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y8c implements b36, a36 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ jic c;

    public /* synthetic */ y8c(jic jicVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = jicVar;
    }

    @Override // b36
    public final void a(String str) {
        p9c.y0(this.a, str, this.b, this.c);
    }

    @Override // a36
    public final void l(Exception exc) {
        p9c.y0(this.a, "en", this.b, this.c);
    }
}
