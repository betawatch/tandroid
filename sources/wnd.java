// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wnd extends hid {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public wnd(pr4 pr4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = pr4Var;
    }

    @Override // hid
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nod nodVar = null;
        epe epeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        nodVar = queryLocalInterface instanceof nod ? (nod) queryLocalInterface : new t0g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    xzd.a(parcel);
                    at6 at6Var = new at6(nodVar);
                    HashMap hashMap = ((d75) ((c45) obj).b).b;
                    if (((c75) hashMap.get(at6Var)) == null) {
                        hashMap.put(at6Var, new c75(at6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                pr4 pr4Var = (pr4) obj;
                if (i == 1) {
                    ((a57) pr4Var.b).t();
                } else if (i == 2) {
                    ((a57) pr4Var.b).t();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        epeVar = queryLocalInterface2 instanceof epe ? (epe) queryLocalInterface2 : new epe(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    xzd.a(parcel);
                    f75 f75Var = (f75) obj;
                    xq4 xq4Var = new xq4(epeVar);
                    ko2 ko2Var = f75Var.a;
                    dw2 dw2Var = f75Var.b;
                    d75 d75Var = new d75();
                    d75Var.b = new HashMap();
                    d75Var.c = new HashMap();
                    d75Var.a = xq4Var;
                    dw2Var.accept(d75Var);
                    ko2Var.n((k9a) ko2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    xr5 T = o08.T(parcel.readStrongBinder());
                    xzd.a(parcel);
                    ((w52) ((c45) obj).b).accept((Location) o08.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((q52) ((c45) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    xzd.a(parcel);
                    yq5 yq5Var = (yq5) ((c45) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    yq5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((lj6) ((c45) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((q52) ((c45) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(c45 c45Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = c45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(c45 c45Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = c45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(c45 c45Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = c45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(c45 c45Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = c45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(c45 c45Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = c45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(c45 c45Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = c45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(f75 f75Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = f75Var;
    }
}
