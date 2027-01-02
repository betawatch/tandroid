// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class xch extends chf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xch(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // chf
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // chf
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!zch.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!zch.h) {
                    break;
                } else {
                    break;
                }
        }
        return zch.n(j, obj);
    }

    @Override // chf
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

    @Override // chf
    public final void n(Object obj, long j, float f) {
        byte b = this.b;
        int floatToIntBits = Float.floatToIntBits(f);
        switch (b) {
            case 0:
                this.a.putInt(obj, j, floatToIntBits);
                break;
            default:
                this.a.putInt(obj, j, floatToIntBits);
                break;
        }
    }

    @Override // chf
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!zch.h) {
                    zch.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    zch.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!zch.h) {
                    zch.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    zch.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // chf
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (zch.h) {
                    if (zch.m(j, obj) == 0) {
                    }
                } else if (zch.n(j, obj) == 0) {
                }
                break;
            default:
                if (zch.h) {
                    if (zch.m(j, obj) == 0) {
                    }
                } else if (zch.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // chf
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
