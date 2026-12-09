// default package

import android.accounts.Account;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.MaskedWallet;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ydf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ydf(byte b) {
        this.a = b;
    }

    public static void a(iz4 iz4Var, Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = iz4Var.a;
        r7f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = iz4Var.b;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = iz4Var.c;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        r7f.l(parcel, 4, iz4Var.d);
        r7f.f(parcel, 5, iz4Var.e);
        r7f.o(parcel, 6, iz4Var.f, i);
        r7f.b(parcel, 7, iz4Var.h);
        r7f.k(parcel, 8, iz4Var.n, i);
        r7f.o(parcel, 10, iz4Var.r, i);
        r7f.o(parcel, 11, iz4Var.s, i);
        boolean z = iz4Var.w;
        r7f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = iz4Var.x;
        r7f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = iz4Var.y;
        r7f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        r7f.l(parcel, 15, iz4Var.E);
        r7f.s(parcel, r);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        float f = 0.0f;
        String str = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        String str2 = null;
        String str3 = null;
        ArrayList arrayList3 = null;
        String[] strArr = null;
        ArrayList arrayList4 = null;
        PendingIntent pendingIntent = null;
        Status status = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Bundle bundle = null;
        String str7 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z = o7f.z(parcel);
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                int i = 0;
                byte b = 0;
                byte b2 = 0;
                byte b3 = 0;
                byte b4 = 0;
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            i = o7f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = o7f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = o7f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = o7f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = o7f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = o7f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = o7f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = o7f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = o7f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = o7f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = o7f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = o7f.h(parcel, readInt);
                            break;
                        default:
                            o7f.y(parcel, readInt);
                            break;
                    }
                }
                o7f.m(parcel, z);
                return new iaf(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = o7f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = iz4.F;
                ib4[] ib4VarArr = iz4.G;
                ib4[] ib4VarArr2 = ib4VarArr;
                String str15 = null;
                IBinder iBinder = null;
                Account account = null;
                String str16 = null;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                boolean z3 = false;
                int i5 = 0;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            i2 = o7f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = o7f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = o7f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = o7f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = o7f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) o7f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = o7f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) o7f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            o7f.y(parcel, readInt2);
                            break;
                        case '\n':
                            ib4VarArr = (ib4[]) o7f.k(parcel, readInt2, ib4.CREATOR);
                            break;
                        case 11:
                            ib4VarArr2 = (ib4[]) o7f.k(parcel, readInt2, ib4.CREATOR);
                            break;
                        case '\f':
                            z3 = o7f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = o7f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = o7f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = o7f.h(parcel, readInt2);
                            break;
                    }
                }
                o7f.m(parcel, z2);
                return new iz4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, ib4VarArr, ib4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = o7f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = o7f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = o7f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = o7f.h(parcel, readInt3);
                    } else if (c != 5) {
                        o7f.y(parcel, readInt3);
                    } else {
                        str18 = o7f.h(parcel, readInt3);
                    }
                }
                o7f.m(parcel, z5);
                return new m60(str, bool, str17, str18);
            case 3:
                int z6 = o7f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        o7f.y(parcel, readInt4);
                    } else {
                        i6 = o7f.u(parcel, readInt4);
                    }
                }
                o7f.m(parcel, z6);
                return new kaf(i6);
            case 4:
                int z7 = o7f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        o7f.y(parcel, readInt5);
                    } else {
                        bArr = o7f.b(parcel, readInt5);
                    }
                }
                o7f.m(parcel, z7);
                return new wdf(bArr);
            case 5:
                int z8 = o7f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = o7f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        o7f.y(parcel, readInt6);
                    } else {
                        str19 = o7f.h(parcel, readInt6);
                    }
                }
                o7f.m(parcel, z8);
                fg0 fg0Var = new fg0();
                fg0Var.a = str7;
                fg0Var.b = str19;
                return fg0Var;
            case 6:
                int z9 = o7f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = o7f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        o7f.y(parcel, readInt7);
                    } else {
                        bundle = o7f.a(parcel, readInt7);
                    }
                }
                o7f.m(parcel, z9);
                return new sdf(i7, bundle);
            case 7:
                int z10 = o7f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                y76 y76Var = null;
                ue1 ue1Var = null;
                ArrayList arrayList6 = null;
                x0f x0fVar = null;
                kaf kafVar = null;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                boolean z14 = false;
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                while (parcel.dataPosition() < z10) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            str20 = o7f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = o7f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = o7f.n(parcel, readInt8);
                            break;
                        case 5:
                            y76Var = (y76) o7f.g(parcel, readInt8, y76.CREATOR);
                            break;
                        case 6:
                            z12 = o7f.n(parcel, readInt8);
                            break;
                        case 7:
                            ue1Var = (ue1) o7f.g(parcel, readInt8, ue1.CREATOR);
                            break;
                        case '\b':
                            z13 = o7f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = o7f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = o7f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = o7f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = o7f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = o7f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = o7f.n(parcel, readInt8);
                            break;
                        case 15:
                            o7f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = o7f.n(parcel, readInt8);
                            break;
                        case 17:
                            x0fVar = (x0f) o7f.g(parcel, readInt8, x0f.CREATOR);
                            break;
                        case 18:
                            kafVar = (kaf) o7f.g(parcel, readInt8, kaf.CREATOR);
                            break;
                        default:
                            o7f.y(parcel, readInt8);
                            break;
                    }
                }
                o7f.m(parcel, z10);
                return new we1(str20, arrayList5, z11, y76Var, z12, ue1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, x0fVar, kafVar);
            case 8:
                int z19 = o7f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = o7f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = o7f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        o7f.y(parcel, readInt9);
                    } else {
                        i8 = o7f.u(parcel, readInt9);
                    }
                }
                o7f.m(parcel, z19);
                qw5 qw5Var = new qw5();
                qw5Var.a = str6;
                qw5Var.b = str21;
                qw5Var.c = i8;
                return qw5Var;
            case 9:
                int z20 = o7f.z(parcel);
                String str22 = null;
                d0c d0cVar = null;
                gjc gjcVar = null;
                gjc gjcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = o7f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = o7f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        d0cVar = (d0c) o7f.g(parcel, readInt10, d0c.CREATOR);
                    } else if (c5 == 5) {
                        gjcVar = (gjc) o7f.g(parcel, readInt10, gjc.CREATOR);
                    } else if (c5 != 6) {
                        o7f.y(parcel, readInt10);
                    } else {
                        gjcVar2 = (gjc) o7f.g(parcel, readInt10, gjc.CREATOR);
                    }
                }
                o7f.m(parcel, z20);
                d2d d2dVar = new d2d();
                d2dVar.a = str5;
                d2dVar.b = str22;
                d2dVar.c = d0cVar;
                d2dVar.d = gjcVar;
                d2dVar.e = gjcVar2;
                return d2dVar;
            case 10:
                int z21 = o7f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = o7f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = o7f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = o7f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        o7f.y(parcel, readInt11);
                    } else {
                        i9 = o7f.u(parcel, readInt11);
                    }
                }
                o7f.m(parcel, z21);
                return new zjf(f, i9, str4, str23);
            case 11:
                int z22 = o7f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = o7f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        o7f.y(parcel, readInt12);
                    } else {
                        i10 = o7f.u(parcel, readInt12);
                    }
                }
                o7f.m(parcel, z22);
                return new ekf(f, i10);
            case 12:
                int z23 = o7f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) o7f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = o7f.l(parcel, readInt13, jvf.CREATOR);
                    } else if (c8 != 3) {
                        o7f.y(parcel, readInt13);
                    } else {
                        strArr2 = o7f.i(parcel, readInt13);
                    }
                }
                o7f.m(parcel, z23);
                sif sifVar = new sif();
                sifVar.a = status;
                sifVar.b = arrayList7;
                sifVar.c = strArr2;
                return sifVar;
            case 13:
                int z24 = o7f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        o7f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) o7f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                o7f.m(parcel, z24);
                return new wif(pendingIntent);
            case 14:
                int z25 = o7f.z(parcel);
                String str24 = null;
                String str25 = null;
                vze vzeVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                sqf sqfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = o7f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = o7f.h(parcel, readInt15);
                            break;
                        case 3:
                            vzeVar = (vze) o7f.g(parcel, readInt15, vze.CREATOR);
                            break;
                        case 4:
                            str26 = o7f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = o7f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = o7f.s(parcel, readInt15);
                            break;
                        case 7:
                            sqfVar = (sqf) o7f.g(parcel, readInt15, sqf.CREATOR);
                            break;
                        default:
                            o7f.y(parcel, readInt15);
                            break;
                    }
                }
                o7f.m(parcel, z25);
                return new xif(str24, str25, vzeVar, str26, str27, f2, sqfVar);
            case 15:
                try {
                    return c71.a(parcel.readInt());
                } catch (b71 e) {
                    bqb.f(e);
                    return null;
                }
            case 16:
                int z26 = o7f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = o7f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            o7f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = o7f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = o7f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = o7f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = o7f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = o7f.h(parcel, readInt16);
                            break;
                    }
                }
                o7f.m(parcel, z26);
                ez5 ez5Var = new ez5();
                ez5Var.a = arrayList4;
                ez5Var.b = str28;
                ez5Var.c = str29;
                ez5Var.d = arrayList8;
                ez5Var.e = z27;
                ez5Var.f = str30;
                return ez5Var;
            case 17:
                int z28 = o7f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = o7f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = o7f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) o7f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        o7f.y(parcel, readInt17);
                    } else {
                        bArr2 = o7f.b(parcel, readInt17);
                    }
                }
                o7f.m(parcel, z28);
                bnf bnfVar = new bnf();
                bnfVar.a = strArr;
                bnfVar.b = iArr;
                bnfVar.c = remoteViews;
                bnfVar.d = bArr2;
                return bnfVar;
            case 18:
                int z29 = o7f.z(parcel);
                vze vzeVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = o7f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = o7f.l(parcel, readInt18, xif.CREATOR);
                    } else if (c10 != 3) {
                        o7f.y(parcel, readInt18);
                    } else {
                        vzeVar2 = (vze) o7f.g(parcel, readInt18, vze.CREATOR);
                    }
                }
                o7f.m(parcel, z29);
                return new cnf(i11, arrayList3, vzeVar2);
            case 19:
                int z30 = o7f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = o7f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = o7f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = o7f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        o7f.y(parcel, readInt19);
                    } else {
                        bArr5 = o7f.b(parcel, readInt19);
                    }
                }
                o7f.m(parcel, z30);
                return new hnf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = o7f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                d0c d0cVar2 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                do6 do6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    d0c d0cVar3 = d0cVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = o7f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = o7f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = o7f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = o7f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = o7f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = o7f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = o7f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = o7f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = o7f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = o7f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = o7f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = o7f.l(parcel, readInt20, d2d.CREATOR);
                            break;
                        case 14:
                            d0cVar2 = (d0c) o7f.g(parcel, readInt20, d0c.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = o7f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = o7f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = o7f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = o7f.l(parcel, readInt20, r46.CREATOR);
                            break;
                        case 19:
                            z32 = o7f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = o7f.l(parcel, readInt20, gjc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = o7f.l(parcel, readInt20, ztb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = o7f.l(parcel, readInt20, gjc.CREATOR);
                            break;
                        case 23:
                            do6Var = (do6) o7f.g(parcel, readInt20, do6.CREATOR);
                            break;
                        default:
                            o7f.y(parcel, readInt20);
                            break;
                    }
                    d0cVar2 = d0cVar3;
                }
                o7f.m(parcel, z31);
                fo6 fo6Var = new fo6();
                fo6Var.a = str3;
                fo6Var.b = str35;
                fo6Var.c = str36;
                fo6Var.d = str37;
                fo6Var.e = str38;
                fo6Var.f = str39;
                fo6Var.h = str33;
                fo6Var.n = str32;
                fo6Var.r = str31;
                fo6Var.s = str34;
                fo6Var.w = i12;
                fo6Var.x = arrayList9;
                fo6Var.y = d0cVar2;
                fo6Var.E = arrayList12;
                fo6Var.F = str40;
                fo6Var.G = str41;
                fo6Var.H = arrayList13;
                fo6Var.I = z32;
                fo6Var.J = arrayList14;
                fo6Var.K = arrayList15;
                fo6Var.L = arrayList16;
                fo6Var.M = do6Var;
                return fo6Var;
            case 21:
                int z33 = o7f.z(parcel);
                int i13 = -1;
                String str42 = null;
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                ArrayList arrayList17 = null;
                String str47 = null;
                String str48 = null;
                String str49 = null;
                byte[] bArr6 = null;
                String str50 = null;
                xvf xvfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = o7f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = o7f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = o7f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = o7f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = o7f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = o7f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = o7f.l(parcel, readInt21, r6d.CREATOR);
                            break;
                        case '\t':
                            i15 = o7f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = o7f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = o7f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = o7f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = o7f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = o7f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = o7f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = o7f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = o7f.n(parcel, readInt21);
                            break;
                        case 18:
                            xvfVar = (xvf) o7f.g(parcel, readInt21, xvf.CREATOR);
                            break;
                        case 19:
                            num = o7f.v(parcel, readInt21);
                            break;
                        default:
                            o7f.y(parcel, readInt21);
                            break;
                    }
                }
                o7f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, xvfVar, num);
            case 22:
                int z35 = o7f.z(parcel);
                boolean z36 = true;
                String str51 = null;
                String str52 = null;
                String str53 = null;
                String str54 = null;
                int i17 = 0;
                int i18 = 0;
                boolean z37 = false;
                int i19 = 0;
                while (parcel.dataPosition() < z35) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            str51 = o7f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = o7f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = o7f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = o7f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = o7f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = o7f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = o7f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = o7f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = o7f.u(parcel, readInt22);
                            break;
                        default:
                            o7f.y(parcel, readInt22);
                            break;
                    }
                }
                o7f.m(parcel, z35);
                return new apf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = o7f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                tid tidVar = null;
                tid tidVar2 = null;
                fo6[] fo6VarArr = null;
                zy7[] zy7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                qw5[] qw5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = o7f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = o7f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = o7f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = o7f.h(parcel, readInt23);
                            break;
                        case 6:
                            tidVar = (tid) o7f.g(parcel, readInt23, tid.CREATOR);
                            break;
                        case 7:
                            tidVar2 = (tid) o7f.g(parcel, readInt23, tid.CREATOR);
                            break;
                        case '\b':
                            fo6VarArr = (fo6[]) o7f.k(parcel, readInt23, fo6.CREATOR);
                            break;
                        case '\t':
                            zy7VarArr = (zy7[]) o7f.k(parcel, readInt23, zy7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) o7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) o7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            qw5VarArr = (qw5[]) o7f.k(parcel, readInt23, qw5.CREATOR);
                            break;
                        default:
                            o7f.y(parcel, readInt23);
                            break;
                    }
                }
                o7f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = tidVar;
                maskedWallet.f = tidVar2;
                maskedWallet.h = fo6VarArr;
                maskedWallet.n = zy7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = qw5VarArr;
                return maskedWallet;
            case 24:
                int z39 = o7f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = o7f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        o7f.y(parcel, readInt24);
                    } else {
                        arrayList2 = o7f.j(parcel, readInt24);
                    }
                }
                o7f.m(parcel, z39);
                return new sqf(arrayList2, z40);
            case 25:
                int z41 = o7f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        o7f.y(parcel, readInt25);
                    } else {
                        arrayList = o7f.l(parcel, readInt25, hnf.CREATOR);
                    }
                }
                o7f.m(parcel, z41);
                return new tqf(arrayList);
            case 26:
                int z42 = o7f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                sdf[] sdfVarArr = null;
                String str60 = null;
                dtf dtfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = o7f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = o7f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = o7f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = o7f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = o7f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = o7f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = o7f.h(parcel, readInt26);
                                break;
                            case 7:
                                sdfVarArr = (sdf[]) o7f.k(parcel, readInt26, sdf.CREATOR);
                                break;
                            default:
                                o7f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        dtfVar = (dtf) o7f.g(parcel, readInt26, dtf.CREATOR);
                    }
                }
                o7f.m(parcel, z42);
                return new mqf(str57, str58, z43, i20, z44, str59, sdfVarArr, str60, dtfVar);
            case 27:
                int z45 = o7f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = o7f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = o7f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = o7f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = o7f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        o7f.y(parcel, readInt27);
                    } else {
                        j2 = o7f.w(parcel, readInt27);
                    }
                }
                o7f.m(parcel, z45);
                return new atf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = o7f.z(parcel);
                float[] fArr = null;
                Bitmap bitmap = null;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < z46) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 1:
                            int x = o7f.x(parcel, readInt28);
                            int dataPosition = parcel.dataPosition();
                            if (x == 0) {
                                fArr = null;
                                break;
                            } else {
                                float[] createFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(dataPosition + x);
                                fArr = createFloatArray;
                                break;
                            }
                        case 2:
                            bitmap = (Bitmap) o7f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = o7f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = o7f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = o7f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = o7f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = o7f.u(parcel, readInt28);
                            break;
                        default:
                            o7f.y(parcel, readInt28);
                            break;
                    }
                }
                o7f.m(parcel, z46);
                return new mtf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = o7f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = o7f.l(parcel, readInt29, mtf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = o7f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) o7f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        o7f.y(parcel, readInt29);
                    } else {
                        int x3 = o7f.x(parcel, readInt29);
                        int dataPosition3 = parcel.dataPosition();
                        if (x3 == 0) {
                            arrayList19 = null;
                        } else {
                            ArrayList arrayList20 = new ArrayList();
                            int readInt30 = parcel.readInt();
                            for (int i30 = 0; i30 < readInt30; i30++) {
                                arrayList20.add(Float.valueOf(parcel.readFloat()));
                            }
                            parcel.setDataPosition(dataPosition3 + x3);
                            arrayList19 = arrayList20;
                        }
                    }
                }
                o7f.m(parcel, z47);
                return new otf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new iaf[i];
            case 1:
                return new iz4[i];
            case 2:
                return new m60[i];
            case 3:
                return new kaf[i];
            case 4:
                return new wdf[i];
            case 5:
                return new fg0[i];
            case 6:
                return new sdf[i];
            case 7:
                return new we1[i];
            case 8:
                return new qw5[i];
            case 9:
                return new d2d[i];
            case 10:
                return new zjf[i];
            case 11:
                return new ekf[i];
            case 12:
                return new sif[i];
            case 13:
                return new wif[i];
            case 14:
                return new xif[i];
            case 15:
                return new c71[i];
            case 16:
                return new ez5[i];
            case 17:
                return new bnf[i];
            case 18:
                return new cnf[i];
            case 19:
                return new hnf[i];
            case 20:
                return new fo6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new apf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new sqf[i];
            case 25:
                return new tqf[i];
            case 26:
                return new mqf[i];
            case 27:
                return new atf[i];
            case 28:
                return new mtf[i];
            default:
                return new otf[i];
        }
    }
}
