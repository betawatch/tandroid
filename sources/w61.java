// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class w61 implements Iterable, Serializable {
    public static final w61 c = new w61(ax5.b);
    public static final v61 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = qk.a() ? new rrf((byte) 14) : new cjf((byte) 14);
    }

    public w61(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            fu3.g(ah4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            fu3.g(j10.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        fu3.g(j10.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static w61 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new w61(d.i(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof w61) && size() == ((w61) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof w61)) {
                return obj.equals(this);
            }
            w61 w61Var = (w61) obj;
            int i = this.a;
            int i2 = w61Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > w61Var.size()) {
                    t8d.c(size, size());
                    return false;
                }
                if (size > w61Var.size()) {
                    t8d.h(w61Var.size(), gp9.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = w61Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = w61Var.l();
                while (l2 < l) {
                    if (this.b[l2] == bArr[l3]) {
                        l2++;
                        l3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public byte h(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int l = l();
        int i2 = size;
        for (int i3 = l; i3 < l + size; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t61(this);
    }

    public void k(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public int l() {
        return 0;
    }

    public byte m(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = d9f.a(this);
        } else {
            int i = i(0, 47, size());
            concat = d9f.a(i == 0 ? c : new u61(this.b, l(), i)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return j10.k(sb, concat, "\">");
    }
}
