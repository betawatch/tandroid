// default package

import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ye1 implements my3 {
    public static final ye1 c = new ye1(new int[]{1, 2});
    public final /* synthetic */ byte a = 1;
    public final int[] b;

    public ye1(String str, Charset charset) {
        int i;
        ly3 ly3Var = new ly3(str, charset);
        CharsetEncoder[] charsetEncoderArr = ly3Var.a;
        int i2 = 0;
        int i3 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i2 < this.b.length) {
                char charAt = str.charAt(i2);
                int[] iArr = this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i2] = charAt;
                i2++;
            }
            return;
        }
        int length = str.length();
        os7[][] os7VarArr = (os7[][]) Array.newInstance((Class<?>) os7.class, length + 1, charsetEncoderArr.length);
        c(str, ly3Var, os7VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                os7 os7Var = os7VarArr[i4][i5];
                if (os7Var != null && i4 < length) {
                    c(str, ly3Var, os7VarArr, i4, os7Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                os7VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            os7 os7Var2 = os7VarArr[length][i8];
            if (os7Var2 != null && (i = os7Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            wzb.b(ny6.m("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        os7 os7Var3 = os7VarArr[length][i3];
        while (os7Var3 != null) {
            os7 os7Var4 = os7Var3.c;
            int i9 = os7Var3.b;
            char c2 = os7Var3.a;
            if (c2 == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((os7Var4 == null ? 0 : os7Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(rm1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
            }
            os7Var3 = os7Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void c(String str, ly3 ly3Var, os7[][] os7VarArr, int i, os7 os7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = ly3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = ly3Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                os7 os7Var2 = new os7(charAt, ly3Var, i2, os7Var);
                os7[] os7VarArr2 = os7VarArr[i + 1];
                os7 os7Var3 = os7VarArr2[i2];
                if (os7Var3 == null || os7Var3.d > os7Var2.d) {
                    os7VarArr2[i2] = os7Var2;
                }
            }
            i2++;
        }
    }

    @Override // my3
    public final int a(int i) {
        if (i >= 0) {
            if (i < this.b.length) {
                if (b(i)) {
                    return r0[i] - 256;
                }
                nn6.k(nk4.p(i, "value at ", " is not an ECI but a character"));
                return 0;
            }
        }
        au3.e(String.valueOf(i));
        return 0;
    }

    @Override // my3
    public final boolean b(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        au3.e(String.valueOf(i));
        return false;
    }

    @Override // my3
    public final char charAt(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                if (b(i)) {
                    nn6.k(nk4.p(i, "value at ", " is not a character but an ECI"));
                    return (char) 0;
                }
                if (i < 0 || i >= iArr.length) {
                    au3.e(String.valueOf(i));
                    return (char) 0;
                }
                int i2 = iArr[i];
                if (i2 == 1000) {
                    return (char) 65535;
                }
                return (char) i2;
            }
        }
        au3.e(String.valueOf(i));
        return (char) 0;
    }

    public final void d(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            wzb.b("Custom icon does not have a backing IconCompat");
            return;
        }
        int i = icon.i();
        for (int i2 : this.b) {
            if (i == i2) {
                if (i != 4 || "content".equalsIgnoreCase(icon.j().getScheme())) {
                    return;
                }
                nn6.j(icon, "Unsupported URI scheme for: ");
                return;
            }
        }
        nn6.k(le9.l(i, "Custom icon type is not allowed: "));
    }

    @Override // my3
    public final int length() {
        return this.b.length;
    }

    @Override // my3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.b.length) {
            au3.e(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (b(i)) {
                nn6.k(nk4.p(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < this.b.length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (b(i)) {
                        sb.append("ECI(");
                        sb.append(a(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ye1(int[] iArr) {
        this.b = iArr;
    }
}
