// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yhi extends e4 implements ve9 {
    public static final Parcelable.Creator<yhi> CREATOR = new edi(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // ve9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.p(parcel, 2, this.b);
        c9i.m(parcel, 3, this.c);
        c9i.s(parcel, r);
    }
}
