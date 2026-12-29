// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xh4 extends xy2 {
    public zh4 a;
    public fh4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ zh4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh4(zh4 zh4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = zh4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
