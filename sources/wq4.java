// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wq4 extends rz2 {
    public xq4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xq4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq4(xq4 xq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = xq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
