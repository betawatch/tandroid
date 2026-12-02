// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class z6c {
    public static final z6c d = new z6c(new y6c[0]);
    public static final String e;
    public final int a;
    public final de9 b;
    public int c;

    static {
        String str = mhc.a;
        e = "0";
    }

    public z6c(y6c... y6cVarArr) {
        de9 r = or5.r(y6cVarArr);
        this.b = r;
        this.a = y6cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((y6c) r.get(i)).equals(r.get(i3))) {
                    bld.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final y6c a(int i) {
        return (y6c) this.b.get(i);
    }

    public final int b(y6c y6cVar) {
        int indexOf = this.b.indexOf(y6cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z6c.class != obj.getClass()) {
            return false;
        }
        z6c z6cVar = (z6c) obj;
        return this.a == z6cVar.a && this.b.equals(z6cVar.b);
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
