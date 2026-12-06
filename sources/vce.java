// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class vce extends yhc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vce(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // yhc
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // yhc
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!xce.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!xce.h) {
                    break;
                } else {
                    break;
                }
        }
        return xce.n(j, obj);
    }

    @Override // yhc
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

    @Override // yhc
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

    @Override // yhc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!xce.h) {
                    xce.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    xce.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!xce.h) {
                    xce.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    xce.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // yhc
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (xce.h) {
                    if (xce.m(j, obj) == 0) {
                    }
                } else if (xce.n(j, obj) == 0) {
                }
                break;
            default:
                if (xce.h) {
                    if (xce.m(j, obj) == 0) {
                    }
                } else if (xce.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // yhc
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
