// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class wq4 extends oz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ xq4 c;
    public tq4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq4(xq4 xq4Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = xq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
