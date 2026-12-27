// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class vu9 implements Parcelable {
    public static final Parcelable.Creator<vu9> CREATOR = new aa7(18);
    public cx5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            cx5 cx5Var = this.a;
            if (cx5Var == null) {
                cx5Var = new uu9(this);
                this.a = cx5Var;
            }
            parcel.writeStrongBinder(cx5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
