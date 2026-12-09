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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class zcd extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public zcd(String str, byte b) {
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
        int i = mud.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, dv5 dv5Var);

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

    public abstract void f(Status status, w74 w74Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        hp createFromParcel;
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
                ted tedVar = (ted) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = odd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    bed createFromParcel3 = parcel.readInt() == 0 ? null : bed.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(op9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        ui0 ui0Var = ycd.l;
                        Log.w(ui0Var.b, ui0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        ui0 ui0Var2 = ycd.l;
                        Log.i(ui0Var2.b, ui0Var2.b("Verification support info received.", new Object[0]));
                        ui0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    i9f.a(createFromParcel2, createFromParcel3, tedVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = odd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    tdd createFromParcel5 = parcel.readInt() == 0 ? null : tdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(op9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    c9d.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = odd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    fed createFromParcel7 = parcel.readInt() == 0 ? null : fed.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(op9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    c9d.b();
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
                rvd rvdVar = (rvd) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = and.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(op9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                rvdVar.b.a(Integer.valueOf(readInt));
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
                pve pveVar = (pve) this;
                switch (i) {
                    case 1:
                        pveVar.b.a((Status) gud.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        c9d.b();
                        break;
                    case 3:
                        parcel.readLong();
                        c9d.b();
                        break;
                    case 4:
                        c9d.b();
                        break;
                    case 5:
                        parcel.readLong();
                        c9d.b();
                        break;
                    case 6:
                        c9d.b();
                        break;
                    case 7:
                        c9d.b();
                        break;
                    case 8:
                        c9d.b();
                        break;
                    case 9:
                        c9d.b();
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
                fx5 fx5Var = (fx5) this;
                TaskCompletionSource taskCompletionSource = fx5Var.c;
                byte b = fx5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) mud.a(parcel, Status.CREATOR);
                        je8 je8Var = (je8) mud.a(parcel, je8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                i9f.a(status, je8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        c9d.b();
                        break;
                    case 3:
                        Status status3 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        c9d.b();
                        break;
                    case 4:
                        Status status4 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        c9d.b();
                        break;
                    case 5:
                        Status status5 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        c9d.b();
                        break;
                    case 6:
                        Status status6 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        c9d.b();
                        break;
                    case 7:
                        Status status7 = (Status) mud.a(parcel, Status.CREATOR);
                        e33 e33Var = (e33) mud.a(parcel, e33.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                i9f.a(status7, e33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        c9d.b();
                        break;
                    case 9:
                        Status status9 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        c9d.b();
                        break;
                    case 12:
                        Status status12 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        c9d.b();
                        break;
                    case 13:
                        Status status13 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        c9d.b();
                        break;
                    case 14:
                        Status status14 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        c9d.b();
                        break;
                    case 15:
                        Status status15 = (Status) mud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        c9d.b();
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
                anf anfVar = (anf) this;
                if (i == 1) {
                    anfVar.b.a(new elf((Status) vud.a(parcel, Status.CREATOR), (qid) vud.a(parcel, qid.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    c9d.b();
                } else if (i == 3) {
                    c9d.b();
                } else if (i == 4) {
                    parcel.readInt();
                    c9d.b();
                } else if (i == 6) {
                    c9d.b();
                } else if (i == 8) {
                    c9d.b();
                } else if (i == 10) {
                    parcel.readInt();
                    c9d.b();
                } else if (i == 11) {
                    c9d.b();
                } else if (i == 15) {
                    c9d.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    c9d.b();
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
                    Status status16 = (Status) uud.a(parcel, Status.CREATOR);
                    dv5 dv5Var = (dv5) uud.a(parcel, dv5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(op9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, dv5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) uud.a(parcel, Status.CREATOR);
                w74 w74Var = (w74) uud.a(parcel, w74.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(op9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, w74Var);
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
                        int i7 = wud.a;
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
                        int i8 = wud.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) wud.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) wud.a(parcel, Status.CREATOR);
                        p98 p98Var = (p98) wud.a(parcel, p98.CREATOR);
                        R(status19, p98Var);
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

    public void R(Status status, p98 p98Var) {
    }

    public void S(int i, boolean z) {
    }

    public zcd(byte b) {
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
