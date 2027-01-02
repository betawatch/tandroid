// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zmg extends e4 {
    public static final Parcelable.Creator<zmg> CREATOR = new wmg((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public zmg(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zmg)) {
            return false;
        }
        zmg zmgVar = (zmg) obj;
        return this.a == zmgVar.a && this.b == zmgVar.b && this.c == zmgVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        c9i.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        c9i.s(parcel, r);
    }
}
