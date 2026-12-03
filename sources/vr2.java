// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ks2 f;
    public final HashSet g;

    public vr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(t59.a(cls));
        for (Class cls2 : clsArr) {
            w2f.a(cls2, "Null interface");
            this.b.add(t59.a(cls2));
        }
    }

    public final void a(qg3 qg3Var) {
        if (this.b.contains(qg3Var.a)) {
            pf6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(qg3Var);
        }
    }

    public final wr2 b() {
        if (!(this.f != null)) {
            knb.g("Missing required property: factory.");
            return null;
        }
        return new wr2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            knb.g("Instantiation type has already been set.");
        }
    }

    public vr2(t59 t59Var, t59... t59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(t59Var);
        for (t59 t59Var2 : t59VarArr) {
            w2f.a(t59Var2, "Null interface");
        }
        Collections.addAll(this.b, t59VarArr);
    }
}
