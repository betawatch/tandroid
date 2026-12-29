// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xbg extends h5g {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public xbg(ay1 ay1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = ay1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h5g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        byte b2 = 3;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                ay1 ay1Var = (ay1) obj;
                if (i == 1) {
                    u08 u08Var = new u08(ay1Var);
                    parcel2.writeNoException();
                    jmg.d(parcel2, u08Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    jmg.b(parcel);
                    ay1Var.getClass();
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
                aja ajaVar = (aja) obj;
                switch (i) {
                    case 1:
                        u08 u08Var2 = new u08(ajaVar);
                        parcel2.writeNoException();
                        jmg.d(parcel2, u08Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) jmg.a(parcel, Bundle.CREATOR);
                        jmg.b(parcel);
                        ((df1) ajaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) jmg.a(parcel, Bundle.CREATOR);
                        jmg.b(parcel);
                        ((df1) ajaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = jmg.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        jmg.b(parcel);
                        df1 df1Var = (df1) ajaVar;
                        ieg iegVar = df1Var.e;
                        if (iegVar != null) {
                            try {
                                xdg xdgVar = (xdg) iegVar;
                                Parcel R = xdgVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                xdgVar.V(R, 6);
                            } catch (RemoteException e) {
                                df1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", ieg.class.getSimpleName());
                            }
                            df1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        df1 df1Var2 = (df1) ajaVar;
                        ryh.e("Must be called from the main thread.");
                        sj9 sj9Var = df1Var2.j;
                        long g = sj9Var == null ? 0L : sj9Var.g() - df1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) jmg.a(parcel, Bundle.CREATOR);
                        jmg.b(parcel);
                        ((df1) ajaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) jmg.a(parcel, Bundle.CREATOR);
                        jmg.b(parcel);
                        ((df1) ajaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) jmg.a(parcel, Bundle.CREATOR);
                        jmg.b(parcel);
                        df1 df1Var3 = (df1) ajaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(df1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = df1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                df1Var3.k = b3;
                                df1.m.b("update to device (%s) with name %s", b3, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = df1Var3.k) != null) {
                                    emi emiVar = df1Var3.h;
                                    if (emiVar != null) {
                                        zl6 zl6Var = emi.v;
                                        Log.i(zl6Var.a, zl6Var.d("update Cast device to %s", castDevice));
                                        emiVar.o = castDevice;
                                        emiVar.b();
                                    }
                                    Iterator it = new HashSet(df1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((oni) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                hdg hdgVar = (hdg) obj;
                cf1 cf1Var = hdgVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    jmg.b(parcel);
                    pr5 f = new df1(hdgVar.a, hdgVar.b, readString, hdgVar.d, hdgVar.e, new emi(hdgVar.a, cf1Var, hdgVar.e)).f();
                    parcel2.writeNoException();
                    jmg.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = cf1Var.e;
                    parcel2.writeNoException();
                    int i4 = jmg.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = hdgVar.b;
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
                    jmg.b(parcel);
                    ((w4h) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                df1 df1Var4 = (df1) obj;
                byte b4 = 25;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    jmg.b(parcel);
                    alg algVar = df1Var4.i;
                    if (algVar != null && algVar.G == 2) {
                        the b5 = uhe.b();
                        b5.a = new hig(algVar, readString2, readString3, objArr == true ? 1 : 0);
                        b5.d = (char) 8407;
                        algVar.e(1, b5.a()).addOnCompleteListener(new q8b(this, b4));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    e96 e96Var = (e96) jmg.a(parcel, e96.CREATOR);
                    jmg.b(parcel);
                    alg algVar2 = df1Var4.i;
                    if (algVar2 != null && algVar2.G == 2) {
                        the b6 = uhe.b();
                        b6.a = new sbg(algVar2, readString4, e96Var, b2);
                        b6.d = (char) 8406;
                        algVar2.e(1, b6.a()).addOnCompleteListener(new tjg(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    jmg.b(parcel);
                    alg algVar3 = df1Var4.i;
                    if (algVar3 != null && algVar3.G == 2) {
                        the b7 = uhe.b();
                        b7.a = new uk9(algVar3, readString5, z, b4);
                        b7.d = (char) 8409;
                        algVar3.e(1, b7.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    jmg.b(parcel);
                    df1.g(df1Var4, readInt2);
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
    public xbg(df1 df1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = df1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbg(aja ajaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ajaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbg(hdg hdgVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = hdgVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbg(w4h w4hVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = w4hVar;
    }
}
