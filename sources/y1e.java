// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class y1e extends ved implements tqf {
    public static final /* synthetic */ int c = 0;
    public final oy b;

    public y1e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new cjd((Object) this, (byte) 5));
    }

    public final void U(re6 re6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            re6 re6Var2 = (re6) oyVar.c;
            if (re6Var2 != re6Var) {
                re6Var2.b = null;
                oyVar.c = re6Var;
            }
        }
    }

    @Override // ved
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) kwd.a(parcel, LocationResult.CREATOR);
            kwd.b(parcel);
            oyVar.j().a(new xid(locationResult, (byte) 5));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        kwd.b(parcel);
        oyVar.j().a(new amd(b));
        return true;
    }
}
