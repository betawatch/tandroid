// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class whd extends gcd {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public whd(kt4 kt4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = kt4Var;
    }

    @Override // gcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nid nidVar = null;
        dje djeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        nidVar = queryLocalInterface instanceof nid ? (nid) queryLocalInterface : new uuf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    wtd.a(parcel);
                    tp6 tp6Var = new tp6(nidVar);
                    HashMap hashMap = ((w45) ((d45) obj).b).b;
                    if (((v45) hashMap.get(tp6Var)) == null) {
                        hashMap.put(tp6Var, new v45(tp6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                kt4 kt4Var = (kt4) obj;
                if (i == 1) {
                    ((fj2) kt4Var.b).v();
                } else if (i == 2) {
                    ((fj2) kt4Var.b).v();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        djeVar = queryLocalInterface2 instanceof dje ? (dje) queryLocalInterface2 : new dje(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    wtd.a(parcel);
                    y45 y45Var = (y45) obj;
                    et4 et4Var = new et4(djeVar);
                    vn2 vn2Var = y45Var.a;
                    pv2 pv2Var = y45Var.b;
                    w45 w45Var = new w45();
                    w45Var.b = new HashMap();
                    w45Var.c = new HashMap();
                    w45Var.a = et4Var;
                    pv2Var.accept(w45Var);
                    vn2Var.m((ku) vn2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    jp5 T = px7.T(parcel.readStrongBinder());
                    wtd.a(parcel);
                    ((b62) ((d45) obj).b).accept((Location) px7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((w52) ((d45) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    wtd.a(parcel);
                    ko5 ko5Var = (ko5) ((d45) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    ko5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((ug6) ((d45) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((w52) ((d45) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(d45 d45Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = d45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(d45 d45Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = d45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(d45 d45Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = d45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(d45 d45Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = d45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(d45 d45Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = d45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(d45 d45Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = d45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whd(y45 y45Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = y45Var;
    }
}
