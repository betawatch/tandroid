// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y7b extends cz2 {
    public z7b a;
    public rp4 b;
    public a8b c;
    public rz5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ z7b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7b(z7b z7bVar, bz2 bz2Var) {
        super(bz2Var);
        this.h = z7bVar;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.j(null, this);
        return xz2.a;
    }
}
