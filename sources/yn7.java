// default package

import java.nio.charset.CharsetEncoder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yn7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final yn7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public yn7(String str, int i, int i2, nw3 nw3Var, int i3, yn7 yn7Var) {
        CharsetEncoder[] charsetEncoderArr = nw3Var.a;
        this.a = i;
        this.b = i2;
        boolean z = i2 == 1 && str.charAt(i) == 65535;
        this.c = z;
        this.d = i3;
        this.e = yn7Var;
        int length = z ? 1 : i2 == 2 ? str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length : String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
        length = (yn7Var != null ? yn7Var.d : 0) != i3 ? length + 3 : length;
        this.f = yn7Var != null ? length + yn7Var.f : length;
    }
}
