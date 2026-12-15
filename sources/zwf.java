// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zwf extends mkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zwf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // mkc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // mkc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // mkc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!axf.g) {
                    axf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    axf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!axf.g) {
                    axf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    axf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // mkc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!axf.g) {
                    axf.d(obj, j, b);
                    break;
                } else {
                    axf.c(obj, j, b);
                    break;
                }
            default:
                if (!axf.g) {
                    axf.d(obj, j, b);
                    break;
                } else {
                    axf.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // mkc
    public final void v(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // mkc
    public final void w(Object obj, long j, float f) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // mkc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!axf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!axf.g) {
                    break;
                } else {
                    break;
                }
        }
        return axf.k(obj, j);
    }
}
