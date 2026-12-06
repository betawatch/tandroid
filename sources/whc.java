// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class whc extends yhc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ whc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // yhc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (zhc.g) {
                    break;
                } else if (((byte) ((zhc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & yt7.d4)) != 0) {
                }
                break;
            default:
                if (zhc.g) {
                    break;
                } else if (((byte) ((zhc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & yt7.d4)) != 0) {
                }
                break;
        }
        return zhc.e(j, obj);
    }

    @Override // yhc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // yhc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // yhc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!zhc.g) {
                    zhc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    zhc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!zhc.g) {
                    zhc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    zhc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // yhc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!zhc.g) {
                    zhc.l(j, obj, b);
                    break;
                } else {
                    zhc.k(j, obj, b);
                    break;
                }
            default:
                if (!zhc.g) {
                    zhc.l(j, obj, b);
                    break;
                } else {
                    zhc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // yhc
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

    @Override // yhc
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

    @Override // yhc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
