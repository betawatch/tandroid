// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6c implements j16, i16 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ggc c;

    public /* synthetic */ y6c(ggc ggcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = ggcVar;
    }

    @Override // j16
    public final void a(String str) {
        p7c.E0(this.a, str, this.b, this.c);
    }

    @Override // i16
    public final void n(Exception exc) {
        p7c.E0(this.a, "en", this.b, this.c);
    }
}
