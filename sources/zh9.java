// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zh9 extends c4 {
    public static final Parcelable.Creator<zh9> CREATOR = new e37((byte) 17);
    public final Bundle a;
    public ot b;

    public zh9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.b(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
