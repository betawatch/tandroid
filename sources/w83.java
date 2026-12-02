// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class w83 extends ey2 {
    public Object a;
    public Object b;
    public Object c;
    public jd9 d;
    public u93 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ x83 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(x83 x83Var, ey2 ey2Var) {
        super(ey2Var);
        this.h = x83Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
