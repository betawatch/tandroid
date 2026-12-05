// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class x45 extends c4 {
    public static final Parcelable.Creator<x45> CREATOR = new u17((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public x45(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.b(parcel, 3, this.c);
        q6f.s(parcel, r);
    }
}
