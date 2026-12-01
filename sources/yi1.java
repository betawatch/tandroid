// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yi1 extends of0 {
    public lr5 i;
    public lr5 j;

    @Override // z20
    public final void d(ByteBuffer byteBuffer) {
        lr5 lr5Var = this.j;
        lr5Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer l = l(((limit - position) / this.b.d) * this.c.d);
        while (position < limit) {
            for (int i = 0; i < lr5Var.b; i++) {
                int u = (jhc.u(this.b.c) * lr5Var.b(i)) + position;
                int i2 = this.b.c;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 21) {
                                if (i2 != 22) {
                                    if (i2 != 268435456) {
                                        if (i2 != 1342177280) {
                                            if (i2 != 1610612736) {
                                                if (i2 != 1879048192) {
                                                    if (i2 != 1895825408) {
                                                        if (i2 != 1912602624) {
                                                            s5d.g(this.b.c, "Unexpected encoding: ");
                                                            return;
                                                        }
                                                    }
                                                }
                                                l.putDouble(byteBuffer.getDouble(u));
                                            }
                                        }
                                    }
                                }
                                l.putInt(byteBuffer.getInt(u));
                            }
                            ByteOrder order = byteBuffer.order();
                            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                            byte b = byteBuffer.get(order == byteOrder ? u : u + 2);
                            byte b2 = byteBuffer.get(u + 1);
                            if (byteBuffer.order() == byteOrder) {
                                u += 2;
                            }
                            int i3 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(u) << 8) & 65280)) >> 8;
                            x1f.h(((-16777216) & i3) == 0 || (i3 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                            x1f.f(l.remaining() >= 3);
                            l.put((byte) (l.order() == byteOrder ? (i3 & 16711680) >> 16 : i3 & nr7.d4)).put((byte) ((65280 & i3) >> 8)).put((byte) (l.order() == byteOrder ? i3 & nr7.d4 : (i3 & 16711680) >> 16));
                        }
                        l.putFloat(byteBuffer.getFloat(u));
                    } else {
                        l.put(byteBuffer.get(u));
                    }
                }
                l.putShort(byteBuffer.getShort(u));
            }
            position += this.b.d;
        }
        byteBuffer.position(limit);
        l.flip();
    }

    @Override // of0
    public final v20 h(v20 v20Var) {
        int i = v20Var.c;
        lr5 lr5Var = this.i;
        if (lr5Var == null) {
            return v20.e;
        }
        int i2 = v20Var.b;
        if (!jhc.N(i)) {
            throw new y20(v20Var);
        }
        int i3 = lr5Var.b;
        boolean z = i2 != i3;
        int i4 = 0;
        while (i4 < i3) {
            int b = lr5Var.b(i4);
            if (b >= i2) {
                throw new y20("Channel map (" + lr5Var + ") trying to access non-existent input channel.", v20Var);
            }
            z |= b != i4;
            i4++;
        }
        return z ? new v20(v20Var.a, i3, i) : v20.e;
    }

    @Override // of0
    public final void i() {
        this.j = this.i;
    }

    @Override // of0
    public final void k() {
        this.j = null;
        this.i = null;
    }
}
