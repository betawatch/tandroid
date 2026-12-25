// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vu2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public kv2 f;
    public final HashSet g;

    public vu2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(eh9.a(cls));
        for (Class cls2 : clsArr) {
            vjf.a(cls2, "Null interface");
            this.b.add(eh9.a(cls2));
        }
    }

    public final void a(dl3 dl3Var) {
        if (this.b.contains(dl3Var.a)) {
            to6.k("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(dl3Var);
        }
    }

    public final wu2 b() {
        if (!(this.f != null)) {
            qac.g("Missing required property: factory.");
            return null;
        }
        return new wu2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            qac.g("Instantiation type has already been set.");
        }
    }

    public vu2(eh9 eh9Var, eh9... eh9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(eh9Var);
        for (eh9 eh9Var2 : eh9VarArr) {
            vjf.a(eh9Var2, "Null interface");
        }
        Collections.addAll(this.b, eh9VarArr);
    }
}
