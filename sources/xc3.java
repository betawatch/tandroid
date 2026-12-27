// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xc3 extends p13 {
    public kd3 a;
    public ex7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ kd3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc3(kd3 kd3Var, p13 p13Var) {
        super(p13Var);
        this.d = kd3Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
