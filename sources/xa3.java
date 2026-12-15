// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xa3 extends rz2 {
    public Object a;
    public jb3 b;
    public gs2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ jb3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.e = jb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
