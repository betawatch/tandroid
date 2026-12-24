// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wa3 extends oz2 {
    public eb3 a;
    public acb b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ eb3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa3(eb3 eb3Var, nz2 nz2Var) {
        super(nz2Var);
        this.e = eb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
