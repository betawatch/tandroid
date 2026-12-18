// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class zaa extends b2 implements s13 {
    public final v03 e;

    public zaa(v03 v03Var, i13 i13Var) {
        super(i13Var, true);
        this.e = v03Var;
    }

    @Override // n76
    public final boolean A() {
        return true;
    }

    @Override // n76
    public void f(Object obj) {
        hd8.b(wbf.a(this.e), hze.a(obj));
    }

    @Override // n76
    public void g(Object obj) {
        this.e.resumeWith(hze.a(obj));
    }

    @Override // s13
    public final s13 getCallerFrame() {
        v03 v03Var = this.e;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }
}
