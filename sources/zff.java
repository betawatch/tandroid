// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zff extends mkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zff(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // mkc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!dgf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!dgf.g) {
                    break;
                } else {
                    break;
                }
        }
        return dgf.o(j, obj);
    }

    @Override // mkc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!dgf.g) {
                    dgf.j(obj, j, b);
                    break;
                } else {
                    dgf.h(j, obj, b);
                    break;
                }
            default:
                if (!dgf.g) {
                    dgf.j(obj, j, b);
                    break;
                } else {
                    dgf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // mkc
    public final void m(Object obj, long j, double d) {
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
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // mkc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!dgf.g) {
                    dgf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    dgf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!dgf.g) {
                    dgf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    dgf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // mkc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (dgf.g) {
                    if (dgf.n(j, obj) == 0) {
                    }
                } else if (dgf.o(j, obj) == 0) {
                }
                break;
            default:
                if (dgf.g) {
                    if (dgf.n(j, obj) == 0) {
                    }
                } else if (dgf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // mkc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // mkc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
