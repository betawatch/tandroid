// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class z23 extends c4 {
    public static final Parcelable.Creator<z23> CREATOR = new e41((byte) 12);
    public final String a;
    public final Bundle b;

    public z23(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.b(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
