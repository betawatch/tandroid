// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ybh extends qee {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ybh(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // qee
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!cch.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!cch.g) {
                    break;
                } else {
                    break;
                }
        }
        return cch.o(j, obj);
    }

    @Override // qee
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!cch.g) {
                    cch.j(obj, j, b);
                    break;
                } else {
                    cch.h(j, obj, b);
                    break;
                }
            default:
                if (!cch.g) {
                    cch.j(obj, j, b);
                    break;
                } else {
                    cch.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // qee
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

    @Override // qee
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

    @Override // qee
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!cch.g) {
                    cch.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    cch.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!cch.g) {
                    cch.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    cch.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // qee
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (cch.g) {
                    if (cch.n(j, obj) == 0) {
                    }
                } else if (cch.o(j, obj) == 0) {
                }
                break;
            default:
                if (cch.g) {
                    if (cch.n(j, obj) == 0) {
                    }
                } else if (cch.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // qee
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // qee
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
