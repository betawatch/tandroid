// default package

import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ya4 extends fz9 {
    public final HashMap e = new HashMap();

    @Override // fz9
    public final cz9 h(Object obj) {
        return (cz9) this.e.get(obj);
    }

    @Override // fz9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
