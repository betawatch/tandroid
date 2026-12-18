// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z3b extends gyb implements l05 {
    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new z3b(2, v03Var);
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        z3b z3bVar = (z3b) create((eu4) obj, (v03) obj2);
        fsc fscVar = fsc.a;
        z3bVar.invokeSuspend(fscVar);
        return fscVar;
    }
}
