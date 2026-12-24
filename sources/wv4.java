// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class wv4 extends y13 {
    public sv4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ sv4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv4(sv4 sv4Var, x13 x13Var) {
        super(x13Var);
        this.d = sv4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
