// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xag extends h5g {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public xag(nk4 nk4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = nk4Var;
    }

    @Override // h5g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nbg nbgVar = null;
        ybh ybhVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        nbgVar = queryLocalInterface instanceof nbg ? (nbg) queryLocalInterface : new lni(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    smg.a(parcel);
                    et6 et6Var = new et6(nbgVar);
                    HashMap hashMap = ((k85) ((t15) obj).b).b;
                    if (((j85) hashMap.get(et6Var)) == null) {
                        hashMap.put(et6Var, new j85(et6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                nk4 nk4Var = (nk4) obj;
                if (i == 1) {
                    ((c57) nk4Var.a).v();
                } else if (i == 2) {
                    ((c57) nk4Var.a).v();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        ybhVar = queryLocalInterface2 instanceof ybh ? (ybh) queryLocalInterface2 : new ybh(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    smg.a(parcel);
                    m85 m85Var = (m85) obj;
                    kf4 kf4Var = new kf4(ybhVar);
                    vn2 vn2Var = m85Var.a;
                    pv2 pv2Var = m85Var.b;
                    k85 k85Var = new k85();
                    k85Var.b = new HashMap();
                    k85Var.c = new HashMap();
                    k85Var.a = kf4Var;
                    pv2Var.accept(k85Var);
                    vn2Var.n((p8a) vn2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    pr5 T = u08.T(parcel.readStrongBinder());
                    smg.a(parcel);
                    ((v52) ((t15) obj).b).accept((Location) u08.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((p52) ((t15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    smg.a(parcel);
                    qq5 qq5Var = (qq5) ((t15) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    qq5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((vj6) ((t15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((p52) ((t15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(t15 t15Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = t15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(t15 t15Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = t15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(t15 t15Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = t15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(t15 t15Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = t15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(t15 t15Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = t15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(t15 t15Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = t15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(m85 m85Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = m85Var;
    }
}
