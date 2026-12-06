// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zg9 extends cz2 {
    public qo7 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ah9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg9(ah9 ah9Var, cz2 cz2Var) {
        super(cz2Var);
        this.c = ah9Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(this);
    }
}
