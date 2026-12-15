// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v7c extends ptc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ w7c c;

    /* JADX WARN: Multi-variable type inference failed */
    public v7c(w7c w7cVar, int i) {
        this.c = w7cVar;
        this.b = i;
    }

    @Override // ptc, otc
    public final void a() {
        this.a = true;
    }

    @Override // ptc, otc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // otc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
