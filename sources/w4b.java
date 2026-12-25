// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w4b extends bzb implements o15 {
    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new w4b(2, v13Var);
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        w4b w4bVar = (w4b) create((hv4) obj, (v13) obj2);
        etc etcVar = etc.a;
        w4bVar.invokeSuspend(etcVar);
        return etcVar;
    }
}
