// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z6f {
    public xvb a;
    public gt9 b;
    public final /* synthetic */ d7f c;

    public z6f(d7f d7fVar) {
        this.c = d7fVar;
    }

    public final long a() {
        gt9 gt9Var = this.b;
        if (gt9Var != null) {
            return gt9Var.a;
        }
        xvb xvbVar = this.a;
        if (xvbVar == null) {
            return 0L;
        }
        int i = d7f.u0;
        return this.c.c ? pth.n(xvbVar.from_id) : xvbVar.id;
    }
}
