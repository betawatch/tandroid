// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vr2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final js2 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public vr2(String str, Set set, Set set2, int i, int i2, js2 js2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = js2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static ur2 a(s59 s59Var) {
        return new ur2(s59Var, new s59[0]);
    }

    public static ur2 b(Class cls) {
        return new ur2(cls, new Class[0]);
    }

    public static vr2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(s59.a(cls));
        for (Class cls2 : clsArr) {
            w2f.a(cls2, "Null interface");
            hashSet.add(s59.a(cls2));
        }
        return new vr2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new tr2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
