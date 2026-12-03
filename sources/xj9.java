// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class xj9 implements Parcelable {
    public static final Parcelable.Creator<xj9> CREATOR = new k17(18);
    public yo5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            yo5 yo5Var = this.a;
            if (yo5Var == null) {
                yo5Var = new wj9(this);
                this.a = yo5Var;
            }
            parcel.writeStrongBinder(yo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
