// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xp7 extends c4 {
    public static final Parcelable.Creator<xp7> CREATOR = new cpf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public xp7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.l(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
