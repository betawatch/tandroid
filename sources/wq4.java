// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class wq4 extends rz2 {
    public sq4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ sq4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq4(sq4 sq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = sq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
