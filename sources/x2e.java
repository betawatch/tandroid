// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class x2e extends nqd implements i8e {
    public static i8e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        return queryLocalInterface instanceof i8e ? (i8e) queryLocalInterface : new pwd(iBinder);
    }
}
