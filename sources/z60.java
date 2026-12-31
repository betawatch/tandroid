// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z60 extends a70 {
    public static final Parcelable.Creator<z60> CREATOR = new avh((byte) 25);
    public final w54 a;
    public final String b;
    public final int c;

    public z60(int i, int i2, String str) {
        try {
            this.a = w54.a(i);
            this.b = str;
            this.c = i2;
        } catch (v54 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z60)) {
            return false;
        }
        z60 z60Var = (z60) obj;
        return t5i.a(this.a, z60Var.a) && t5i.a(this.b, z60Var.b) && t5i.a(Integer.valueOf(this.c), Integer.valueOf(z60Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        qqf qqfVar = new qqf(getClass().getSimpleName(), (byte) 12);
        String valueOf = String.valueOf((int) this.a.a);
        gqg gqgVar = new gqg((byte) 11);
        ((qqf) qqfVar.d).d = gqgVar;
        qqfVar.d = gqgVar;
        gqgVar.c = valueOf;
        gqgVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            qqfVar.f(str, "errorMessage");
        }
        return qqfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        byte b = this.a.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(b);
        o8i.l(parcel, 3, this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
