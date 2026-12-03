// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vf4 extends xy2 {
    public wf4 a;
    public Object b;
    public Object c;
    public hg4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ wf4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf4(wf4 wf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.f = wf4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
