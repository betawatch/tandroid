// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xf4 extends yy2 {
    public yf4 a;
    public Object b;
    public Object c;
    public jg4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ yf4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf4(yf4 yf4Var, yy2 yy2Var) {
        super(yy2Var);
        this.f = yf4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
