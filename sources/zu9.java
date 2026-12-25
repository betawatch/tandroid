// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class zu9 implements Parcelable {
    public static final Parcelable.Creator<zu9> CREATOR = new ha7(18);
    public jx5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            jx5 jx5Var = this.a;
            if (jx5Var == null) {
                jx5Var = new yu9(this);
                this.a = jx5Var;
            }
            parcel.writeStrongBinder(jx5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
