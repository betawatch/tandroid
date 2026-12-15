// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xlf extends c4 {
    public static final Parcelable.Creator<xlf> CREATOR = new wff((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public xlf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        q9f.l(parcel, 3, this.c);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q9f.s(parcel, r);
    }
}
