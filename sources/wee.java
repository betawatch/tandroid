// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wee extends xrd implements n3g {
    public static final /* synthetic */ int c = 0;
    public final tz b;

    public wee(tz tzVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = tzVar;
    }

    public final void T() {
        this.b.k().a(new jxd((Object) this, (byte) 4));
    }

    public final void U(gl6 gl6Var) {
        tz tzVar = this.b;
        synchronized (tzVar) {
            gl6 gl6Var2 = (gl6) tzVar.c;
            if (gl6Var2 != gl6Var) {
                gl6Var2.b = null;
                tzVar.c = gl6Var;
            }
        }
    }

    @Override // xrd
    public final boolean e(Parcel parcel, int i) {
        byte b = 0;
        tz tzVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) i9e.a(parcel, LocationResult.CREATOR);
            i9e.b(parcel);
            tzVar.k().a(new hee(locationResult, b));
            return true;
        }
        byte b2 = 2;
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        i9e.b(parcel);
        tzVar.k().a(new kod(b2));
        return true;
    }
}
