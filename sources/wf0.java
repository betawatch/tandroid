// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new ytd(20);
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean h;
    public String n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        i7f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        i7f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        i7f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        i7f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        i7f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        i7f.l(parcel, 9, this.n);
        i7f.s(parcel, r);
    }
}
