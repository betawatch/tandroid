// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class y8a extends w13 {
    public qqa a;
    public ix7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ qqa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8a(qqa qqaVar, w13 w13Var) {
        super(w13Var);
        this.d = qqaVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.a0(this);
    }
}
