// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yc3 extends q13 {
    public ld3 a;
    public sx7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ld3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc3(ld3 ld3Var, q13 q13Var) {
        super(q13Var);
        this.d = ld3Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
