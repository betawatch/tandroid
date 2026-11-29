// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vk4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(oz5 oz5Var, boolean z) {
        na5 na5Var = (na5) this.d;
        if (((oz5) this.c) != oz5Var) {
            hm.r(na5Var);
            this.c = oz5Var;
            if (z) {
                ((b6d) this.b).a(oz5Var);
            }
            if (oz5Var == oz5.b || oz5Var == oz5.c) {
                hm.d3(na5Var, this.a);
            }
        }
    }
}
