// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class zwf implements Iterable, Serializable {
    public static final zwf c = new zwf(gyf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = pwf.a;
    }

    public zwf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        xu3.e(nu9.k(i, "End index: 47 >= "));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zwf) && j() == ((zwf) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof zwf)) {
                return obj.equals(this);
            }
            zwf zwfVar = (zwf) obj;
            int i = this.a;
            int i2 = zwfVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > zwfVar.j()) {
                    tsf.b(j, j());
                    return false;
                }
                if (j > zwfVar.j()) {
                    vi6.i(o40.i(j, zwfVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = zwfVar.b;
                int i3 = 0;
                int i4 = 0;
                while (i3 < j) {
                    if (this.b[i3] == bArr[i4]) {
                        i3++;
                        i4++;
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
        int j = j();
        Charset charset = gyf.a;
        int i2 = j;
        for (int i3 = 0; i3 < j; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public byte i(int i) {
        return this.b[i];
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new t61(this);
    }

    public int j() {
        return this.b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int j = j();
        if (j() <= 50) {
            concat = dpf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            vwf vwfVar = new vwf(bArr);
            k(bArr.length);
            concat = dpf.a(vwfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return o40.l(sb, concat, "\">");
    }
}
