// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
