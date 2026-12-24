// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class zv9 implements Parcelable {
    public static final Parcelable.Creator<zv9> CREATOR = new wa7(18);
    public nx5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            nx5 nx5Var = this.a;
            if (nx5Var == null) {
                nx5Var = new yv9(this);
                this.a = nx5Var;
            }
            parcel.writeStrongBinder(nx5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
