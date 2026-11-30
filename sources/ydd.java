// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ydd extends a15 {
    @Override // hg0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        return queryLocalInterface instanceof xcd ? (xcd) queryLocalInterface : new xcd(iBinder);
    }

    @Override // hg0
    public final int i() {
        return 12600000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.icing.LIGHTWEIGHT_INDEX_SERVICE";
    }

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
