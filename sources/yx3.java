// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yx3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final hba b;
    public volatile byte c = 0;

    public yx3(hba hbaVar, int i) {
        this.b = hbaVar;
        this.a = i;
    }

    public final int a(int i) {
        fh7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final fh7 b() {
        ThreadLocal threadLocal = d;
        fh7 fh7Var = (fh7) threadLocal.get();
        if (fh7Var == null) {
            fh7Var = new fh7();
            threadLocal.set(fh7Var);
        }
        gh7 gh7Var = (gh7) this.b.a;
        int a = gh7Var.a(6);
        if (a != 0) {
            int i = a + gh7Var.a;
            int i2 = gh7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = gh7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = gh7Var.b;
            fh7Var.b = byteBuffer;
            if (byteBuffer != null) {
                fh7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                fh7Var.c = i4;
                fh7Var.d = fh7Var.b.getShort(i4);
                return fh7Var;
            }
            fh7Var.a = 0;
            fh7Var.c = 0;
            fh7Var.d = 0;
        }
        return fh7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        fh7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        fh7 b2 = b();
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
