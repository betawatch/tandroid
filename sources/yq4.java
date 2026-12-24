// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class yq4 extends oz2 {
    public tq4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ tq4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(tq4 tq4Var, nz2 nz2Var) {
        super(nz2Var);
        this.d = tq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
