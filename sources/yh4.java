// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yh4 extends xy2 {
    public zh4 a;
    public Object b;
    public Object c;
    public ki4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ zh4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh4(zh4 zh4Var, xy2 xy2Var) {
        super(xy2Var);
        this.f = zh4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
