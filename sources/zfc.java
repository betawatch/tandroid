// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zfc extends bgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zfc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // bgc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (cgc.g) {
                    break;
                } else if (((byte) ((cgc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ds7.d4)) != 0) {
                }
                break;
            default:
                if (cgc.g) {
                    break;
                } else if (((byte) ((cgc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ds7.d4)) != 0) {
                }
                break;
        }
        return cgc.e(j, obj);
    }

    @Override // bgc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // bgc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // bgc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!cgc.g) {
                    cgc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    cgc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!cgc.g) {
                    cgc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    cgc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // bgc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!cgc.g) {
                    cgc.l(j, obj, b);
                    break;
                } else {
                    cgc.k(j, obj, b);
                    break;
                }
            default:
                if (!cgc.g) {
                    cgc.l(j, obj, b);
                    break;
                } else {
                    cgc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // bgc
    public final void f(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // bgc
    public final void g(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // bgc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
