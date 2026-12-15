// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yva extends rz2 {
    public Object a;
    public jq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ bwa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yva(bwa bwaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = bwaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
