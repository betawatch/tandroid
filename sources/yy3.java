// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class yy3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final sda b;
    public volatile byte c = 0;

    public yy3(sda sdaVar, int i) {
        this.b = sdaVar;
        this.a = i;
    }

    public final int a(int i) {
        jj7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final jj7 b() {
        ThreadLocal threadLocal = d;
        jj7 jj7Var = (jj7) threadLocal.get();
        if (jj7Var == null) {
            jj7Var = new jj7();
            threadLocal.set(jj7Var);
        }
        kj7 kj7Var = (kj7) this.b.a;
        int a = kj7Var.a(6);
        if (a != 0) {
            int i = a + kj7Var.a;
            int i2 = kj7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = kj7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = kj7Var.b;
            jj7Var.b = byteBuffer;
            if (byteBuffer != null) {
                jj7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                jj7Var.c = i4;
                jj7Var.d = jj7Var.b.getShort(i4);
                return jj7Var;
            }
            jj7Var.a = 0;
            jj7Var.c = 0;
            jj7Var.d = 0;
        }
        return jj7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        jj7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        jj7 b2 = b();
        int a2 = b2.a(16);
        if (a2 != 0) {
            int i2 = a2 + b2.a;
            i = b2.b.getInt(b2.b.getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
