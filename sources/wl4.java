// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wl4 extends y13 {
    public yl4 a;
    public el4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ yl4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl4(yl4 yl4Var, y13 y13Var) {
        super(y13Var);
        this.e = yl4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
