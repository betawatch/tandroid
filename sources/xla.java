// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xla extends xy2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ yla b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xla(yla ylaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = ylaVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.c(null, this);
    }
}
