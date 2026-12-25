// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vl4 extends w13 {
    public wl4 a;
    public Object b;
    public Object c;
    public hm4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ wl4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl4(wl4 wl4Var, w13 w13Var) {
        super(w13Var);
        this.f = wl4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
