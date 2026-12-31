// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class v61 implements Iterable, Serializable {
    public static final v61 c = new v61(gv5.b);
    public static final u61 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = fl.a() ? new qci((byte) 15) : new ojh((byte) 15);
    }

    public v61(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            lq3.d(of4.q(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            lq3.d(c50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        lq3.d(c50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static v61 h(int i, int i2, byte[] bArr) {
        g(i, i + i2, bArr.length);
        return new v61(d.b(i, i2, bArr));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof v61) && size() == ((v61) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof v61)) {
                return obj.equals(this);
            }
            v61 v61Var = (v61) obj;
            int i = this.a;
            int i2 = v61Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > v61Var.size()) {
                    scg.b(size, size());
                    return false;
                }
                if (size > v61Var.size()) {
                    scg.g(v61Var.size(), loa.n(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = v61Var.b;
                int l = l() + size;
                int l2 = l();
                int l3 = v61Var.l();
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
        return new s61(this);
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
            concat = mci.a(this);
        } else {
            int g = g(0, 47, size());
            concat = mci.a(g == 0 ? c : new t61(this.b, l(), g)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return c50.k(sb, concat, "\">");
    }
}
