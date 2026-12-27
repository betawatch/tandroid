// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzd extends yne {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ a0e c;

    /* JADX WARN: Multi-variable type inference failed */
    public zzd(a0e a0eVar, int i) {
        this.c = a0eVar;
        this.b = i;
    }

    @Override // yne, xne
    public final void a() {
        this.a = true;
    }

    @Override // yne, xne
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // xne
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
