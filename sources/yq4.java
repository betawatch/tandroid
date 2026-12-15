// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class yq4 extends rz2 {
    public uq4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ uq4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(uq4 uq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = uq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
