// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xl4 extends y13 {
    public yl4 a;
    public Object b;
    public Object c;
    public jm4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ yl4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl4(yl4 yl4Var, y13 y13Var) {
        super(y13Var);
        this.f = yl4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
