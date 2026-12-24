// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vc3 extends y13 {
    public Object a;
    public Object b;
    public Object c;
    public fq9 d;
    public td3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ wc3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc3(wc3 wc3Var, y13 y13Var) {
        super(y13Var);
        this.h = wc3Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
