// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zd4 extends jx2 {
    public ae4 a;
    public Object b;
    public Object c;
    public le4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ae4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd4(ae4 ae4Var, jx2 jx2Var) {
        super(jx2Var);
        this.f = ae4Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
