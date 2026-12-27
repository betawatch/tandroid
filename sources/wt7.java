// default package

import java.nio.charset.CharsetEncoder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wt7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final wt7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public wt7(String str, int i, int i2, nz3 nz3Var, int i3, wt7 wt7Var) {
        CharsetEncoder[] charsetEncoderArr = nz3Var.a;
        this.a = i;
        this.b = i2;
        boolean z = i2 == 1 && str.charAt(i) == 65535;
        this.c = z;
        this.d = i3;
        this.e = wt7Var;
        int length = z ? 1 : i2 == 2 ? str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length : String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
        length = (wt7Var != null ? wt7Var.d : 0) != i3 ? length + 3 : length;
        this.f = wt7Var != null ? length + wt7Var.f : length;
    }
}
