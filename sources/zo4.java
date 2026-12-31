// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class zo4 extends ix2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ oj3 c;
    public oj3 d;
    public uo4 e;
    public ew9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo4(oj3 oj3Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = oj3Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.o(null, this);
    }
}
