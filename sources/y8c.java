// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
