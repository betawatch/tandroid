// default package

import j$.util.function.Predicate$-CC;
import java.util.function.Predicate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class vb5 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvc b;

    public /* synthetic */ vb5(lvc lvcVar, byte b) {
        this.a = b;
        this.b = lvcVar;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        byte b = this.a;
        return Predicate$-CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        lvc lvcVar = (lvc) obj;
        switch (this.a) {
            case 0:
                if (lvcVar.id == this.b.id) {
                }
                break;
            default:
                if (lvcVar.id == this.b.id) {
                }
                break;
        }
        return false;
    }
}
