// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx2 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ vx2(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                ((zx2) nz0Var).V1.addAll((List) obj2);
                break;
            default:
                ((e2a) nz0Var).e2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
