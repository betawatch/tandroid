// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zdg extends e4 {
    public static final Parcelable.Creator<zdg> CREATOR = new ty6((byte) 25);
    public final String a;

    public zdg(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.s(parcel, r);
    }
}
