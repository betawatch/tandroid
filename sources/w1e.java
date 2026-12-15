// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class w1e extends ted implements rqf {
    public static final /* synthetic */ int c = 0;
    public final oy b;

    public w1e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new ajd((Object) this, (byte) 5));
    }

    public final void U(qe6 qe6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            qe6 qe6Var2 = (qe6) oyVar.c;
            if (qe6Var2 != qe6Var) {
                qe6Var2.b = null;
                oyVar.c = qe6Var;
            }
        }
    }

    @Override // ted
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) iwd.a(parcel, LocationResult.CREATOR);
            iwd.b(parcel);
            oyVar.j().a(new vid(locationResult, (byte) 5));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        iwd.b(parcel);
        oyVar.j().a(new yld(b));
        return true;
    }
}
