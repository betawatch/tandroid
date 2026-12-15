// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xff extends kkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xff(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // kkc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!bgf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!bgf.g) {
                    break;
                } else {
                    break;
                }
        }
        return bgf.o(j, obj);
    }

    @Override // kkc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!bgf.g) {
                    bgf.j(obj, j, b);
                    break;
                } else {
                    bgf.h(j, obj, b);
                    break;
                }
            default:
                if (!bgf.g) {
                    bgf.j(obj, j, b);
                    break;
                } else {
                    bgf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // kkc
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

    @Override // kkc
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

    @Override // kkc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!bgf.g) {
                    bgf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bgf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!bgf.g) {
                    bgf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bgf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // kkc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (bgf.g) {
                    if (bgf.n(j, obj) == 0) {
                    }
                } else if (bgf.o(j, obj) == 0) {
                }
                break;
            default:
                if (bgf.g) {
                    if (bgf.n(j, obj) == 0) {
                    }
                } else if (bgf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // kkc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // kkc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
