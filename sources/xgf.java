// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xgf extends dbf {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgf(t55 t55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = t55Var;
    }

    @Override // dbf
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nhf nhfVar = null;
        whg whgVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        nhfVar = queryLocalInterface instanceof nhf ? (nhf) queryLocalInterface : new kth(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    qsf.a(parcel);
                    vy6 vy6Var = new vy6(nhfVar);
                    HashMap hashMap = ((mc5) ((t55) obj).b).b;
                    if (((lc5) hashMap.get(vy6Var)) == null) {
                        hashMap.put(vy6Var, new lc5(vy6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                kc5 kc5Var = (kc5) obj;
                if (i == 1) {
                    ((sl2) kc5Var.b).Q();
                } else if (i == 2) {
                    ((sl2) kc5Var.b).Q();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        whgVar = queryLocalInterface2 instanceof whg ? (whg) queryLocalInterface2 : new whg(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    qsf.a(parcel);
                    oc5 oc5Var = (oc5) obj;
                    us4 us4Var = new us4(whgVar);
                    jq2 jq2Var = oc5Var.a;
                    gy2 gy2Var = oc5Var.b;
                    mc5 mc5Var = new mc5();
                    mc5Var.b = new HashMap();
                    mc5Var.c = new HashMap();
                    mc5Var.a = us4Var;
                    gy2Var.accept(mc5Var);
                    jq2Var.j((pga) jq2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    cx5 T = v68.T(parcel.readStrongBinder());
                    qsf.a(parcel);
                    ((u72) ((t55) obj).b).accept((Location) v68.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((o72) ((t55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    qsf.a(parcel);
                    dw5 dw5Var = (dw5) ((t55) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    dw5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((gp6) ((t55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((o72) ((t55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgf(t55 t55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = t55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgf(t55 t55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = t55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgf(t55 t55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = t55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgf(t55 t55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = t55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgf(t55 t55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = t55Var;
    }

    public xgf(kc5 kc5Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = kc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgf(oc5 oc5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = oc5Var;
    }
}
