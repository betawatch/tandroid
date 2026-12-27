// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yjf extends c4 {
    public static final Parcelable.Creator<yjf> CREATOR = new vjf((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public yjf(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yjf)) {
            return false;
        }
        yjf yjfVar = (yjf) obj;
        return this.a == yjfVar.a && this.b == yjfVar.b && this.c == yjfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        s4h.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        s4h.s(parcel, r);
    }
}
