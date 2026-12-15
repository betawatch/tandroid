// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zjc extends bkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zjc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // bkc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ckc.g) {
                    break;
                } else if (((byte) ((ckc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ov7.d4)) != 0) {
                }
                break;
            default:
                if (ckc.g) {
                    break;
                } else if (((byte) ((ckc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ov7.d4)) != 0) {
                }
                break;
        }
        return ckc.e(j, obj);
    }

    @Override // bkc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // bkc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // bkc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ckc.g) {
                    ckc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ckc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ckc.g) {
                    ckc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ckc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // bkc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ckc.g) {
                    ckc.l(j, obj, b);
                    break;
                } else {
                    ckc.k(j, obj, b);
                    break;
                }
            default:
                if (!ckc.g) {
                    ckc.l(j, obj, b);
                    break;
                } else {
                    ckc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // bkc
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

    @Override // bkc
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

    @Override // bkc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
