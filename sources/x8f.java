// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x8f extends z8f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x8f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // z8f
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (a9f.g) {
                    break;
                } else if (((byte) ((a9f.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ex7.d4)) != 0) {
                }
                break;
            default:
                if (a9f.g) {
                    break;
                } else if (((byte) ((a9f.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ex7.d4)) != 0) {
                }
                break;
        }
        return a9f.e(j, obj);
    }

    @Override // z8f
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // z8f
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // z8f
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!a9f.g) {
                    a9f.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    a9f.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!a9f.g) {
                    a9f.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    a9f.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // z8f
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!a9f.g) {
                    a9f.l(j, obj, b);
                    break;
                } else {
                    a9f.k(j, obj, b);
                    break;
                }
            default:
                if (!a9f.g) {
                    a9f.l(j, obj, b);
                    break;
                } else {
                    a9f.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // z8f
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

    @Override // z8f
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

    @Override // z8f
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
