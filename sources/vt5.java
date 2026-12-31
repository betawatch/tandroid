// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vt5 extends ix2 {
    public Object a;
    public /* synthetic */ Object b;
    public final /* synthetic */ fk7 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt5(fk7 fk7Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = fk7Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
