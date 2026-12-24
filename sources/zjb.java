// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zjb extends y13 {
    public akb a;
    public jv4 b;
    public bkb c;
    public h86 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ akb h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjb(akb akbVar, x13 x13Var) {
        super(x13Var);
        this.h = akbVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.e(null, this);
        return t23.a;
    }
}
