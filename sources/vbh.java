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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vbh implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ vbh(byte b) {
        this.a = b;
    }

    public static void a(z45 z45Var, Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = z45Var.a;
        g6h.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = z45Var.b;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = z45Var.c;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(i4);
        g6h.l(parcel, 4, z45Var.d);
        g6h.f(parcel, 5, z45Var.e);
        g6h.o(parcel, 6, z45Var.f, i);
        g6h.b(parcel, 7, z45Var.h);
        g6h.k(parcel, 8, z45Var.n, i);
        g6h.o(parcel, 10, z45Var.r, i);
        g6h.o(parcel, 11, z45Var.s, i);
        boolean z = z45Var.w;
        g6h.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = z45Var.x;
        g6h.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = z45Var.y;
        g6h.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g6h.l(parcel, 15, z45Var.H);
        g6h.s(parcel, r);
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
                int z = e6h.z(parcel);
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
                            i = e6h.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = e6h.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = e6h.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = e6h.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = e6h.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = e6h.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = e6h.h(parcel, readInt);
                            break;
                        case '\t':
                            b = e6h.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = e6h.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = e6h.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = e6h.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = e6h.h(parcel, readInt);
                            break;
                        default:
                            e6h.y(parcel, readInt);
                            break;
                    }
                }
                e6h.m(parcel, z);
                return new g8h(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = e6h.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = z45.I;
                ig4[] ig4VarArr = z45.J;
                ig4[] ig4VarArr2 = ig4VarArr;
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
                            i2 = e6h.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = e6h.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = e6h.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = e6h.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = e6h.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) e6h.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = e6h.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) e6h.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            e6h.y(parcel, readInt2);
                            break;
                        case '\n':
                            ig4VarArr = (ig4[]) e6h.k(parcel, readInt2, ig4.CREATOR);
                            break;
                        case 11:
                            ig4VarArr2 = (ig4[]) e6h.k(parcel, readInt2, ig4.CREATOR);
                            break;
                        case '\f':
                            z3 = e6h.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = e6h.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = e6h.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = e6h.h(parcel, readInt2);
                            break;
                    }
                }
                e6h.m(parcel, z2);
                return new z45(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, ig4VarArr, ig4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = e6h.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = e6h.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = e6h.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = e6h.h(parcel, readInt3);
                    } else if (c != 5) {
                        e6h.y(parcel, readInt3);
                    } else {
                        str18 = e6h.h(parcel, readInt3);
                    }
                }
                e6h.m(parcel, z5);
                return new w70(str, bool, str17, str18);
            case 3:
                int z6 = e6h.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        e6h.y(parcel, readInt4);
                    } else {
                        i6 = e6h.u(parcel, readInt4);
                    }
                }
                e6h.m(parcel, z6);
                return new i8h(i6);
            case 4:
                int z7 = e6h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        e6h.y(parcel, readInt5);
                    } else {
                        bArr = e6h.b(parcel, readInt5);
                    }
                }
                e6h.m(parcel, z7);
                return new tbh(bArr);
            case 5:
                int z8 = e6h.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = e6h.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        e6h.y(parcel, readInt6);
                    } else {
                        str19 = e6h.h(parcel, readInt6);
                    }
                }
                e6h.m(parcel, z8);
                ph0 ph0Var = new ph0();
                ph0Var.a = str7;
                ph0Var.b = str19;
                return ph0Var;
            case 6:
                int z9 = e6h.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = e6h.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        e6h.y(parcel, readInt7);
                    } else {
                        bundle = e6h.a(parcel, readInt7);
                    }
                }
                e6h.m(parcel, z9);
                return new pbh(i7, bundle);
            case 7:
                int z10 = e6h.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                cf6 cf6Var = null;
                ig1 ig1Var = null;
                ArrayList arrayList6 = null;
                vyg vygVar = null;
                i8h i8hVar = null;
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
                            str20 = e6h.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = e6h.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = e6h.n(parcel, readInt8);
                            break;
                        case 5:
                            cf6Var = (cf6) e6h.g(parcel, readInt8, cf6.CREATOR);
                            break;
                        case 6:
                            z12 = e6h.n(parcel, readInt8);
                            break;
                        case 7:
                            ig1Var = (ig1) e6h.g(parcel, readInt8, ig1.CREATOR);
                            break;
                        case '\b':
                            z13 = e6h.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = e6h.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = e6h.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = e6h.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = e6h.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = e6h.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = e6h.n(parcel, readInt8);
                            break;
                        case 15:
                            e6h.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = e6h.n(parcel, readInt8);
                            break;
                        case 17:
                            vygVar = (vyg) e6h.g(parcel, readInt8, vyg.CREATOR);
                            break;
                        case 18:
                            i8hVar = (i8h) e6h.g(parcel, readInt8, i8h.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt8);
                            break;
                    }
                }
                e6h.m(parcel, z10);
                return new kg1(str20, arrayList5, z11, cf6Var, z12, ig1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, vygVar, i8hVar);
            case 8:
                int z19 = e6h.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = e6h.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = e6h.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        e6h.y(parcel, readInt9);
                    } else {
                        i8 = e6h.u(parcel, readInt9);
                    }
                }
                e6h.m(parcel, z19);
                r36 r36Var = new r36();
                r36Var.a = str6;
                r36Var.b = str21;
                r36Var.c = i8;
                return r36Var;
            case 9:
                int z20 = e6h.z(parcel);
                String str22 = null;
                ovd ovdVar = null;
                ffe ffeVar = null;
                ffe ffeVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = e6h.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = e6h.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        ovdVar = (ovd) e6h.g(parcel, readInt10, ovd.CREATOR);
                    } else if (c5 == 5) {
                        ffeVar = (ffe) e6h.g(parcel, readInt10, ffe.CREATOR);
                    } else if (c5 != 6) {
                        e6h.y(parcel, readInt10);
                    } else {
                        ffeVar2 = (ffe) e6h.g(parcel, readInt10, ffe.CREATOR);
                    }
                }
                e6h.m(parcel, z20);
                g0f g0fVar = new g0f();
                g0fVar.a = str5;
                g0fVar.b = str22;
                g0fVar.c = ovdVar;
                g0fVar.d = ffeVar;
                g0fVar.e = ffeVar2;
                return g0fVar;
            case 10:
                int z21 = e6h.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = e6h.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = e6h.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = e6h.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        e6h.y(parcel, readInt11);
                    } else {
                        i9 = e6h.u(parcel, readInt11);
                    }
                }
                e6h.m(parcel, z21);
                return new xhh(f, i9, str4, str23);
            case 11:
                int z22 = e6h.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = e6h.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        e6h.y(parcel, readInt12);
                    } else {
                        i10 = e6h.u(parcel, readInt12);
                    }
                }
                e6h.m(parcel, z22);
                return new bih(f, i10);
            case 12:
                int z23 = e6h.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) e6h.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = e6h.l(parcel, readInt13, gth.CREATOR);
                    } else if (c8 != 3) {
                        e6h.y(parcel, readInt13);
                    } else {
                        strArr2 = e6h.i(parcel, readInt13);
                    }
                }
                e6h.m(parcel, z23);
                qgh qghVar = new qgh();
                qghVar.a = status;
                qghVar.b = arrayList7;
                qghVar.c = strArr2;
                return qghVar;
            case 13:
                int z24 = e6h.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        e6h.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) e6h.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                e6h.m(parcel, z24);
                return new ugh(pendingIntent);
            case 14:
                int z25 = e6h.z(parcel);
                String str24 = null;
                String str25 = null;
                txg txgVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                poh pohVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = e6h.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = e6h.h(parcel, readInt15);
                            break;
                        case 3:
                            txgVar = (txg) e6h.g(parcel, readInt15, txg.CREATOR);
                            break;
                        case 4:
                            str26 = e6h.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = e6h.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = e6h.s(parcel, readInt15);
                            break;
                        case 7:
                            pohVar = (poh) e6h.g(parcel, readInt15, poh.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt15);
                            break;
                    }
                }
                e6h.m(parcel, z25);
                return new vgh(str24, str25, txgVar, str26, str27, f2, pohVar);
            case 15:
                try {
                    return q81.a(parcel.readInt());
                } catch (p81 e) {
                    zwd.j(e);
                    return null;
                }
            case 16:
                int z26 = e6h.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = e6h.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            e6h.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = e6h.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = e6h.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = e6h.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = e6h.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = e6h.h(parcel, readInt16);
                            break;
                    }
                }
                e6h.m(parcel, z26);
                g66 g66Var = new g66();
                g66Var.a = arrayList4;
                g66Var.b = str28;
                g66Var.c = str29;
                g66Var.d = arrayList8;
                g66Var.e = z27;
                g66Var.f = str30;
                return g66Var;
            case 17:
                int z28 = e6h.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = e6h.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = e6h.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) e6h.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        e6h.y(parcel, readInt17);
                    } else {
                        bArr2 = e6h.b(parcel, readInt17);
                    }
                }
                e6h.m(parcel, z28);
                ykh ykhVar = new ykh();
                ykhVar.a = strArr;
                ykhVar.b = iArr;
                ykhVar.c = remoteViews;
                ykhVar.d = bArr2;
                return ykhVar;
            case 18:
                int z29 = e6h.z(parcel);
                txg txgVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = e6h.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = e6h.l(parcel, readInt18, vgh.CREATOR);
                    } else if (c10 != 3) {
                        e6h.y(parcel, readInt18);
                    } else {
                        txgVar2 = (txg) e6h.g(parcel, readInt18, txg.CREATOR);
                    }
                }
                e6h.m(parcel, z29);
                return new zkh(i11, arrayList3, txgVar2);
            case 19:
                int z30 = e6h.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = e6h.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = e6h.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = e6h.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        e6h.y(parcel, readInt19);
                    } else {
                        bArr5 = e6h.b(parcel, readInt19);
                    }
                }
                e6h.m(parcel, z30);
                return new elh(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = e6h.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                ovd ovdVar2 = null;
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
                mv6 mv6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    ovd ovdVar3 = ovdVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = e6h.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = e6h.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = e6h.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = e6h.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = e6h.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = e6h.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = e6h.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = e6h.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = e6h.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = e6h.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = e6h.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = e6h.l(parcel, readInt20, g0f.CREATOR);
                            break;
                        case 14:
                            ovdVar2 = (ovd) e6h.g(parcel, readInt20, ovd.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = e6h.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = e6h.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = e6h.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = e6h.l(parcel, readInt20, ub6.CREATOR);
                            break;
                        case 19:
                            z32 = e6h.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = e6h.l(parcel, readInt20, ffe.CREATOR);
                            break;
                        case 21:
                            arrayList15 = e6h.l(parcel, readInt20, apd.CREATOR);
                            break;
                        case 22:
                            arrayList16 = e6h.l(parcel, readInt20, ffe.CREATOR);
                            break;
                        case 23:
                            mv6Var = (mv6) e6h.g(parcel, readInt20, mv6.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt20);
                            break;
                    }
                    ovdVar2 = ovdVar3;
                }
                e6h.m(parcel, z31);
                ov6 ov6Var = new ov6();
                ov6Var.a = str3;
                ov6Var.b = str35;
                ov6Var.c = str36;
                ov6Var.d = str37;
                ov6Var.e = str38;
                ov6Var.f = str39;
                ov6Var.h = str33;
                ov6Var.n = str32;
                ov6Var.r = str31;
                ov6Var.s = str34;
                ov6Var.w = i12;
                ov6Var.x = arrayList9;
                ov6Var.y = ovdVar2;
                ov6Var.H = arrayList12;
                ov6Var.I = str40;
                ov6Var.J = str41;
                ov6Var.K = arrayList13;
                ov6Var.L = z32;
                ov6Var.M = arrayList14;
                ov6Var.N = arrayList15;
                ov6Var.O = arrayList16;
                ov6Var.P = mv6Var;
                return ov6Var;
            case 21:
                int z33 = e6h.z(parcel);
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
                uth uthVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = e6h.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = e6h.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = e6h.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = e6h.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = e6h.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = e6h.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = e6h.l(parcel, readInt21, s4f.CREATOR);
                            break;
                        case '\t':
                            i15 = e6h.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = e6h.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = e6h.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = e6h.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = e6h.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = e6h.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = e6h.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = e6h.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = e6h.n(parcel, readInt21);
                            break;
                        case 18:
                            uthVar = (uth) e6h.g(parcel, readInt21, uth.CREATOR);
                            break;
                        case 19:
                            num = e6h.v(parcel, readInt21);
                            break;
                        default:
                            e6h.y(parcel, readInt21);
                            break;
                    }
                }
                e6h.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, uthVar, num);
            case 22:
                int z35 = e6h.z(parcel);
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
                            str51 = e6h.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = e6h.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = e6h.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = e6h.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = e6h.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = e6h.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = e6h.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = e6h.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = e6h.u(parcel, readInt22);
                            break;
                        default:
                            e6h.y(parcel, readInt22);
                            break;
                    }
                }
                e6h.m(parcel, z35);
                return new xmh(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = e6h.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                bhf bhfVar = null;
                bhf bhfVar2 = null;
                ov6[] ov6VarArr = null;
                c78[] c78VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                r36[] r36VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = e6h.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = e6h.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = e6h.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = e6h.h(parcel, readInt23);
                            break;
                        case 6:
                            bhfVar = (bhf) e6h.g(parcel, readInt23, bhf.CREATOR);
                            break;
                        case 7:
                            bhfVar2 = (bhf) e6h.g(parcel, readInt23, bhf.CREATOR);
                            break;
                        case '\b':
                            ov6VarArr = (ov6[]) e6h.k(parcel, readInt23, ov6.CREATOR);
                            break;
                        case '\t':
                            c78VarArr = (c78[]) e6h.k(parcel, readInt23, c78.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) e6h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) e6h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            r36VarArr = (r36[]) e6h.k(parcel, readInt23, r36.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt23);
                            break;
                    }
                }
                e6h.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = bhfVar;
                maskedWallet.f = bhfVar2;
                maskedWallet.h = ov6VarArr;
                maskedWallet.n = c78VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = r36VarArr;
                return maskedWallet;
            case 24:
                int z39 = e6h.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = e6h.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        e6h.y(parcel, readInt24);
                    } else {
                        arrayList2 = e6h.j(parcel, readInt24);
                    }
                }
                e6h.m(parcel, z39);
                return new poh(arrayList2, z40);
            case 25:
                int z41 = e6h.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        e6h.y(parcel, readInt25);
                    } else {
                        arrayList = e6h.l(parcel, readInt25, elh.CREATOR);
                    }
                }
                e6h.m(parcel, z41);
                return new qoh(arrayList);
            case 26:
                int z42 = e6h.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                pbh[] pbhVarArr = null;
                String str60 = null;
                brh brhVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = e6h.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = e6h.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = e6h.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = e6h.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = e6h.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = e6h.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = e6h.h(parcel, readInt26);
                                break;
                            case 7:
                                pbhVarArr = (pbh[]) e6h.k(parcel, readInt26, pbh.CREATOR);
                                break;
                            default:
                                e6h.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        brhVar = (brh) e6h.g(parcel, readInt26, brh.CREATOR);
                    }
                }
                e6h.m(parcel, z42);
                return new joh(str57, str58, z43, i20, z44, str59, pbhVarArr, str60, brhVar);
            case 27:
                int z45 = e6h.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = e6h.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = e6h.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = e6h.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = e6h.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        e6h.y(parcel, readInt27);
                    } else {
                        j2 = e6h.w(parcel, readInt27);
                    }
                }
                e6h.m(parcel, z45);
                return new yqh(i21, i22, i23, j2, i24);
            case 28:
                int z46 = e6h.z(parcel);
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
                            int x = e6h.x(parcel, readInt28);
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
                            bitmap = (Bitmap) e6h.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = e6h.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = e6h.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = e6h.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = e6h.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = e6h.u(parcel, readInt28);
                            break;
                        default:
                            e6h.y(parcel, readInt28);
                            break;
                    }
                }
                e6h.m(parcel, z46);
                return new krh(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = e6h.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = e6h.l(parcel, readInt29, krh.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = e6h.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) e6h.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        e6h.y(parcel, readInt29);
                    } else {
                        int x3 = e6h.x(parcel, readInt29);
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
                e6h.m(parcel, z47);
                return new mrh(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g8h[i];
            case 1:
                return new z45[i];
            case 2:
                return new w70[i];
            case 3:
                return new i8h[i];
            case 4:
                return new tbh[i];
            case 5:
                return new ph0[i];
            case 6:
                return new pbh[i];
            case 7:
                return new kg1[i];
            case 8:
                return new r36[i];
            case 9:
                return new g0f[i];
            case 10:
                return new xhh[i];
            case 11:
                return new bih[i];
            case 12:
                return new qgh[i];
            case 13:
                return new ugh[i];
            case 14:
                return new vgh[i];
            case 15:
                return new q81[i];
            case 16:
                return new g66[i];
            case 17:
                return new ykh[i];
            case 18:
                return new zkh[i];
            case 19:
                return new elh[i];
            case 20:
                return new ov6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new xmh[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new poh[i];
            case 25:
                return new qoh[i];
            case 26:
                return new joh[i];
            case 27:
                return new yqh[i];
            case 28:
                return new krh[i];
            default:
                return new mrh[i];
        }
    }
}
