// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x6f {
    public fyb a;
    public ox9 b;
    public final /* synthetic */ b7f c;

    public x6f(b7f b7fVar) {
        this.c = b7fVar;
    }

    public final long a() {
        ox9 ox9Var = this.b;
        if (ox9Var != null) {
            return ox9Var.a;
        }
        fyb fybVar = this.a;
        if (fybVar == null) {
            return 0L;
        }
        int i = b7f.u0;
        return this.c.c ? nth.n(fybVar.from_id) : fybVar.id;
    }
}
