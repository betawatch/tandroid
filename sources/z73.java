// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z73 extends jx2 {
    public Object a;
    public Object b;
    public Object c;
    public xa9 d;
    public x83 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ a83 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z73(a83 a83Var, jx2 jx2Var) {
        super(jx2Var);
        this.h = a83Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
