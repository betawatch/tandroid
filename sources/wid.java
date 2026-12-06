// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wid extends gcd {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public wid(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                p32 p32Var = (p32) obj;
                if (i == 1) {
                    px7 px7Var = new px7(p32Var);
                    parcel2.writeNoException();
                    ntd.d(parcel2, px7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    ntd.b(parcel);
                    p32Var.getClass();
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
                aga agaVar = (aga) obj;
                switch (i) {
                    case 1:
                        px7 px7Var2 = new px7(agaVar);
                        parcel2.writeNoException();
                        ntd.d(parcel2, px7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) ntd.a(parcel, Bundle.CREATOR);
                        ntd.b(parcel);
                        ((se1) agaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) ntd.a(parcel, Bundle.CREATOR);
                        ntd.b(parcel);
                        ((se1) agaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = ntd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        ntd.b(parcel);
                        se1 se1Var = (se1) agaVar;
                        kld kldVar = se1Var.e;
                        if (kldVar != null) {
                            try {
                                zkd zkdVar = (zkd) kldVar;
                                Parcel R = zkdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                zkdVar.V(R, 6);
                            } catch (RemoteException e) {
                                se1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", kld.class.getSimpleName());
                            }
                            se1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        se1 se1Var2 = (se1) agaVar;
                        r4f.e("Must be called from the main thread.");
                        vg9 vg9Var = se1Var2.j;
                        long g = vg9Var == null ? 0L : vg9Var.g() - se1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) ntd.a(parcel, Bundle.CREATOR);
                        ntd.b(parcel);
                        ((se1) agaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) ntd.a(parcel, Bundle.CREATOR);
                        ntd.b(parcel);
                        ((se1) agaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) ntd.a(parcel, Bundle.CREATOR);
                        ntd.b(parcel);
                        se1 se1Var3 = (se1) agaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(se1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = se1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                se1Var3.k = b2;
                                se1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = se1Var3.k) != null) {
                                    mtf mtfVar = se1Var3.h;
                                    if (mtfVar != null) {
                                        zi6 zi6Var = mtf.v;
                                        Log.i(zi6Var.a, zi6Var.d("update Cast device to %s", castDevice));
                                        mtfVar.o = castDevice;
                                        mtfVar.b();
                                    }
                                    Iterator it = new HashSet(se1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((xuf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                jkd jkdVar = (jkd) obj;
                re1 re1Var = jkdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    ntd.b(parcel);
                    jp5 f = new se1(jkdVar.a, jkdVar.b, readString, jkdVar.d, jkdVar.e, new mtf(jkdVar.a, re1Var, jkdVar.e)).f();
                    parcel2.writeNoException();
                    ntd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = re1Var.e;
                    parcel2.writeNoException();
                    int i4 = ntd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = jkdVar.b;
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
                    ntd.b(parcel);
                    ((bce) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                se1 se1Var4 = (se1) obj;
                byte b3 = 5;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    ntd.b(parcel);
                    fsd fsdVar = se1Var4.i;
                    if (fsdVar != null && fsdVar.G == 2) {
                        nrb b4 = orb.b();
                        b4.a = new lpd(fsdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b4.d = (char) 8407;
                        fsdVar.e(1, b4.a()).addOnCompleteListener(new hje(this, b3));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    r66 r66Var = (r66) ntd.a(parcel, r66.CREATOR);
                    ntd.b(parcel);
                    fsd fsdVar2 = se1Var4.i;
                    if (fsdVar2 != null && fsdVar2.G == 2) {
                        nrb b5 = orb.b();
                        b5.a = new ou9((Object) fsdVar2, (Object) readString4, (Object) r66Var, (byte) 22);
                        b5.d = (char) 8406;
                        fsdVar2.e(1, b5.a()).addOnCompleteListener(new rgd((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    ntd.b(parcel);
                    fsd fsdVar3 = se1Var4.i;
                    if (fsdVar3 != null && fsdVar3.G == 2) {
                        nrb b6 = orb.b();
                        b6.a = new bec(fsdVar3, readString5, z, (byte) 14);
                        b6.d = (char) 8409;
                        fsdVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    ntd.b(parcel);
                    se1.g(se1Var4, readInt2);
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
    public wid(se1 se1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = se1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wid(aga agaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = agaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wid(jkd jkdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = jkdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wid(bce bceVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = bceVar;
    }
}
