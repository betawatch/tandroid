// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x0e extends c4 {
    public static final Parcelable.Creator<x0e> CREATOR = new u0e((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public x0e(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0e)) {
            return false;
        }
        x0e x0eVar = (x0e) obj;
        return this.a == x0eVar.a && this.b == x0eVar.b && this.c == x0eVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        nlf.s(parcel, r);
    }
}
