// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vua extends lob implements tv4 {
    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new vua(2, gz2Var);
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        vua vuaVar = (vua) create((xp4) obj, (gz2) obj2);
        whc whcVar = whc.a;
        vuaVar.invokeSuspend(whcVar);
        return whcVar;
    }
}
