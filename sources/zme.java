// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zme extends edc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zme(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // edc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // edc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // edc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!nne.g) {
                    nne.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nne.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!nne.g) {
                    nne.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nne.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // edc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!nne.g) {
                    nne.d(obj, j, b);
                    break;
                } else {
                    nne.c(obj, j, b);
                    break;
                }
            default:
                if (!nne.g) {
                    nne.d(obj, j, b);
                    break;
                } else {
                    nne.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // edc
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

    @Override // edc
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

    @Override // edc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!nne.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!nne.g) {
                    break;
                } else {
                    break;
                }
        }
        return nne.k(obj, j);
    }
}
