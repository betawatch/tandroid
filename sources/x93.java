// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x93 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ y93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x93(y93 y93Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = y93Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
