// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ygc extends w4d {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ zgc c;

    /* JADX WARN: Multi-variable type inference failed */
    public ygc(zgc zgcVar, int i) {
        this.c = zgcVar;
        this.b = i;
    }

    @Override // w4d, v4d
    public final void a() {
        this.a = true;
    }

    @Override // w4d, v4d
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // v4d
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
