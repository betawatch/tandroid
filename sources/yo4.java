// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class yo4 extends ey2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ zo4 c;
    public vo4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(zo4 zo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = zo4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
