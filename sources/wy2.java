// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy2 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy0 b;

    public /* synthetic */ wy2(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                ((az2) oy0Var).W1.addAll((List) obj2);
                break;
            default:
                ((e5a) oy0Var).f2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
