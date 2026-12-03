// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wf4 extends xy2 {
    public xf4 a;
    public Object b;
    public Object c;
    public ig4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ xf4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf4(xf4 xf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.f = xf4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
