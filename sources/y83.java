// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y83 extends gy2 {
    public Object a;
    public Object b;
    public Object c;
    public hb9 d;
    public w93 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ z83 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y83(z83 z83Var, gy2 gy2Var) {
        super(gy2Var);
        this.h = z83Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
