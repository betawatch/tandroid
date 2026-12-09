// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wed extends c4 implements em9 {
    public static final Parcelable.Creator<wed> CREATOR = new xed((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public wed(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // em9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.k(parcel, 3, this.c, i);
        r7f.s(parcel, r);
    }
}
