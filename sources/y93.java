// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y93 extends yy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ z93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y93(z93 z93Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = z93Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
