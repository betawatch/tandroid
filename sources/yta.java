// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yta extends pnb implements ov4 {
    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new yta(2, bz2Var);
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        yta ytaVar = (yta) create((rp4) obj, (bz2) obj2);
        chc chcVar = chc.a;
        ytaVar.invokeSuspend(chcVar);
        return chcVar;
    }
}
