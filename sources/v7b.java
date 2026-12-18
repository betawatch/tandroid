// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v7b implements v03, s13 {
    public final v03 a;
    public final i13 b;

    public v7b(v03 v03Var, i13 i13Var) {
        this.a = v03Var;
        this.b = i13Var;
    }

    @Override // s13
    public final s13 getCallerFrame() {
        v03 v03Var = this.a;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    @Override // v03
    public final i13 getContext() {
        return this.b;
    }

    @Override // v03
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
