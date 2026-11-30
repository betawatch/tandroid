// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy2 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy0 b;

    public /* synthetic */ yy2(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                ((cz2) oy0Var).W1.addAll((List) obj2);
                break;
            default:
                ((l6a) oy0Var).f2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
