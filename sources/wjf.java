// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wjf extends c4 {
    public static final Parcelable.Creator<wjf> CREATOR = new qdf(11);
    public final float a;
    public final int b;

    public wjf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.s(parcel, r);
    }
}
