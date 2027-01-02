// default package

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class vqi implements Iterable, Serializable {
    public static final vqi c = new vqi(csi.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = lqi.a;
    }

    public vqi(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if ((47 | (i - 47)) >= 0) {
            return;
        }
        cp3.d(dja.j(i, "End index: 47 >= "));
    }

    public byte c(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof vqi) && h() == ((vqi) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof vqi)) {
                return obj.equals(this);
            }
            vqi vqiVar = (vqi) obj;
            int i = this.a;
            int i2 = vqiVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int h = h();
                if (h > vqiVar.h()) {
                    tag.c(h, h());
                    return false;
                }
                if (h > vqiVar.h()) {
                    ld6.l(b50.h(h, vqiVar.h(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = vqiVar.b;
                int i3 = 0;
                int i4 = 0;
                while (i3 < h) {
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

    public byte g(int i) {
        return this.b[i];
    }

    public int h() {
        return this.b.length;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int h = h();
        Charset charset = csi.a;
        int i2 = h;
        for (int i3 = 0; i3 < h; i3++) {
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
        return new m61(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h = h();
        if (h() <= 50) {
            concat = uni.a(this);
        } else {
            k(h());
            byte[] bArr = this.b;
            rqi rqiVar = new rqi(bArr);
            k(bArr.length);
            concat = uni.a(rqiVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h);
        sb.append(" contents=\"");
        return b50.k(sb, concat, "\">");
    }
}
