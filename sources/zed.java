// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zed extends j8d {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public zed(h22 h22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = h22Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j8d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        byte b2 = 6;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                h22 h22Var = (h22) obj;
                if (i == 1) {
                    eu7 eu7Var = new eu7(h22Var);
                    parcel2.writeNoException();
                    ppd.d(parcel2, eu7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    ppd.b(parcel);
                    h22Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
            case 1:
                oca ocaVar = (oca) obj;
                switch (i) {
                    case 1:
                        eu7 eu7Var2 = new eu7(ocaVar);
                        parcel2.writeNoException();
                        ppd.d(parcel2, eu7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) ppd.a(parcel, Bundle.CREATOR);
                        ppd.b(parcel);
                        ((od1) ocaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) ppd.a(parcel, Bundle.CREATOR);
                        ppd.b(parcel);
                        ((od1) ocaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = ppd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        ppd.b(parcel);
                        od1 od1Var = (od1) ocaVar;
                        nhd nhdVar = od1Var.e;
                        if (nhdVar != null) {
                            try {
                                chd chdVar = (chd) nhdVar;
                                Parcel R = chdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                chdVar.V(R, 6);
                            } catch (RemoteException e) {
                                od1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", nhd.class.getSimpleName());
                            }
                            od1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        od1 od1Var2 = (od1) ocaVar;
                        r0f.e("Must be called from the main thread.");
                        kd9 kd9Var = od1Var2.j;
                        long g = kd9Var == null ? 0L : kd9Var.g() - od1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) ppd.a(parcel, Bundle.CREATOR);
                        ppd.b(parcel);
                        ((od1) ocaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) ppd.a(parcel, Bundle.CREATOR);
                        ppd.b(parcel);
                        ((od1) ocaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) ppd.a(parcel, Bundle.CREATOR);
                        ppd.b(parcel);
                        od1 od1Var3 = (od1) ocaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(od1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = od1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                od1Var3.k = b3;
                                od1.m.b("update to device (%s) with name %s", b3, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = od1Var3.k) != null) {
                                    ppf ppfVar = od1Var3.h;
                                    if (ppfVar != null) {
                                        rg6 rg6Var = ppf.v;
                                        Log.i(rg6Var.a, rg6Var.d("update Cast device to %s", castDevice));
                                        ppfVar.o = castDevice;
                                        ppfVar.b();
                                    }
                                    Iterator it = new HashSet(od1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((zqf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                mgd mgdVar = (mgd) obj;
                nd1 nd1Var = mgdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    ppd.b(parcel);
                    dn5 f = new od1(mgdVar.a, mgdVar.b, readString, mgdVar.d, mgdVar.e, new ppf(mgdVar.a, nd1Var, mgdVar.e)).f();
                    parcel2.writeNoException();
                    ppd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = nd1Var.e;
                    parcel2.writeNoException();
                    int i4 = ppd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = mgdVar.b;
                    parcel2.writeNoException();
                    parcel2.writeString(str2);
                    break;
                } else if (i == 4) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
            case 3:
                if (i == 1) {
                    long readLong = parcel.readLong();
                    long readLong2 = parcel.readLong();
                    ppd.b(parcel);
                    ((f8e) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
            default:
                od1 od1Var4 = (od1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    ppd.b(parcel);
                    god godVar = od1Var4.i;
                    if (godVar != null && godVar.G == 2) {
                        tnb b4 = unb.b();
                        b4.a = new nld(godVar, readString2, readString3, objArr == true ? 1 : 0);
                        b4.d = (char) 8407;
                        godVar.e(1, b4.a()).addOnCompleteListener(new a8e(this, b2));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    k46 k46Var = (k46) ppd.a(parcel, k46.CREATOR);
                    ppd.b(parcel);
                    god godVar2 = od1Var4.i;
                    if (godVar2 != null && godVar2.G == 2) {
                        tnb b5 = unb.b();
                        b5.a = new er9((Object) godVar2, (Object) readString4, (Object) k46Var, (byte) 22);
                        b5.d = (char) 8406;
                        godVar2.e(1, b5.a()).addOnCompleteListener(new ucd((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    ppd.b(parcel);
                    god godVar3 = od1Var4.i;
                    if (godVar3 != null && godVar3.G == 2) {
                        tnb b6 = unb.b();
                        b6.a = new ylc(godVar3, readString5, z, (byte) 12);
                        b6.d = (char) 8409;
                        godVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    ppd.b(parcel);
                    od1.g(od1Var4, readInt2);
                    parcel2.writeNoException();
                    break;
                } else if (i == 5) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zed(od1 od1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = od1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zed(oca ocaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ocaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zed(mgd mgdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = mgdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zed(f8e f8eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = f8eVar;
    }
}
