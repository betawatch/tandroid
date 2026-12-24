// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v5b extends i0c implements q15 {
    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new v5b(2, x13Var);
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        v5b v5bVar = (v5b) create((jv4) obj, (x13) obj2);
        nuc nucVar = nuc.a;
        v5bVar.invokeSuspend(nucVar);
        return nucVar;
    }
}
