// default package

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class vkg implements Iterable, Serializable {
    public static final vkg c = new vkg(eng.a);
    public int a = 0;
    public final byte[] b;

    static {
        int i = gjg.a;
    }

    public vkg(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            av3.f(jl4.p(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            av3.f(w50.h(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        av3.f(w50.h(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static vkg o(int i, byte[] bArr) {
        n(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new vkg(bArr2);
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof vkg) && k() == ((vkg) obj).k()) {
            if (k() == 0) {
                return true;
            }
            if (!(obj instanceof vkg)) {
                return obj.equals(this);
            }
            vkg vkgVar = (vkg) obj;
            int i = this.a;
            int i2 = vkgVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int k = k();
                if (k > vkgVar.k()) {
                    j9f.b(k, k());
                    return false;
                }
                if (k > vkgVar.k()) {
                    no6.j(w50.h(k, vkgVar.k(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = vkgVar.b;
                int h = h() + k;
                int h2 = h();
                int h3 = vkgVar.h();
                while (h2 < h) {
                    if (this.b[h2] == bArr[h3]) {
                        h2++;
                        h3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public byte g(int i) {
        return this.b[i];
    }

    public int h() {
        return 0;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int k = k();
        int h = h();
        byte[] bArr = eng.a;
        int i2 = k;
        for (int i3 = h; i3 < h + k; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new g81(this);
    }

    public int k() {
        return this.b.length;
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final ByteArrayInputStream m() {
        return new ByteArrayInputStream(this.b, h(), k());
    }

    public final byte[] p() {
        int k = k();
        if (k == 0) {
            return eng.a;
        }
        byte[] bArr = new byte[k];
        l(k, bArr);
        return bArr;
    }

    public final String toString() {
        vkg ekgVar;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int k = k();
        if (k() <= 50) {
            concat = neh.a(this);
        } else {
            int n = n(0, 47, k());
            if (n == 0) {
                ekgVar = c;
            } else {
                ekgVar = new ekg(this.b, h(), n);
            }
            concat = neh.a(ekgVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(k);
        sb.append(" contents=\"");
        return w50.k(sb, concat, "\">");
    }
}
