// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wod extends hid {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public wod(i32 i32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = i32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hid
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                i32 i32Var = (i32) obj;
                if (i == 1) {
                    o08 o08Var = new o08(i32Var);
                    parcel2.writeNoException();
                    ozd.d(parcel2, o08Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    ozd.b(parcel);
                    i32Var.getClass();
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
                zja zjaVar = (zja) obj;
                switch (i) {
                    case 1:
                        o08 o08Var2 = new o08(zjaVar);
                        parcel2.writeNoException();
                        ozd.d(parcel2, o08Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) ozd.a(parcel, Bundle.CREATOR);
                        ozd.b(parcel);
                        ((we1) zjaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) ozd.a(parcel, Bundle.CREATOR);
                        ozd.b(parcel);
                        ((we1) zjaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = ozd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        ozd.b(parcel);
                        we1 we1Var = (we1) zjaVar;
                        krd krdVar = we1Var.e;
                        if (krdVar != null) {
                            try {
                                zqd zqdVar = (zqd) krdVar;
                                Parcel R = zqdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                zqdVar.V(R, 6);
                            } catch (RemoteException e) {
                                we1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", krd.class.getSimpleName());
                            }
                            we1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        we1 we1Var2 = (we1) zjaVar;
                        raf.e("Must be called from the main thread.");
                        sk9 sk9Var = we1Var2.j;
                        long g = sk9Var == null ? 0L : sk9Var.g() - we1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) ozd.a(parcel, Bundle.CREATOR);
                        ozd.b(parcel);
                        ((we1) zjaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) ozd.a(parcel, Bundle.CREATOR);
                        ozd.b(parcel);
                        ((we1) zjaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) ozd.a(parcel, Bundle.CREATOR);
                        ozd.b(parcel);
                        we1 we1Var3 = (we1) zjaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(we1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = we1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                we1Var3.k = b2;
                                we1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = we1Var3.k) != null) {
                                    mzf mzfVar = we1Var3.h;
                                    if (mzfVar != null) {
                                        ql6 ql6Var = mzf.v;
                                        Log.i(ql6Var.a, ql6Var.d("update Cast device to %s", castDevice));
                                        mzfVar.o = castDevice;
                                        mzfVar.b();
                                    }
                                    Iterator it = new HashSet(we1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((w0g) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                jqd jqdVar = (jqd) obj;
                ve1 ve1Var = jqdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    ozd.b(parcel);
                    xr5 f = new we1(jqdVar.a, jqdVar.b, readString, jqdVar.d, jqdVar.e, new mzf(jqdVar.a, ve1Var, jqdVar.e)).f();
                    parcel2.writeNoException();
                    ozd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = ve1Var.e;
                    parcel2.writeNoException();
                    int i4 = ozd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = jqdVar.b;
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
                    ozd.b(parcel);
                    ((cie) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                we1 we1Var4 = (we1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    ozd.b(parcel);
                    fyd fydVar = we1Var4.i;
                    if (fydVar != null && fydVar.G == 2) {
                        kwb b3 = lwb.b();
                        b3.a = new lvd(fydVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        fydVar.e(1, b3.a()).addOnCompleteListener(new rdd((Object) this, (byte) 15));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    j96 j96Var = (j96) ozd.a(parcel, j96.CREATOR);
                    ozd.b(parcel);
                    fyd fydVar2 = we1Var4.i;
                    if (fydVar2 != null && fydVar2.G == 2) {
                        kwb b4 = lwb.b();
                        b4.a = new on9((Object) fydVar2, (Object) readString4, (Object) j96Var, (byte) 25);
                        b4.d = (char) 8406;
                        fydVar2.e(1, b4.a()).addOnCompleteListener(new oq9((Object) this, (byte) 28));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    ozd.b(parcel);
                    fyd fydVar3 = we1Var4.i;
                    if (fydVar3 != null && fydVar3.G == 2) {
                        kwb b5 = lwb.b();
                        b5.a = new zob(fydVar3, readString5, z, (byte) 16);
                        b5.d = (char) 8409;
                        fydVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    ozd.b(parcel);
                    we1.g(we1Var4, readInt2);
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
    public wod(we1 we1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = we1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wod(zja zjaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = zjaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wod(jqd jqdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = jqdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wod(cie cieVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = cieVar;
    }
}
