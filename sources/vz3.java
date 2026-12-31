// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final sca b;
    public volatile byte c = 0;

    public vz3(sca scaVar, int i) {
        this.b = scaVar;
        this.a = i;
    }

    public final int a(int i) {
        lj7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final lj7 b() {
        ThreadLocal threadLocal = d;
        lj7 lj7Var = (lj7) threadLocal.get();
        if (lj7Var == null) {
            lj7Var = new lj7();
            threadLocal.set(lj7Var);
        }
        mj7 mj7Var = (mj7) this.b.b;
        int a = mj7Var.a(6);
        if (a != 0) {
            int i = a + mj7Var.a;
            int i2 = mj7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = mj7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = mj7Var.b;
            lj7Var.b = byteBuffer;
            if (byteBuffer != null) {
                lj7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                lj7Var.c = i4;
                lj7Var.d = lj7Var.b.getShort(i4);
                return lj7Var;
            }
            lj7Var.a = 0;
            lj7Var.c = 0;
            lj7Var.d = 0;
        }
        return lj7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        lj7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        lj7 b2 = b();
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
