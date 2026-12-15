// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ya3 extends rz2 {
    public jb3 a;
    public jq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jb3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.d = jb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(this);
    }
}
