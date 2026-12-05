// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wre extends rhc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wre(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // rhc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // rhc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // rhc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!kse.g) {
                    kse.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    kse.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!kse.g) {
                    kse.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    kse.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // rhc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!kse.g) {
                    kse.d(obj, j, b);
                    break;
                } else {
                    kse.c(obj, j, b);
                    break;
                }
            default:
                if (!kse.g) {
                    kse.d(obj, j, b);
                    break;
                } else {
                    kse.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // rhc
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

    @Override // rhc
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

    @Override // rhc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!kse.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!kse.g) {
                    break;
                } else {
                    break;
                }
        }
        return kse.k(obj, j);
    }
}
