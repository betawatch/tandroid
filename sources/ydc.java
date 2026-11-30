// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ydc extends aec {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ydc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // aec
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (bec.g) {
                    break;
                } else if (((byte) ((bec.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & lq7.d4)) != 0) {
                }
                break;
            default:
                if (bec.g) {
                    break;
                } else if (((byte) ((bec.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & lq7.d4)) != 0) {
                }
                break;
        }
        return bec.e(j, obj);
    }

    @Override // aec
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // aec
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // aec
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!bec.g) {
                    bec.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bec.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!bec.g) {
                    bec.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bec.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // aec
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!bec.g) {
                    bec.l(j, obj, b);
                    break;
                } else {
                    bec.k(j, obj, b);
                    break;
                }
            default:
                if (!bec.g) {
                    bec.l(j, obj, b);
                    break;
                } else {
                    bec.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // aec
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

    @Override // aec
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

    @Override // aec
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
