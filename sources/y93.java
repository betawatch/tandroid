// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y93 extends vy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ z93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y93(z93 z93Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = z93Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
