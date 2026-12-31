// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w29 extends e4 {
    public static final Parcelable.Creator<w29> CREATOR = new pig((byte) 28);
    public final z29 a;
    public final b71 b;

    public w29(String str, int i) {
        z6i.h(str);
        try {
            this.a = z29.a(str);
            try {
                this.b = b71.a(i);
            } catch (a71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (y29 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w29)) {
            return false;
        }
        w29 w29Var = (w29) obj;
        return this.a.equals(w29Var.a) && this.b.equals(w29Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return c50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        this.a.getClass();
        o8i.l(parcel, 2, "public-key");
        o8i.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        o8i.s(parcel, r);
    }
}
