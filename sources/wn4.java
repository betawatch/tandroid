// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class wn4 extends gy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ nz6 c;
    public nz6 d;
    public qn4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn4(nz6 nz6Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = nz6Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
