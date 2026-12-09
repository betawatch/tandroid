// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zm4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(i36 i36Var, boolean z) {
        k75 k75Var = (k75) this.d;
        if (((i36) this.c) != i36Var) {
            bm.r(k75Var);
            this.c = i36Var;
            if (z) {
                ((zbd) this.b).a(i36Var);
            }
            if (i36Var == i36.b || i36Var == i36.c) {
                bm.g3(k75Var, this.a);
            }
        }
    }
}
