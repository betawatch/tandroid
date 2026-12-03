// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class wj9 implements Parcelable {
    public static final Parcelable.Creator<wj9> CREATOR = new i17(18);
    public wo5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            wo5 wo5Var = this.a;
            if (wo5Var == null) {
                wo5Var = new vj9(this);
                this.a = wo5Var;
            }
            parcel.writeStrongBinder(wo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
