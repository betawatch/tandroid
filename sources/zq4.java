// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class zq4 extends rz2 {
    public vq4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ vq4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq4(vq4 vq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = vq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
