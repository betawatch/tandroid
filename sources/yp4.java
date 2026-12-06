// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class yp4 extends cz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ e27 c;
    public e27 d;
    public rp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp4(e27 e27Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = e27Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
