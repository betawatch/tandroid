// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class zn4 extends jx2 {
    public un4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ un4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn4(un4 un4Var, ix2 ix2Var) {
        super(ix2Var);
        this.d = un4Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
