// default package

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class xrd extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public xrd(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                break;
            case 3:
            case 5:
            case 7:
            case 10:
            case 11:
            default:
                attachInterface(this, str);
                break;
            case 4:
                attachInterface(this, str);
                break;
            case 6:
                attachInterface(this, str);
                break;
            case 8:
                attachInterface(this, str);
                break;
            case 9:
                attachInterface(this, str);
                break;
            case 12:
                attachInterface(this, str);
                break;
        }
    }

    public static void a(Parcel parcel) {
        int i = h9e.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, e26 e26Var);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.a;
        return this;
    }

    public abstract boolean b(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean c(int i, Parcel parcel, Parcel parcel2);

    public boolean d(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean e(Parcel parcel, int i);

    public abstract void f(Status status, pc4 pc4Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        jq createFromParcel;
        boolean z2;
        boolean z3;
        boolean z4;
        switch (this.a) {
            case 0:
                if (i > 16777215) {
                    z = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z = false;
                }
                if (z) {
                    return true;
                }
                rtd rtdVar = (rtd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = msd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    zsd createFromParcel3 = parcel.readInt() == 0 ? null : zsd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(dg9.m(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        hk0 hk0Var = wrd.l;
                        Log.w(hk0Var.b, hk0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        hk0 hk0Var2 = wrd.l;
                        Log.i(hk0Var2.b, hk0Var2.b("Verification support info received.", new Object[0]));
                        hk0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    nof.a(createFromParcel2, createFromParcel3, rtdVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = msd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    rsd createFromParcel5 = parcel.readInt() == 0 ? null : rsd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(dg9.m(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    uod.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = msd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    dtd createFromParcel7 = parcel.readInt() == 0 ? null : dtd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(dg9.m(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    uod.b();
                }
                return false;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return b(i, parcel, parcel2);
            case 2:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return c(i, parcel, parcel2);
            case 3:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                mae maeVar = (mae) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = v1e.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(dg9.m(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                maeVar.b.a(Integer.valueOf(readInt));
                return true;
            case 4:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 5:
                if (i > 16777215) {
                    z2 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
                iaf iafVar = (iaf) this;
                switch (i) {
                    case 1:
                        iafVar.b.a((Status) b9e.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        uod.b();
                        break;
                    case 3:
                        parcel.readLong();
                        uod.b();
                        break;
                    case 4:
                        uod.b();
                        break;
                    case 5:
                        parcel.readLong();
                        uod.b();
                        break;
                    case 6:
                        uod.b();
                        break;
                    case 7:
                        uod.b();
                        break;
                    case 8:
                        uod.b();
                        break;
                    case 9:
                        uod.b();
                        break;
                }
                return false;
            case 6:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 7:
                if (i > 16777215) {
                    z3 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
                o46 o46Var = (o46) this;
                TaskCompletionSource taskCompletionSource = o46Var.c;
                byte b = o46Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) h9e.a(parcel, Status.CREATOR);
                        kn8 kn8Var = (kn8) h9e.a(parcel, kn8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                nof.a(status, kn8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        uod.b();
                        break;
                    case 3:
                        Status status3 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        uod.b();
                        break;
                    case 4:
                        Status status4 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        uod.b();
                        break;
                    case 5:
                        Status status5 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        uod.b();
                        break;
                    case 6:
                        Status status6 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        uod.b();
                        break;
                    case 7:
                        Status status7 = (Status) h9e.a(parcel, Status.CREATOR);
                        w53 w53Var = (w53) h9e.a(parcel, w53.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                nof.a(status7, w53Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        uod.b();
                        break;
                    case 9:
                        Status status9 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        uod.b();
                        break;
                    case 12:
                        Status status12 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        uod.b();
                        break;
                    case 13:
                        Status status13 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        uod.b();
                        break;
                    case 14:
                        Status status14 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        uod.b();
                        break;
                    case 15:
                        Status status15 = (Status) h9e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        uod.b();
                        break;
                }
                return false;
            case 8:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return e(parcel, i);
            case 9:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 10:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 11:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                r1g r1gVar = (r1g) this;
                if (i == 1) {
                    r1gVar.b.a(new vzf((Status) q9e.a(parcel, Status.CREATOR), (rxd) q9e.a(parcel, rxd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    uod.b();
                } else if (i == 3) {
                    uod.b();
                } else if (i == 4) {
                    parcel.readInt();
                    uod.b();
                } else if (i == 6) {
                    uod.b();
                } else if (i == 8) {
                    uod.b();
                } else if (i == 10) {
                    parcel.readInt();
                    uod.b();
                } else if (i == 11) {
                    uod.b();
                } else if (i == 15) {
                    uod.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    uod.b();
                }
                return false;
            case 12:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 13:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                if (i == 1) {
                    Status status16 = (Status) p9e.a(parcel, Status.CREATOR);
                    e26 e26Var = (e26) p9e.a(parcel, e26.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(dg9.m(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, e26Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) p9e.a(parcel, Status.CREATOR);
                pc4 pc4Var = (pc4) p9e.a(parcel, pc4.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(dg9.m(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, pc4Var);
                return true;
            case 14:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                switch (i) {
                    case 1:
                        parcel.readInt();
                        return true;
                    case 2:
                        parcel.readInt();
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = r9e.a;
                        z4 = parcel.readInt() != 0;
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = r9e.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) r9e.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Q(status18, z4);
                        return true;
                    case 10:
                        return true;
                    case 11:
                        return true;
                    case 12:
                        return true;
                    case 13:
                        return true;
                    case 14:
                        Status status19 = (Status) r9e.a(parcel, Status.CREATOR);
                        qi8 qi8Var = (qi8) r9e.a(parcel, qi8.CREATOR);
                        R(status19, qi8Var);
                        return true;
                    case 15:
                        return true;
                    case 16:
                        return true;
                    case 17:
                        return true;
                    case 18:
                        parcel.readInt();
                        return true;
                    case 19:
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, qi8 qi8Var) {
    }

    public void S(int i, boolean z) {
    }

    public xrd(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                attachInterface(this, "com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
                break;
            default:
                attachInterface(this, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseCallbacks");
                break;
        }
    }

    public /* synthetic */ xrd(byte b, boolean z) {
        this.a = b;
    }
}
