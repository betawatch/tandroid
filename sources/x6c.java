// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class x6c {
    public static final x6c d = new x6c(new w6c[0]);
    public static final String e;
    public final int a;
    public final ce9 b;
    public int c;

    static {
        String str = jhc.a;
        e = "0";
    }

    public x6c(w6c... w6cVarArr) {
        ce9 r = pr5.r(w6cVarArr);
        this.b = r;
        this.a = w6cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((w6c) r.get(i)).equals(r.get(i3))) {
                    ald.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final w6c a(int i) {
        return (w6c) this.b.get(i);
    }

    public final int b(w6c w6cVar) {
        int indexOf = this.b.indexOf(w6cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x6c.class != obj.getClass()) {
            return false;
        }
        x6c x6cVar = (x6c) obj;
        return this.a == x6cVar.a && this.b.equals(x6cVar.b);
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int hashCode = this.b.hashCode();
        this.c = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.b.toString();
    }
}
