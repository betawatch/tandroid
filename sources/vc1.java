// default package

import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vc1 implements it3 {
    public static final vc1 c = new vc1(new int[]{1, 2});
    public final /* synthetic */ byte a = 1;
    public final int[] b;

    public vc1(String str, Charset charset) {
        int i;
        ht3 ht3Var = new ht3(str, charset);
        CharsetEncoder[] charsetEncoderArr = ht3Var.a;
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
        mh7[][] mh7VarArr = (mh7[][]) Array.newInstance((Class<?>) mh7.class, length + 1, charsetEncoderArr.length);
        c(str, ht3Var, mh7VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                mh7 mh7Var = mh7VarArr[i4][i5];
                if (mh7Var != null && i4 < length) {
                    c(str, ht3Var, mh7VarArr, i4, mh7Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                mh7VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            mh7 mh7Var2 = mh7VarArr[length][i8];
            if (mh7Var2 != null && (i = mh7Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            wtb.i(me4.y("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        mh7 mh7Var3 = mh7VarArr[length][i3];
        while (mh7Var3 != null) {
            mh7 mh7Var4 = mh7Var3.c;
            int i9 = mh7Var3.b;
            char c2 = mh7Var3.a;
            if (c2 == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((mh7Var4 == null ? 0 : mh7Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(lk1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
            }
            mh7Var3 = mh7Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void c(String str, ht3 ht3Var, mh7[][] mh7VarArr, int i, mh7 mh7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = ht3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = ht3Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                mh7 mh7Var2 = new mh7(charAt, ht3Var, i2, mh7Var);
                mh7[] mh7VarArr2 = mh7VarArr[i + 1];
                mh7 mh7Var3 = mh7VarArr2[i2];
                if (mh7Var3 == null || mh7Var3.d > mh7Var2.d) {
                    mh7VarArr2[i2] = mh7Var2;
                }
            }
            i2++;
        }
    }

    @Override // it3
    public final int a(int i) {
        if (i >= 0) {
            if (i < this.b.length) {
                if (b(i)) {
                    return r0[i] - 256;
                }
                kr5.i(me4.n(i, "value at ", " is not an ECI but a character"));
                return 0;
            }
        }
        bv3.g(String.valueOf(i));
        return 0;
    }

    @Override // it3
    public final boolean b(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        bv3.g(String.valueOf(i));
        return false;
    }

    @Override // it3
    public final char charAt(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                if (b(i)) {
                    kr5.i(me4.n(i, "value at ", " is not a character but an ECI"));
                    return (char) 0;
                }
                if (i < 0 || i >= iArr.length) {
                    bv3.g(String.valueOf(i));
                    return (char) 0;
                }
                int i2 = iArr[i];
                if (i2 == 1000) {
                    return (char) 65535;
                }
                return (char) i2;
            }
        }
        bv3.g(String.valueOf(i));
        return (char) 0;
    }

    public final void d(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            wtb.i("Custom icon does not have a backing IconCompat");
            return;
        }
        int i = icon.i();
        for (int i2 : this.b) {
            if (i == i2) {
                if (i != 4 || "content".equalsIgnoreCase(icon.j().getScheme())) {
                    return;
                }
                kr5.q(icon, "Unsupported URI scheme for: ");
                return;
            }
        }
        kr5.i(ck9.k(i, "Custom icon type is not allowed: "));
    }

    @Override // it3
    public final int length() {
        return this.b.length;
    }

    @Override // it3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.b.length) {
            bv3.g(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (b(i)) {
                kr5.i(me4.n(i, "value at ", " is not a character but an ECI"));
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

    public vc1(int[] iArr) {
        this.b = iArr;
    }
}
