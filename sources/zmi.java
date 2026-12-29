// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zmi extends z8f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zmi(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // z8f
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // z8f
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // z8f
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ani.g) {
                    ani.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ani.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ani.g) {
                    ani.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ani.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // z8f
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!ani.g) {
                    ani.d(obj, j, b);
                    break;
                } else {
                    ani.c(obj, j, b);
                    break;
                }
            default:
                if (!ani.g) {
                    ani.d(obj, j, b);
                    break;
                } else {
                    ani.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // z8f
    public final void v(Object obj, long j, double d) {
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
    public final void w(Object obj, long j, float f) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // z8f
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!ani.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!ani.g) {
                    break;
                } else {
                    break;
                }
        }
        return ani.k(obj, j);
    }
}
