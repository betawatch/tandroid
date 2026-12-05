// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w4c extends uqc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ x4c c;

    /* JADX WARN: Multi-variable type inference failed */
    public w4c(x4c x4cVar, int i) {
        this.c = x4cVar;
        this.b = i;
    }

    @Override // uqc, tqc
    public final void a() {
        this.a = true;
    }

    @Override // uqc, tqc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // tqc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
