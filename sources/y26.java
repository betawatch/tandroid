// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class y26 extends w13 {
    public Object a;
    public /* synthetic */ Object b;
    public final /* synthetic */ h5g c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y26(h5g h5gVar, w13 w13Var) {
        super(w13Var);
        this.c = h5gVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.d(null, this);
    }
}
