// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x5c extends urc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ y5c c;

    /* JADX WARN: Multi-variable type inference failed */
    public x5c(y5c y5cVar, int i) {
        this.c = y5cVar;
        this.b = i;
    }

    @Override // urc, trc
    public final void a() {
        this.a = true;
    }

    @Override // urc, trc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // trc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
