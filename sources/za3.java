// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class za3 extends oz2 {
    public Object a;
    public Object b;
    public Serializable c;
    public mj9 d;
    public boolean e;
    public int f;
    public /* synthetic */ Object h;
    public final /* synthetic */ eb3 n;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za3(eb3 eb3Var, oz2 oz2Var) {
        super(oz2Var);
        this.n = eb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= TLObject.FLAG_31;
        return this.n.h(false, this);
    }
}
