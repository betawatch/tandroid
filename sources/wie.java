// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class wie extends enc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wie(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // enc
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // enc
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!yie.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!yie.h) {
                    break;
                } else {
                    break;
                }
        }
        return yie.n(j, obj);
    }

    @Override // enc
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

    @Override // enc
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

    @Override // enc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!yie.h) {
                    yie.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    yie.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!yie.h) {
                    yie.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    yie.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // enc
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (yie.h) {
                    if (yie.m(j, obj) == 0) {
                    }
                } else if (yie.n(j, obj) == 0) {
                }
                break;
            default:
                if (yie.h) {
                    if (yie.m(j, obj) == 0) {
                    }
                } else if (yie.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // enc
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
