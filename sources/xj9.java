// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class xj9 implements Parcelable {
    public static final Parcelable.Creator<xj9> CREATOR = new j17(18);
    public xo5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            xo5 xo5Var = this.a;
            if (xo5Var == null) {
                xo5Var = new wj9(this);
                this.a = xo5Var;
            }
            parcel.writeStrongBinder(xo5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
