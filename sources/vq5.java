// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vq5 extends c4 {
    public static final Parcelable.Creator<vq5> CREATOR = new q7e(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public vq5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.c(parcel, 3, this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
