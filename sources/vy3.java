// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vy3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final nba b;
    public volatile byte c = 0;

    public vy3(nba nbaVar, int i) {
        this.b = nbaVar;
        this.a = i;
    }

    public final int a(int i) {
        bi7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final bi7 b() {
        ThreadLocal threadLocal = d;
        bi7 bi7Var = (bi7) threadLocal.get();
        if (bi7Var == null) {
            bi7Var = new bi7();
            threadLocal.set(bi7Var);
        }
        ci7 ci7Var = (ci7) this.b.a;
        int a = ci7Var.a(6);
        if (a != 0) {
            int i = a + ci7Var.a;
            int i2 = ci7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ci7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ci7Var.b;
            bi7Var.b = byteBuffer;
            if (byteBuffer != null) {
                bi7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                bi7Var.c = i4;
                bi7Var.d = bi7Var.b.getShort(i4);
                return bi7Var;
            }
            bi7Var.a = 0;
            bi7Var.c = 0;
            bi7Var.d = 0;
        }
        return bi7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        bi7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        bi7 b2 = b();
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
