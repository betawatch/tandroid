// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class yjd extends c4 {
    public static final Parcelable.Creator<yjd> CREATOR = new vjd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public yjd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yjd)) {
            return false;
        }
        yjd yjdVar = (yjd) obj;
        return this.a == yjdVar.a && this.b == yjdVar.b && this.c == yjdVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        y3f.s(parcel, r);
    }
}
