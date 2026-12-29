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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w5i implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ w5i(byte b) {
        this.a = b;
    }

    public static void a(z05 z05Var, Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = z05Var.a;
        n0i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = z05Var.b;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = z05Var.c;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(i4);
        n0i.l(parcel, 4, z05Var.d);
        n0i.f(parcel, 5, z05Var.e);
        n0i.o(parcel, 6, z05Var.f, i);
        n0i.b(parcel, 7, z05Var.h);
        n0i.k(parcel, 8, z05Var.n, i);
        n0i.o(parcel, 10, z05Var.r, i);
        n0i.o(parcel, 11, z05Var.s, i);
        boolean z = z05Var.w;
        n0i.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = z05Var.x;
        n0i.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = z05Var.y;
        n0i.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        n0i.l(parcel, 15, z05Var.H);
        n0i.s(parcel, r);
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
                int z = m0i.z(parcel);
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
                            i = m0i.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = m0i.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = m0i.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = m0i.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = m0i.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = m0i.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = m0i.h(parcel, readInt);
                            break;
                        case '\t':
                            b = m0i.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = m0i.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = m0i.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = m0i.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = m0i.h(parcel, readInt);
                            break;
                        default:
                            m0i.y(parcel, readInt);
                            break;
                    }
                }
                m0i.m(parcel, z);
                return new g2i(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = m0i.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = z05.I;
                tc4[] tc4VarArr = z05.J;
                tc4[] tc4VarArr2 = tc4VarArr;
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
                            i2 = m0i.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = m0i.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = m0i.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = m0i.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = m0i.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) m0i.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = m0i.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) m0i.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            m0i.y(parcel, readInt2);
                            break;
                        case '\n':
                            tc4VarArr = (tc4[]) m0i.k(parcel, readInt2, tc4.CREATOR);
                            break;
                        case 11:
                            tc4VarArr2 = (tc4[]) m0i.k(parcel, readInt2, tc4.CREATOR);
                            break;
                        case '\f':
                            z3 = m0i.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = m0i.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = m0i.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = m0i.h(parcel, readInt2);
                            break;
                    }
                }
                m0i.m(parcel, z2);
                return new z05(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, tc4VarArr, tc4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = m0i.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = m0i.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = m0i.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = m0i.h(parcel, readInt3);
                    } else if (c != 5) {
                        m0i.y(parcel, readInt3);
                    } else {
                        str18 = m0i.h(parcel, readInt3);
                    }
                }
                m0i.m(parcel, z5);
                return new g70(str, bool, str17, str18);
            case 3:
                int z6 = m0i.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        m0i.y(parcel, readInt4);
                    } else {
                        i6 = m0i.u(parcel, readInt4);
                    }
                }
                m0i.m(parcel, z6);
                return new j2i(i6);
            case 4:
                int z7 = m0i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        m0i.y(parcel, readInt5);
                    } else {
                        bArr = m0i.b(parcel, readInt5);
                    }
                }
                m0i.m(parcel, z7);
                return new u5i(bArr);
            case 5:
                int z8 = m0i.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = m0i.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        m0i.y(parcel, readInt6);
                    } else {
                        str19 = m0i.h(parcel, readInt6);
                    }
                }
                m0i.m(parcel, z8);
                wg0 wg0Var = new wg0();
                wg0Var.a = str7;
                wg0Var.b = str19;
                return wg0Var;
            case 6:
                int z9 = m0i.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = m0i.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        m0i.y(parcel, readInt7);
                    } else {
                        bundle = m0i.a(parcel, readInt7);
                    }
                }
                m0i.m(parcel, z9);
                return new q5i(i7, bundle);
            case 7:
                int z10 = m0i.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                e96 e96Var = null;
                af1 af1Var = null;
                ArrayList arrayList6 = null;
                wsh wshVar = null;
                j2i j2iVar = null;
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
                            str20 = m0i.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = m0i.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = m0i.n(parcel, readInt8);
                            break;
                        case 5:
                            e96Var = (e96) m0i.g(parcel, readInt8, e96.CREATOR);
                            break;
                        case 6:
                            z12 = m0i.n(parcel, readInt8);
                            break;
                        case 7:
                            af1Var = (af1) m0i.g(parcel, readInt8, af1.CREATOR);
                            break;
                        case '\b':
                            z13 = m0i.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = m0i.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = m0i.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = m0i.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = m0i.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = m0i.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = m0i.n(parcel, readInt8);
                            break;
                        case 15:
                            m0i.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = m0i.n(parcel, readInt8);
                            break;
                        case 17:
                            wshVar = (wsh) m0i.g(parcel, readInt8, wsh.CREATOR);
                            break;
                        case 18:
                            j2iVar = (j2i) m0i.g(parcel, readInt8, j2i.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt8);
                            break;
                    }
                }
                m0i.m(parcel, z10);
                return new cf1(str20, arrayList5, z11, e96Var, z12, af1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, wshVar, j2iVar);
            case 8:
                int z19 = m0i.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = m0i.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = m0i.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        m0i.y(parcel, readInt9);
                    } else {
                        i8 = m0i.u(parcel, readInt9);
                    }
                }
                m0i.m(parcel, z19);
                ey5 ey5Var = new ey5();
                ey5Var.a = str6;
                ey5Var.b = str21;
                ey5Var.c = i8;
                return ey5Var;
            case 9:
                int z20 = m0i.z(parcel);
                String str22 = null;
                rpe rpeVar = null;
                n9f n9fVar = null;
                n9f n9fVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = m0i.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = m0i.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        rpeVar = (rpe) m0i.g(parcel, readInt10, rpe.CREATOR);
                    } else if (c5 == 5) {
                        n9fVar = (n9f) m0i.g(parcel, readInt10, n9f.CREATOR);
                    } else if (c5 != 6) {
                        m0i.y(parcel, readInt10);
                    } else {
                        n9fVar2 = (n9f) m0i.g(parcel, readInt10, n9f.CREATOR);
                    }
                }
                m0i.m(parcel, z20);
                muf mufVar = new muf();
                mufVar.a = str5;
                mufVar.b = str22;
                mufVar.c = rpeVar;
                mufVar.d = n9fVar;
                mufVar.e = n9fVar2;
                return mufVar;
            case 10:
                int z21 = m0i.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = m0i.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = m0i.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = m0i.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        m0i.y(parcel, readInt11);
                    } else {
                        i9 = m0i.u(parcel, readInt11);
                    }
                }
                m0i.m(parcel, z21);
                return new ybi(f, i9, str4, str23);
            case 11:
                int z22 = m0i.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = m0i.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        m0i.y(parcel, readInt12);
                    } else {
                        i10 = m0i.u(parcel, readInt12);
                    }
                }
                m0i.m(parcel, z22);
                return new dci(f, i10);
            case 12:
                int z23 = m0i.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) m0i.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = m0i.l(parcel, readInt13, hni.CREATOR);
                    } else if (c8 != 3) {
                        m0i.y(parcel, readInt13);
                    } else {
                        strArr2 = m0i.i(parcel, readInt13);
                    }
                }
                m0i.m(parcel, z23);
                rai raiVar = new rai();
                raiVar.a = status;
                raiVar.b = arrayList7;
                raiVar.c = strArr2;
                return raiVar;
            case 13:
                int z24 = m0i.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        m0i.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) m0i.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                m0i.m(parcel, z24);
                return new vai(pendingIntent);
            case 14:
                int z25 = m0i.z(parcel);
                String str24 = null;
                String str25 = null;
                urh urhVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                rii riiVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = m0i.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = m0i.h(parcel, readInt15);
                            break;
                        case 3:
                            urhVar = (urh) m0i.g(parcel, readInt15, urh.CREATOR);
                            break;
                        case 4:
                            str26 = m0i.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = m0i.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = m0i.s(parcel, readInt15);
                            break;
                        case 7:
                            riiVar = (rii) m0i.g(parcel, readInt15, rii.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt15);
                            break;
                    }
                }
                m0i.m(parcel, z25);
                return new wai(str24, str25, urhVar, str26, str27, f2, riiVar);
            case 15:
                try {
                    return n71.a(parcel.readInt());
                } catch (m71 e) {
                    cze.i(e);
                    return null;
                }
            case 16:
                int z26 = m0i.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = m0i.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            m0i.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = m0i.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = m0i.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = m0i.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = m0i.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = m0i.h(parcel, readInt16);
                            break;
                    }
                }
                m0i.m(parcel, z26);
                p06 p06Var = new p06();
                p06Var.a = arrayList4;
                p06Var.b = str28;
                p06Var.c = str29;
                p06Var.d = arrayList8;
                p06Var.e = z27;
                p06Var.f = str30;
                return p06Var;
            case 17:
                int z28 = m0i.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = m0i.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = m0i.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) m0i.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        m0i.y(parcel, readInt17);
                    } else {
                        bArr2 = m0i.b(parcel, readInt17);
                    }
                }
                m0i.m(parcel, z28);
                zei zeiVar = new zei();
                zeiVar.a = strArr;
                zeiVar.b = iArr;
                zeiVar.c = remoteViews;
                zeiVar.d = bArr2;
                return zeiVar;
            case 18:
                int z29 = m0i.z(parcel);
                urh urhVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = m0i.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = m0i.l(parcel, readInt18, wai.CREATOR);
                    } else if (c10 != 3) {
                        m0i.y(parcel, readInt18);
                    } else {
                        urhVar2 = (urh) m0i.g(parcel, readInt18, urh.CREATOR);
                    }
                }
                m0i.m(parcel, z29);
                return new afi(i11, arrayList3, urhVar2);
            case 19:
                int z30 = m0i.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = m0i.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = m0i.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = m0i.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        m0i.y(parcel, readInt19);
                    } else {
                        bArr5 = m0i.b(parcel, readInt19);
                    }
                }
                m0i.m(parcel, z30);
                return new gfi(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = m0i.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                rpe rpeVar2 = null;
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
                zp6 zp6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    rpe rpeVar3 = rpeVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = m0i.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = m0i.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = m0i.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = m0i.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = m0i.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = m0i.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = m0i.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = m0i.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = m0i.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = m0i.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = m0i.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = m0i.l(parcel, readInt20, muf.CREATOR);
                            break;
                        case 14:
                            rpeVar2 = (rpe) m0i.g(parcel, readInt20, rpe.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = m0i.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = m0i.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = m0i.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = m0i.l(parcel, readInt20, x56.CREATOR);
                            break;
                        case 19:
                            z32 = m0i.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = m0i.l(parcel, readInt20, n9f.CREATOR);
                            break;
                        case 21:
                            arrayList15 = m0i.l(parcel, readInt20, ije.CREATOR);
                            break;
                        case 22:
                            arrayList16 = m0i.l(parcel, readInt20, n9f.CREATOR);
                            break;
                        case 23:
                            zp6Var = (zp6) m0i.g(parcel, readInt20, zp6.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt20);
                            break;
                    }
                    rpeVar2 = rpeVar3;
                }
                m0i.m(parcel, z31);
                bq6 bq6Var = new bq6();
                bq6Var.a = str3;
                bq6Var.b = str35;
                bq6Var.c = str36;
                bq6Var.d = str37;
                bq6Var.e = str38;
                bq6Var.f = str39;
                bq6Var.h = str33;
                bq6Var.n = str32;
                bq6Var.r = str31;
                bq6Var.s = str34;
                bq6Var.w = i12;
                bq6Var.x = arrayList9;
                bq6Var.y = rpeVar2;
                bq6Var.H = arrayList12;
                bq6Var.I = str40;
                bq6Var.J = str41;
                bq6Var.K = arrayList13;
                bq6Var.L = z32;
                bq6Var.M = arrayList14;
                bq6Var.N = arrayList15;
                bq6Var.O = arrayList16;
                bq6Var.P = zp6Var;
                return bq6Var;
            case 21:
                int z33 = m0i.z(parcel);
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
                vni vniVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = m0i.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = m0i.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = m0i.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = m0i.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = m0i.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = m0i.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = m0i.l(parcel, readInt21, xyf.CREATOR);
                            break;
                        case '\t':
                            i15 = m0i.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = m0i.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = m0i.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = m0i.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = m0i.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = m0i.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = m0i.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = m0i.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = m0i.n(parcel, readInt21);
                            break;
                        case 18:
                            vniVar = (vni) m0i.g(parcel, readInt21, vni.CREATOR);
                            break;
                        case 19:
                            num = m0i.v(parcel, readInt21);
                            break;
                        default:
                            m0i.y(parcel, readInt21);
                            break;
                    }
                }
                m0i.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, vniVar, num);
            case 22:
                int z35 = m0i.z(parcel);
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
                            str51 = m0i.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = m0i.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = m0i.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = m0i.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = m0i.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = m0i.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = m0i.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = m0i.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = m0i.u(parcel, readInt22);
                            break;
                        default:
                            m0i.y(parcel, readInt22);
                            break;
                    }
                }
                m0i.m(parcel, z35);
                return new zgi(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = m0i.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                bbg bbgVar = null;
                bbg bbgVar2 = null;
                bq6[] bq6VarArr = null;
                b18[] b18VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ey5[] ey5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = m0i.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = m0i.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = m0i.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = m0i.h(parcel, readInt23);
                            break;
                        case 6:
                            bbgVar = (bbg) m0i.g(parcel, readInt23, bbg.CREATOR);
                            break;
                        case 7:
                            bbgVar2 = (bbg) m0i.g(parcel, readInt23, bbg.CREATOR);
                            break;
                        case '\b':
                            bq6VarArr = (bq6[]) m0i.k(parcel, readInt23, bq6.CREATOR);
                            break;
                        case '\t':
                            b18VarArr = (b18[]) m0i.k(parcel, readInt23, b18.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) m0i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) m0i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            ey5VarArr = (ey5[]) m0i.k(parcel, readInt23, ey5.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt23);
                            break;
                    }
                }
                m0i.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = bbgVar;
                maskedWallet.f = bbgVar2;
                maskedWallet.h = bq6VarArr;
                maskedWallet.n = b18VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = ey5VarArr;
                return maskedWallet;
            case 24:
                int z39 = m0i.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = m0i.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        m0i.y(parcel, readInt24);
                    } else {
                        arrayList2 = m0i.j(parcel, readInt24);
                    }
                }
                m0i.m(parcel, z39);
                return new rii(arrayList2, z40);
            case 25:
                int z41 = m0i.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        m0i.y(parcel, readInt25);
                    } else {
                        arrayList = m0i.l(parcel, readInt25, gfi.CREATOR);
                    }
                }
                m0i.m(parcel, z41);
                return new sii(arrayList);
            case 26:
                int z42 = m0i.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                q5i[] q5iVarArr = null;
                String str60 = null;
                cli cliVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = m0i.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = m0i.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = m0i.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = m0i.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = m0i.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = m0i.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = m0i.h(parcel, readInt26);
                                break;
                            case 7:
                                q5iVarArr = (q5i[]) m0i.k(parcel, readInt26, q5i.CREATOR);
                                break;
                            default:
                                m0i.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        cliVar = (cli) m0i.g(parcel, readInt26, cli.CREATOR);
                    }
                }
                m0i.m(parcel, z42);
                return new lii(str57, str58, z43, i20, z44, str59, q5iVarArr, str60, cliVar);
            case 27:
                int z45 = m0i.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = m0i.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = m0i.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = m0i.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = m0i.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        m0i.y(parcel, readInt27);
                    } else {
                        j2 = m0i.w(parcel, readInt27);
                    }
                }
                m0i.m(parcel, z45);
                return new zki(i21, i22, i23, j2, i24);
            case 28:
                int z46 = m0i.z(parcel);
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
                            int x = m0i.x(parcel, readInt28);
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
                            bitmap = (Bitmap) m0i.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = m0i.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = m0i.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = m0i.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = m0i.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = m0i.u(parcel, readInt28);
                            break;
                        default:
                            m0i.y(parcel, readInt28);
                            break;
                    }
                }
                m0i.m(parcel, z46);
                return new lli(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = m0i.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = m0i.l(parcel, readInt29, lli.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = m0i.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) m0i.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        m0i.y(parcel, readInt29);
                    } else {
                        int x3 = m0i.x(parcel, readInt29);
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
                m0i.m(parcel, z47);
                return new nli(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g2i[i];
            case 1:
                return new z05[i];
            case 2:
                return new g70[i];
            case 3:
                return new j2i[i];
            case 4:
                return new u5i[i];
            case 5:
                return new wg0[i];
            case 6:
                return new q5i[i];
            case 7:
                return new cf1[i];
            case 8:
                return new ey5[i];
            case 9:
                return new muf[i];
            case 10:
                return new ybi[i];
            case 11:
                return new dci[i];
            case 12:
                return new rai[i];
            case 13:
                return new vai[i];
            case 14:
                return new wai[i];
            case 15:
                return new n71[i];
            case 16:
                return new p06[i];
            case 17:
                return new zei[i];
            case 18:
                return new afi[i];
            case 19:
                return new gfi[i];
            case 20:
                return new bq6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new zgi[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new rii[i];
            case 25:
                return new sii[i];
            case 26:
                return new lii[i];
            case 27:
                return new zki[i];
            case 28:
                return new lli[i];
            default:
                return new nli[i];
        }
    }
}
