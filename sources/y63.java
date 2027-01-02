// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y63 extends jw2 {
    public Object a;
    public Object b;
    public Object c;
    public j99 d;
    public w73 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ z63 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y63(z63 z63Var, jw2 jw2Var) {
        super(jw2Var);
        this.h = z63Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
