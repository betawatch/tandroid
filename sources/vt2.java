// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vt2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ wt2 d;

    public vt2(wt2 wt2Var, int i) {
        super((byte) 0, false);
        this.d = wt2Var;
        Object obj = wt2.w;
        this.b = wt2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        wt2 wt2Var = this.d;
        if (i == -1 || i >= wt2Var.size() || !z2h.a(obj, wt2Var.g(this.c))) {
            Object obj2 = wt2.w;
            this.c = wt2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        wt2 wt2Var = this.d;
        Map d = wt2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return wt2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        wt2 wt2Var = this.d;
        Map d = wt2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            wt2Var.put(obj2, obj);
            return null;
        }
        Object l = wt2Var.l(i);
        int i2 = this.c;
        Object[] objArr = wt2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
