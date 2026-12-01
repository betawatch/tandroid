// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wo4 extends ey2 {
    public xo4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xo4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo4(xo4 xo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.d = xo4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
