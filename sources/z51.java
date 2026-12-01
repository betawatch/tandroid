// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class z51 implements Iterable, Serializable {
    public static final z51 c = new z51(pu5.b);
    public static final y51 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = wj.a() ? new mof((byte) 14) : new xff((byte) 14);
    }

    public z51(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int i(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            dt3.g(nf4.o(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            dt3.g(m00.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        dt3.g(m00.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static z51 j(int i, int i2, byte[] bArr) {
        i(i, i + i2, bArr.length);
        return new z51(d.j(i, i2, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof z51) && size() == ((z51) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof z51)) {
                return obj.equals(this);
            }
            z51 z51Var = (z51) obj;
            int i = this.a;
            int i2 = z51Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > z51Var.size()) {
                    u5d.c(size, size());
                    return false;
                }
                if (size > z51Var.size()) {
                    u5d.h(z51Var.size(), nm9.l(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = z51Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = z51Var.l();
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
        return new w51(this);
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
            concat = u5f.a(this);
        } else {
            int i = i(0, 47, size());
            concat = u5f.a(i == 0 ? c : new x51(this.b, l(), i)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return m00.k(sb, concat, "\">");
    }
}
