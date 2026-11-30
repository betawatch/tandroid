// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class wg9 implements Parcelable {
    public static final Parcelable.Creator<wg9> CREATOR = new qy6(18);
    public bm5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            bm5 bm5Var = this.a;
            if (bm5Var == null) {
                bm5Var = new vg9(this);
                this.a = bm5Var;
            }
            parcel.writeStrongBinder(bm5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
