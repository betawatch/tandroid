// default package

import android.os.Parcel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class vsh extends h5g implements byh {
    public vsh() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // h5g
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        ubh ubhVar = (ubh) rmg.a(parcel, ubh.CREATOR);
        rmg.b(parcel);
        t(ubhVar);
        return true;
    }
}
