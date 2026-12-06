// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class zqf implements Iterable, Serializable {
    public static final zqf c = new zqf(gsf.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = pqf.a;
    }

    public zqf(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        du3.g(to9.k(i, "End index: 47 >= "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zqf) && j() == ((zqf) obj).j()) {
            if (j() == 0) {
                return true;
            }
            if (!(obj instanceof zqf)) {
                return obj.equals(this);
            }
            zqf zqfVar = (zqf) obj;
            int i = this.a;
            int i2 = zqfVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int j = j();
                if (j > zqfVar.j()) {
                    i8d.c(j, j());
                    return false;
                }
                if (j > zqfVar.j()) {
                    eg6.i(f10.h(j, zqfVar.j(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = zqfVar.b;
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
        Charset charset = gsf.a;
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
        return new o61(this);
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
            concat = hjf.a(this);
        } else {
            k(j());
            byte[] bArr = this.b;
            vqf vqfVar = new vqf(bArr);
            k(bArr.length);
            concat = hjf.a(vqfVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(j);
        sb.append(" contents=\"");
        return f10.k(sb, concat, "\">");
    }
}
