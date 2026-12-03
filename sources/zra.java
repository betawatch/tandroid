// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zra extends ulb implements av4 {
    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zra(2, wy2Var);
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        zra zraVar = (zra) create((gp4) obj, (wy2) obj2);
        gfc gfcVar = gfc.a;
        zraVar.invokeSuspend(gfcVar);
        return gfcVar;
    }
}
