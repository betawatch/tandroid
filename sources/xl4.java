// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xl4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(e16 e16Var, boolean z) {
        zv5 zv5Var = (zv5) this.d;
        if (((e16) this.c) != e16Var) {
            pm.r(zv5Var);
            this.c = e16Var;
            if (z) {
                ((qwf) this.b).a(e16Var);
            }
            if (e16Var == e16.b || e16Var == e16.c) {
                pm.i3(zv5Var, this.a);
            }
        }
    }
}
