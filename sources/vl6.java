// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vl6 implements b57 {
    public b57[] a;

    @Override // b57
    public final h49 a(Class cls) {
        for (b57 b57Var : this.a) {
            if (b57Var.b(cls)) {
                return b57Var.a(cls);
            }
        }
        o4g.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // b57
    public final boolean b(Class cls) {
        for (b57 b57Var : this.a) {
            if (b57Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
