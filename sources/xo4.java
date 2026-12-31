// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class xo4 extends ix2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ yo4 c;
    public Object d;
    public uo4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(yo4 yo4Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = yo4Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.o(null, this);
    }
}
