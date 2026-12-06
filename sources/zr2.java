// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public os2 f;
    public final HashSet g;

    public zr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(l79.a(cls));
        for (Class cls2 : clsArr) {
            v4f.a(cls2, "Null interface");
            this.b.add(l79.a(cls2));
        }
    }

    public final void a(vg3 vg3Var) {
        if (this.b.contains(vg3Var.a)) {
            eg6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(vg3Var);
        }
    }

    public final as2 b() {
        if (!(this.f != null)) {
            fpb.c("Missing required property: factory.");
            return null;
        }
        return new as2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            fpb.c("Instantiation type has already been set.");
        }
    }

    public zr2(l79 l79Var, l79... l79VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(l79Var);
        for (l79 l79Var2 : l79VarArr) {
            v4f.a(l79Var2, "Null interface");
        }
        Collections.addAll(this.b, l79VarArr);
    }
}
