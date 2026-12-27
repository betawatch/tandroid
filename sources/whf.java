// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class whf extends dbf {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public whf(uz1 uz1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = uz1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dbf
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                uz1 uz1Var = (uz1) obj;
                if (i == 1) {
                    v68 v68Var = new v68(uz1Var);
                    parcel2.writeNoException();
                    hsf.d(parcel2, v68Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    hsf.b(parcel);
                    uz1Var.getClass();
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
                jra jraVar = (jra) obj;
                switch (i) {
                    case 1:
                        v68 v68Var2 = new v68(jraVar);
                        parcel2.writeNoException();
                        hsf.d(parcel2, v68Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) hsf.a(parcel, Bundle.CREATOR);
                        hsf.b(parcel);
                        ((lg1) jraVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) hsf.a(parcel, Bundle.CREATOR);
                        hsf.b(parcel);
                        ((lg1) jraVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = hsf.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        hsf.b(parcel);
                        lg1 lg1Var = (lg1) jraVar;
                        hkf hkfVar = lg1Var.e;
                        if (hkfVar != null) {
                            try {
                                wjf wjfVar = (wjf) hkfVar;
                                Parcel R = wjfVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                wjfVar.V(R, 6);
                            } catch (RemoteException e) {
                                lg1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", hkf.class.getSimpleName());
                            }
                            lg1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        lg1 lg1Var2 = (lg1) jraVar;
                        g4h.e("Must be called from the main thread.");
                        fr9 fr9Var = lg1Var2.j;
                        long g = fr9Var == null ? 0L : fr9Var.g() - lg1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) hsf.a(parcel, Bundle.CREATOR);
                        hsf.b(parcel);
                        ((lg1) jraVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) hsf.a(parcel, Bundle.CREATOR);
                        hsf.b(parcel);
                        ((lg1) jraVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) hsf.a(parcel, Bundle.CREATOR);
                        hsf.b(parcel);
                        lg1 lg1Var3 = (lg1) jraVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(lg1Var3.k)) {
                                Object[] objArr = !TextUtils.isEmpty(str) && ((castDevice2 = lg1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                lg1Var3.k = b3;
                                lg1.m.b("update to device (%s) with name %s", b3, true != objArr ? "unchanged" : "changed");
                                if (objArr != false && (castDevice = lg1Var3.k) != null) {
                                    dsh dshVar = lg1Var3.h;
                                    if (dshVar != null) {
                                        lr6 lr6Var = dsh.v;
                                        Log.i(lr6Var.a, lr6Var.d("update Cast device to %s", castDevice));
                                        dshVar.o = castDevice;
                                        dshVar.b();
                                    }
                                    Iterator it = new HashSet(lg1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((nth) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                gjf gjfVar = (gjf) obj;
                kg1 kg1Var = gjfVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    hsf.b(parcel);
                    cx5 f = new lg1(gjfVar.a, gjfVar.b, readString, gjfVar.d, gjfVar.e, new dsh(gjfVar.a, kg1Var, gjfVar.e)).f();
                    parcel2.writeNoException();
                    hsf.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z = kg1Var.e;
                    parcel2.writeNoException();
                    int i4 = hsf.a;
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = gjfVar.b;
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
                    hsf.b(parcel);
                    ((uag) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                lg1 lg1Var4 = (lg1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    hsf.b(parcel);
                    yqf yqfVar = lg1Var4.i;
                    if (yqfVar != null && yqfVar.G == 2) {
                        knd b4 = lnd.b();
                        b4.a = new fof(yqfVar, readString2, readString3, b2);
                        b4.d = (char) 8407;
                        yqfVar.e(1, b4.a()).addOnCompleteListener(new tee((Object) this, (byte) 17));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    cf6 cf6Var = (cf6) hsf.a(parcel, cf6.CREATOR);
                    hsf.b(parcel);
                    yqf yqfVar2 = lg1Var4.i;
                    if (yqfVar2 != null && yqfVar2.G == 2) {
                        knd b5 = lnd.b();
                        b5.a = new sh8(yqfVar2, readString4, cf6Var, false, (byte) 28);
                        b5.d = (char) 8406;
                        yqfVar2.e(1, b5.a()).addOnCompleteListener(new rff((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    hsf.b(parcel);
                    yqf yqfVar3 = lg1Var4.i;
                    if (yqfVar3 != null && yqfVar3.G == 2) {
                        knd b6 = lnd.b();
                        b6.a = new l8b(yqfVar3, readString5, (byte) 19);
                        b6.d = (char) 8409;
                        yqfVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    hsf.b(parcel);
                    lg1.g(lg1Var4, readInt2);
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
    public whf(lg1 lg1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = lg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whf(jra jraVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = jraVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whf(gjf gjfVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = gjfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whf(uag uagVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = uagVar;
    }
}
