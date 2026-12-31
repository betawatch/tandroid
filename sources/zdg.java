// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zdg extends e4 {
    public static final Parcelable.Creator<zdg> CREATOR = new a17((byte) 24);
    public final ArrayList a;

    public zdg(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.p(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
