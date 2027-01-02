// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xuh extends e4 {
    public static final Parcelable.Creator<xuh> CREATOR = new tuh(13);
    public final String a;
    public final String b;
    public final String c;

    public xuh(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return b50.k(dja.n("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.l(parcel, 2, this.b);
        c9i.l(parcel, 3, this.c);
        c9i.s(parcel, r);
    }
}
