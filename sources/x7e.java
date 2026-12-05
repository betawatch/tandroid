// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class x7e implements Iterable, Serializable {
    public static final x7e c = new x7e(fge.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = c5e.a;
    }

    public x7e(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            zt3.g(tg4.o(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            zt3.g(a10.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        zt3.g(a10.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static x7e l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new x7e(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof x7e) && j() == ((x7e) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof x7e)) {
                return obj.equals(this);
            }
            x7e x7eVar = (x7e) obj;
            int i = this.a;
            int i2 = x7eVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > x7eVar.j()) {
                    b8d.c(j, j());
                    return false;
                }
                if (j > x7eVar.j()) {
                    zf6.i(a10.h(j, x7eVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = x7eVar.b;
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

    public byte h(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int j = j();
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
        return new j61(this);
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
            concat = lff.a(this);
        } else {
            int k = k(0, 47, j());
            concat = lff.a(k == 0 ? c : new c7e(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return a10.k(sb, concat, "\">");
    }
}
