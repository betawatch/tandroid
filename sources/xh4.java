// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xh4 extends vy2 {
    public yh4 a;
    public Object b;
    public Object c;
    public ji4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ yh4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh4(yh4 yh4Var, vy2 vy2Var) {
        super(vy2Var);
        this.f = yh4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
