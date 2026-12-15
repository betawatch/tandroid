// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class yq4 extends rz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ x37 c;
    public vq4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(x37 x37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = x37Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.g(null, this);
    }
}
