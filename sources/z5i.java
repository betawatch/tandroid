// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z5i extends z8f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z5i(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // z8f
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!d6i.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!d6i.g) {
                    break;
                } else {
                    break;
                }
        }
        return d6i.o(j, obj);
    }

    @Override // z8f
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!d6i.g) {
                    d6i.j(obj, j, b);
                    break;
                } else {
                    d6i.h(j, obj, b);
                    break;
                }
            default:
                if (!d6i.g) {
                    d6i.j(obj, j, b);
                    break;
                } else {
                    d6i.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // z8f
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

    @Override // z8f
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

    @Override // z8f
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!d6i.g) {
                    d6i.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    d6i.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!d6i.g) {
                    d6i.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    d6i.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // z8f
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (d6i.g) {
                    if (d6i.n(j, obj) == 0) {
                    }
                } else if (d6i.o(j, obj) == 0) {
                }
                break;
            default:
                if (d6i.g) {
                    if (d6i.n(j, obj) == 0) {
                    }
                } else if (d6i.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // z8f
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // z8f
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
