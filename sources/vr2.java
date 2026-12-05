// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        hashSet.add(c79.a(cls));
        for (Class cls2 : clsArr) {
            r4f.a(cls2, "Null interface");
            this.b.add(c79.a(cls2));
        }
    }

    public final void a(pg3 pg3Var) {
        if (this.b.contains(pg3Var.a)) {
            zf6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(pg3Var);
        }
    }

    public final wr2 b() {
        if (!(this.f != null)) {
            xob.c("Missing required property: factory.");
            return null;
        }
        return new wr2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            xob.c("Instantiation type has already been set.");
        }
    }

    public vr2(c79 c79Var, c79... c79VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(c79Var);
        for (c79 c79Var2 : c79VarArr) {
            r4f.a(c79Var2, "Null interface");
        }
        Collections.addAll(this.b, c79VarArr);
    }
}
