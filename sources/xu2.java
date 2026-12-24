// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xu2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public mv2 f;
    public final HashSet g;

    public xu2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(ei9.a(cls));
        for (Class cls2 : clsArr) {
            clf.a(cls2, "Null interface");
            this.b.add(ei9.a(cls2));
        }
    }

    public final void a(fl3 fl3Var) {
        if (this.b.contains(fl3Var.a)) {
            wo6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(fl3Var);
        }
    }

    public final yu2 b() {
        if (!(this.f != null)) {
            w5c.h("Missing required property: factory.");
            return null;
        }
        return new yu2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            w5c.h("Instantiation type has already been set.");
        }
    }

    public xu2(ei9 ei9Var, ei9... ei9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(ei9Var);
        for (ei9 ei9Var2 : ei9VarArr) {
            clf.a(ei9Var2, "Null interface");
        }
        Collections.addAll(this.b, ei9VarArr);
    }
}
