// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class v8e implements Iterable, Serializable {
    public static final v8e c = new v8e(dhe.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = a6e.a;
    }

    public v8e(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            hu3.g(bh4.n(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            hu3.g(k10.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        hu3.g(k10.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static v8e l(int i, int i2, byte[] bArr) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new v8e(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof v8e) && j() == ((v8e) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof v8e)) {
                return obj.equals(this);
            }
            v8e v8eVar = (v8e) obj;
            int i = this.a;
            int i2 = v8eVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > v8eVar.j()) {
                    c9d.c(j, j());
                    return false;
                }
                if (j > v8eVar.j()) {
                    jh6.j(k10.h(j, v8eVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = v8eVar.b;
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
            concat = lgf.a(this);
        } else {
            int k = k(0, 47, j());
            concat = lgf.a(k == 0 ? c : new a8e(k, this.b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return k10.k(sb, concat, "\">");
    }
}
