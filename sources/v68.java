// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class v68 extends c4 {
    public static final Parcelable.Creator<v68> CREATOR = new egd((byte) 9);
    public boolean a;
    public boolean b;
    public ce1 c;
    public boolean d;
    public upa e;
    public ArrayList f;
    public d88 h;
    public k8c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        boolean z = this.a;
        w4f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        w4f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        w4f.k(parcel, 5, this.e, i);
        w4f.h(parcel, 6, this.f);
        w4f.k(parcel, 7, this.h, i);
        w4f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        w4f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        w4f.l(parcel, 10, this.s);
        w4f.b(parcel, 11, this.w);
        w4f.s(parcel, r);
    }
}
