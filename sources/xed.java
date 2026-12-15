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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class xed extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public xed(String str, byte b) {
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
        int i = lwd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, cw5 cw5Var);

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

    public abstract void f(Status status, m84 m84Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ip createFromParcel;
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
                rgd rgdVar = (rgd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = mfd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    zfd createFromParcel3 = parcel.readInt() == 0 ? null : zfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(ss9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        vi0 vi0Var = wed.l;
                        Log.w(vi0Var.b, vi0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        vi0 vi0Var2 = wed.l;
                        Log.i(vi0Var2.b, vi0Var2.b("Verification support info received.", new Object[0]));
                        vi0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    hbf.a(createFromParcel2, createFromParcel3, rgdVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = mfd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    rfd createFromParcel5 = parcel.readInt() == 0 ? null : rfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(ss9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    bbd.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = mfd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    dgd createFromParcel7 = parcel.readInt() == 0 ? null : dgd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(ss9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    bbd.b();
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
                qxd qxdVar = (qxd) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = zod.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(ss9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                qxdVar.b.a(Integer.valueOf(readInt));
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
                oxe oxeVar = (oxe) this;
                switch (i) {
                    case 1:
                        oxeVar.b.a((Status) fwd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        bbd.b();
                        break;
                    case 3:
                        parcel.readLong();
                        bbd.b();
                        break;
                    case 4:
                        bbd.b();
                        break;
                    case 5:
                        parcel.readLong();
                        bbd.b();
                        break;
                    case 6:
                        bbd.b();
                        break;
                    case 7:
                        bbd.b();
                        break;
                    case 8:
                        bbd.b();
                        break;
                    case 9:
                        bbd.b();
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
                ey5 ey5Var = (ey5) this;
                TaskCompletionSource taskCompletionSource = ey5Var.c;
                byte b = ey5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) lwd.a(parcel, Status.CREATOR);
                        if8 if8Var = (if8) lwd.a(parcel, if8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                hbf.a(status, if8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        bbd.b();
                        break;
                    case 3:
                        Status status3 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        bbd.b();
                        break;
                    case 4:
                        Status status4 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        bbd.b();
                        break;
                    case 5:
                        Status status5 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        bbd.b();
                        break;
                    case 6:
                        Status status6 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        bbd.b();
                        break;
                    case 7:
                        Status status7 = (Status) lwd.a(parcel, Status.CREATOR);
                        p33 p33Var = (p33) lwd.a(parcel, p33.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                hbf.a(status7, p33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        bbd.b();
                        break;
                    case 9:
                        Status status9 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        bbd.b();
                        break;
                    case 12:
                        Status status12 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        bbd.b();
                        break;
                    case 13:
                        Status status13 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        bbd.b();
                        break;
                    case 14:
                        Status status14 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        bbd.b();
                        break;
                    case 15:
                        Status status15 = (Status) lwd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        bbd.b();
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
                yof yofVar = (yof) this;
                if (i == 1) {
                    yofVar.b.a(new cnf((Status) uwd.a(parcel, Status.CREATOR), (pkd) uwd.a(parcel, pkd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    bbd.b();
                } else if (i == 3) {
                    bbd.b();
                } else if (i == 4) {
                    parcel.readInt();
                    bbd.b();
                } else if (i == 6) {
                    bbd.b();
                } else if (i == 8) {
                    bbd.b();
                } else if (i == 10) {
                    parcel.readInt();
                    bbd.b();
                } else if (i == 11) {
                    bbd.b();
                } else if (i == 15) {
                    bbd.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    bbd.b();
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
                    Status status16 = (Status) twd.a(parcel, Status.CREATOR);
                    cw5 cw5Var = (cw5) twd.a(parcel, cw5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(ss9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, cw5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) twd.a(parcel, Status.CREATOR);
                m84 m84Var = (m84) twd.a(parcel, m84.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(ss9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, m84Var);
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
                        int i7 = vwd.a;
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
                        int i8 = vwd.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) vwd.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) vwd.a(parcel, Status.CREATOR);
                        na8 na8Var = (na8) vwd.a(parcel, na8.CREATOR);
                        R(status19, na8Var);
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

    public void R(Status status, na8 na8Var) {
    }

    public void S(int i, boolean z) {
    }

    public xed(byte b) {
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
}
