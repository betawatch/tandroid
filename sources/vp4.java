// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class vp4 extends yy2 {
    public qp4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ qp4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp4(qp4 qp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = qp4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
