// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yc3 extends p13 {
    public Object a;
    public kd3 b;
    public fu2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ kd3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc3(kd3 kd3Var, p13 p13Var) {
        super(p13Var);
        this.e = kd3Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
