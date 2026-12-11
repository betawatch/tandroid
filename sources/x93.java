// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x93 extends ez2 {
    public Object a;
    public Object b;
    public Object c;
    public jg9 d;
    public va3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ y93 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x93(y93 y93Var, ez2 ez2Var) {
        super(ez2Var);
        this.h = y93Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
