// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class vde {
    /* JADX WARN: Code restructure failed: missing block: B:45:0x005d, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0076, code lost:
    
        if (r8 == 1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zp9 a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() == 0) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        int b = b(asReadOnlyBuffer.position(), asReadOnlyBuffer) + 3;
        fle.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        boolean z = true;
        int i2 = b;
        while (b < asReadOnlyBuffer.limit()) {
            if (!z) {
                int b2 = b(b, asReadOnlyBuffer);
                if (b2 == asReadOnlyBuffer.limit()) {
                    break;
                }
                i2 = b2 + 3;
                b = i2;
                z = true;
            } else {
                while (true) {
                    if (b <= asReadOnlyBuffer.limit() - 4) {
                        int i3 = asReadOnlyBuffer.getInt(b);
                        int i4 = i3 & (-256);
                        if (i4 == 0 || i4 == 256) {
                            break;
                        }
                        int i5 = 16777215 & i3;
                        if (i5 == 0 || i5 == 1) {
                            break;
                        }
                        b = (65535 & i3) == 0 ? b + 2 : (i3 & v28.d4) == 0 ? b + 3 : b + 4;
                    } else {
                        if (b == asReadOnlyBuffer.limit() - 3) {
                            short s = asReadOnlyBuffer.getShort(b);
                            byte b3 = asReadOnlyBuffer.get(b + 2);
                            if (s == 0) {
                                if (b3 != 0) {
                                }
                            }
                        }
                        b = asReadOnlyBuffer.limit();
                    }
                }
                ByteBuffer duplicate = asReadOnlyBuffer.duplicate();
                duplicate.position(i2);
                duplicate.limit((b - i2) + i2);
                ByteBuffer slice = duplicate.slice();
                slice.getClass();
                int i6 = i + 1;
                int b4 = r06.b(objArr.length, i6);
                if (b4 > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b4);
                }
                objArr[i] = slice;
                z = false;
                i = i6;
            }
        }
        return x06.o(i, objArr);
    }

    public static int b(int i, ByteBuffer byteBuffer) {
        while (true) {
            if (i > byteBuffer.limit() - 4) {
                if (i <= byteBuffer.limit() - 3) {
                    tjf.p("Invalid NAL units", byteBuffer.getShort(i) == 0);
                    byte b = byteBuffer.get(i + 2);
                    if (b != 1) {
                        tjf.p("Invalid NAL units", b == 0);
                    }
                } else {
                    while (i < byteBuffer.limit()) {
                        tjf.p("Invalid NAL units", byteBuffer.get(i) == 0);
                        i++;
                    }
                }
                return byteBuffer.limit();
            }
            int i2 = byteBuffer.getInt(i);
            int i3 = i2 & (-256);
            if (i3 == 256) {
                break;
            }
            tjf.p("Invalid Nal units", i3 == 0);
            int i4 = i2 & v28.d4;
            if (i4 == 1) {
                return i + 1;
            }
            if (i4 == 0) {
                r1 = true;
            }
            tjf.p("Invalid Nal units", r1);
            i++;
        }
        return i;
    }
}
