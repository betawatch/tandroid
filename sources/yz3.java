// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final zfa b;
    public volatile byte c = 0;

    public yz3(zfa zfaVar, int i) {
        this.b = zfaVar;
        this.a = i;
    }

    public final int a(int i) {
        uk7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final uk7 b() {
        ThreadLocal threadLocal = d;
        uk7 uk7Var = (uk7) threadLocal.get();
        if (uk7Var == null) {
            uk7Var = new uk7();
            threadLocal.set(uk7Var);
        }
        vk7 vk7Var = (vk7) this.b.a;
        int a = vk7Var.a(6);
        if (a != 0) {
            int i = a + vk7Var.a;
            int i2 = vk7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = vk7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = vk7Var.b;
            uk7Var.b = byteBuffer;
            if (byteBuffer != null) {
                uk7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                uk7Var.c = i4;
                uk7Var.d = uk7Var.b.getShort(i4);
                return uk7Var;
            }
            uk7Var.a = 0;
            uk7Var.c = 0;
            uk7Var.d = 0;
        }
        return uk7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        uk7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        uk7 b2 = b();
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
