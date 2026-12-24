// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class va3 implements Comparable, Serializable {
    public final Comparable a;

    public va3(Comparable comparable) {
        this.a = comparable;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(va3 va3Var) {
        if (va3Var == ta3.d) {
            return 1;
        }
        if (va3Var == ta3.c) {
            return -1;
        }
        Comparable comparable = va3Var.a;
        int i = gk9.c;
        int compareTo = this.a.compareTo(comparable);
        return compareTo != 0 ? compareTo : Boolean.compare(this instanceof ua3, va3Var instanceof ua3);
    }

    public void b(StringBuilder sb) {
        sb.append('(');
        sb.append(this.a);
    }

    public void c(StringBuilder sb) {
        sb.append(this.a);
        sb.append(']');
    }

    public Comparable d() {
        return this.a;
    }

    public boolean e(Comparable comparable) {
        int i = gk9.c;
        return this.a.compareTo(comparable) < 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof va3) {
            try {
                if (compareTo((va3) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public int hashCode() {
        return ~this.a.hashCode();
    }
}
