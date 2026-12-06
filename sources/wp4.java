// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class wp4 extends cz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ xp4 c;
    public xp4 d;
    public rp4 e;
    public iz9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp4(xp4 xp4Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = xp4Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
