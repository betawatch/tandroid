// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xic {
    public static final xic d = new xic(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = xec.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public xic(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xic) {
            xic xicVar = (xic) obj;
            if (this.a == xicVar.a && this.b == xicVar.b && this.c == xicVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((ep7.t3 + this.a) * 31) + this.b) * 31);
    }

    public xic(int i, int i2) {
        this(1.0f, i, i2);
    }
}
