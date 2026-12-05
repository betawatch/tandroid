// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vy5 extends jac {
    public final /* synthetic */ fv4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy5(Iterator it, fv4 fv4Var) {
        super(it);
        this.b = fv4Var;
    }

    @Override // jac
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
