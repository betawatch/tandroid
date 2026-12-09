// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z93 extends hz2 {
    public Object a;
    public Object b;
    public Object c;
    public sg9 d;
    public xa3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ aa3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z93(aa3 aa3Var, hz2 hz2Var) {
        super(hz2Var);
        this.h = aa3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
