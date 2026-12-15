// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vff extends ikc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vff(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ikc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!zff.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!zff.g) {
                    break;
                } else {
                    break;
                }
        }
        return zff.o(j, obj);
    }

    @Override // ikc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!zff.g) {
                    zff.j(obj, j, b);
                    break;
                } else {
                    zff.h(j, obj, b);
                    break;
                }
            default:
                if (!zff.g) {
                    zff.j(obj, j, b);
                    break;
                } else {
                    zff.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // ikc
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

    @Override // ikc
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

    @Override // ikc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!zff.g) {
                    zff.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    zff.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!zff.g) {
                    zff.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    zff.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ikc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (zff.g) {
                    if (zff.n(j, obj) == 0) {
                    }
                } else if (zff.o(j, obj) == 0) {
                }
                break;
            default:
                if (zff.g) {
                    if (zff.n(j, obj) == 0) {
                    }
                } else if (zff.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // ikc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // ikc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
