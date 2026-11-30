// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zzb extends ulc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ a0c c;

    /* JADX WARN: Multi-variable type inference failed */
    public zzb(a0c a0cVar, int i) {
        this.c = a0cVar;
        this.b = i;
    }

    @Override // ulc, tlc
    public final void a() {
        this.a = true;
    }

    @Override // ulc, tlc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // tlc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
