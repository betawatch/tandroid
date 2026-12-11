// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class yp4 extends ez2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ zp4 c;
    public Object d;
    public vp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp4(zp4 zp4Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = zp4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.i(null, this);
    }
}
