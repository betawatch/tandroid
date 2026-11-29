// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class vn4 extends gy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ pk4 c;
    public pk4 d;
    public qn4 e;
    public zu9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn4(pk4 pk4Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = pk4Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
