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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zcf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ zcf(byte b) {
        this.a = b;
    }

    public static void a(yy4 yy4Var, Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = yy4Var.a;
        q6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = yy4Var.b;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = yy4Var.c;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        q6f.l(parcel, 4, yy4Var.d);
        q6f.f(parcel, 5, yy4Var.e);
        q6f.o(parcel, 6, yy4Var.f, i);
        q6f.b(parcel, 7, yy4Var.h);
        q6f.k(parcel, 8, yy4Var.n, i);
        q6f.o(parcel, 10, yy4Var.r, i);
        q6f.o(parcel, 11, yy4Var.s, i);
        boolean z = yy4Var.w;
        q6f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = yy4Var.x;
        q6f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = yy4Var.y;
        q6f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q6f.l(parcel, 15, yy4Var.E);
        q6f.s(parcel, r);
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
                int z = p6f.z(parcel);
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
                            i = p6f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = p6f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = p6f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = p6f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = p6f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = p6f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = p6f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = p6f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = p6f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = p6f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = p6f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = p6f.h(parcel, readInt);
                            break;
                        default:
                            p6f.y(parcel, readInt);
                            break;
                    }
                }
                p6f.m(parcel, z);
                return new j9f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = p6f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = yy4.F;
                ab4[] ab4VarArr = yy4.G;
                ab4[] ab4VarArr2 = ab4VarArr;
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
                            i2 = p6f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = p6f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = p6f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = p6f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = p6f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) p6f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = p6f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) p6f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            p6f.y(parcel, readInt2);
                            break;
                        case '\n':
                            ab4VarArr = (ab4[]) p6f.k(parcel, readInt2, ab4.CREATOR);
                            break;
                        case 11:
                            ab4VarArr2 = (ab4[]) p6f.k(parcel, readInt2, ab4.CREATOR);
                            break;
                        case '\f':
                            z3 = p6f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = p6f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = p6f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = p6f.h(parcel, readInt2);
                            break;
                    }
                }
                p6f.m(parcel, z2);
                return new yy4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, ab4VarArr, ab4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = p6f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = p6f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = p6f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = p6f.h(parcel, readInt3);
                    } else if (c != 5) {
                        p6f.y(parcel, readInt3);
                    } else {
                        str18 = p6f.h(parcel, readInt3);
                    }
                }
                p6f.m(parcel, z5);
                return new c60(str, bool, str17, str18);
            case 3:
                int z6 = p6f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        p6f.y(parcel, readInt4);
                    } else {
                        i6 = p6f.u(parcel, readInt4);
                    }
                }
                p6f.m(parcel, z6);
                return new l9f(i6);
            case 4:
                int z7 = p6f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        p6f.y(parcel, readInt5);
                    } else {
                        bArr = p6f.b(parcel, readInt5);
                    }
                }
                p6f.m(parcel, z7);
                return new xcf(bArr);
            case 5:
                int z8 = p6f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = p6f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        p6f.y(parcel, readInt6);
                    } else {
                        str19 = p6f.h(parcel, readInt6);
                    }
                }
                p6f.m(parcel, z8);
                vf0 vf0Var = new vf0();
                vf0Var.a = str7;
                vf0Var.b = str19;
                return vf0Var;
            case 6:
                int z9 = p6f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = p6f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        p6f.y(parcel, readInt7);
                    } else {
                        bundle = p6f.a(parcel, readInt7);
                    }
                }
                p6f.m(parcel, z9);
                return new tcf(i7, bundle);
            case 7:
                int z10 = p6f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                m66 m66Var = null;
                ke1 ke1Var = null;
                ArrayList arrayList6 = null;
                zze zzeVar = null;
                l9f l9fVar = null;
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
                            str20 = p6f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = p6f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = p6f.n(parcel, readInt8);
                            break;
                        case 5:
                            m66Var = (m66) p6f.g(parcel, readInt8, m66.CREATOR);
                            break;
                        case 6:
                            z12 = p6f.n(parcel, readInt8);
                            break;
                        case 7:
                            ke1Var = (ke1) p6f.g(parcel, readInt8, ke1.CREATOR);
                            break;
                        case '\b':
                            z13 = p6f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = p6f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = p6f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = p6f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = p6f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = p6f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = p6f.n(parcel, readInt8);
                            break;
                        case 15:
                            p6f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = p6f.n(parcel, readInt8);
                            break;
                        case 17:
                            zzeVar = (zze) p6f.g(parcel, readInt8, zze.CREATOR);
                            break;
                        case 18:
                            l9fVar = (l9f) p6f.g(parcel, readInt8, l9f.CREATOR);
                            break;
                        default:
                            p6f.y(parcel, readInt8);
                            break;
                    }
                }
                p6f.m(parcel, z10);
                return new me1(str20, arrayList5, z11, m66Var, z12, ke1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, zzeVar, l9fVar);
            case 8:
                int z19 = p6f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = p6f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = p6f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        p6f.y(parcel, readInt9);
                    } else {
                        i8 = p6f.u(parcel, readInt9);
                    }
                }
                p6f.m(parcel, z19);
                hv5 hv5Var = new hv5();
                hv5Var.a = str6;
                hv5Var.b = str21;
                hv5Var.c = i8;
                return hv5Var;
            case 9:
                int z20 = p6f.z(parcel);
                String str22 = null;
                czb czbVar = null;
                gic gicVar = null;
                gic gicVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = p6f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = p6f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        czbVar = (czb) p6f.g(parcel, readInt10, czb.CREATOR);
                    } else if (c5 == 5) {
                        gicVar = (gic) p6f.g(parcel, readInt10, gic.CREATOR);
                    } else if (c5 != 6) {
                        p6f.y(parcel, readInt10);
                    } else {
                        gicVar2 = (gic) p6f.g(parcel, readInt10, gic.CREATOR);
                    }
                }
                p6f.m(parcel, z20);
                d1d d1dVar = new d1d();
                d1dVar.a = str5;
                d1dVar.b = str22;
                d1dVar.c = czbVar;
                d1dVar.d = gicVar;
                d1dVar.e = gicVar2;
                return d1dVar;
            case 10:
                int z21 = p6f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = p6f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = p6f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = p6f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        p6f.y(parcel, readInt11);
                    } else {
                        i9 = p6f.u(parcel, readInt11);
                    }
                }
                p6f.m(parcel, z21);
                return new ajf(f, i9, str4, str23);
            case 11:
                int z22 = p6f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = p6f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        p6f.y(parcel, readInt12);
                    } else {
                        i10 = p6f.u(parcel, readInt12);
                    }
                }
                p6f.m(parcel, z22);
                return new fjf(f, i10);
            case 12:
                int z23 = p6f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) p6f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = p6f.l(parcel, readInt13, kuf.CREATOR);
                    } else if (c8 != 3) {
                        p6f.y(parcel, readInt13);
                    } else {
                        strArr2 = p6f.i(parcel, readInt13);
                    }
                }
                p6f.m(parcel, z23);
                thf thfVar = new thf();
                thfVar.a = status;
                thfVar.b = arrayList7;
                thfVar.c = strArr2;
                return thfVar;
            case 13:
                int z24 = p6f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        p6f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) p6f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                p6f.m(parcel, z24);
                return new xhf(pendingIntent);
            case 14:
                int z25 = p6f.z(parcel);
                String str24 = null;
                String str25 = null;
                xye xyeVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                tpf tpfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = p6f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = p6f.h(parcel, readInt15);
                            break;
                        case 3:
                            xyeVar = (xye) p6f.g(parcel, readInt15, xye.CREATOR);
                            break;
                        case 4:
                            str26 = p6f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = p6f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = p6f.s(parcel, readInt15);
                            break;
                        case 7:
                            tpfVar = (tpf) p6f.g(parcel, readInt15, tpf.CREATOR);
                            break;
                        default:
                            p6f.y(parcel, readInt15);
                            break;
                    }
                }
                p6f.m(parcel, z25);
                return new yhf(str24, str25, xyeVar, str26, str27, f2, tpfVar);
            case 15:
                try {
                    return s61.a(parcel.readInt());
                } catch (r61 e) {
                    xob.d(e);
                    return null;
                }
            case 16:
                int z26 = p6f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = p6f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            p6f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = p6f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = p6f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = p6f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = p6f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = p6f.h(parcel, readInt16);
                            break;
                    }
                }
                p6f.m(parcel, z26);
                ux5 ux5Var = new ux5();
                ux5Var.a = arrayList4;
                ux5Var.b = str28;
                ux5Var.c = str29;
                ux5Var.d = arrayList8;
                ux5Var.e = z27;
                ux5Var.f = str30;
                return ux5Var;
            case 17:
                int z28 = p6f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = p6f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = p6f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) p6f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        p6f.y(parcel, readInt17);
                    } else {
                        bArr2 = p6f.b(parcel, readInt17);
                    }
                }
                p6f.m(parcel, z28);
                cmf cmfVar = new cmf();
                cmfVar.a = strArr;
                cmfVar.b = iArr;
                cmfVar.c = remoteViews;
                cmfVar.d = bArr2;
                return cmfVar;
            case 18:
                int z29 = p6f.z(parcel);
                xye xyeVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = p6f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = p6f.l(parcel, readInt18, yhf.CREATOR);
                    } else if (c10 != 3) {
                        p6f.y(parcel, readInt18);
                    } else {
                        xyeVar2 = (xye) p6f.g(parcel, readInt18, xye.CREATOR);
                    }
                }
                p6f.m(parcel, z29);
                return new dmf(i11, arrayList3, xyeVar2);
            case 19:
                int z30 = p6f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = p6f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = p6f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = p6f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        p6f.y(parcel, readInt19);
                    } else {
                        bArr5 = p6f.b(parcel, readInt19);
                    }
                }
                p6f.m(parcel, z30);
                return new imf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = p6f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                czb czbVar2 = null;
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
                sm6 sm6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    czb czbVar3 = czbVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = p6f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = p6f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = p6f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = p6f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = p6f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = p6f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = p6f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = p6f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = p6f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = p6f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = p6f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = p6f.l(parcel, readInt20, d1d.CREATOR);
                            break;
                        case 14:
                            czbVar2 = (czb) p6f.g(parcel, readInt20, czb.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = p6f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = p6f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = p6f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = p6f.l(parcel, readInt20, g36.CREATOR);
                            break;
                        case 19:
                            z32 = p6f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = p6f.l(parcel, readInt20, gic.CREATOR);
                            break;
                        case 21:
                            arrayList15 = p6f.l(parcel, readInt20, wsb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = p6f.l(parcel, readInt20, gic.CREATOR);
                            break;
                        case 23:
                            sm6Var = (sm6) p6f.g(parcel, readInt20, sm6.CREATOR);
                            break;
                        default:
                            p6f.y(parcel, readInt20);
                            break;
                    }
                    czbVar2 = czbVar3;
                }
                p6f.m(parcel, z31);
                um6 um6Var = new um6();
                um6Var.a = str3;
                um6Var.b = str35;
                um6Var.c = str36;
                um6Var.d = str37;
                um6Var.e = str38;
                um6Var.f = str39;
                um6Var.h = str33;
                um6Var.n = str32;
                um6Var.r = str31;
                um6Var.s = str34;
                um6Var.w = i12;
                um6Var.x = arrayList9;
                um6Var.y = czbVar2;
                um6Var.E = arrayList12;
                um6Var.F = str40;
                um6Var.G = str41;
                um6Var.H = arrayList13;
                um6Var.I = z32;
                um6Var.J = arrayList14;
                um6Var.K = arrayList15;
                um6Var.L = arrayList16;
                um6Var.M = sm6Var;
                return um6Var;
            case 21:
                int z33 = p6f.z(parcel);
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
                yuf yufVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = p6f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = p6f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = p6f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = p6f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = p6f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = p6f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = p6f.l(parcel, readInt21, r5d.CREATOR);
                            break;
                        case '\t':
                            i15 = p6f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = p6f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = p6f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = p6f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = p6f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = p6f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = p6f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = p6f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = p6f.n(parcel, readInt21);
                            break;
                        case 18:
                            yufVar = (yuf) p6f.g(parcel, readInt21, yuf.CREATOR);
                            break;
                        case 19:
                            num = p6f.v(parcel, readInt21);
                            break;
                        default:
                            p6f.y(parcel, readInt21);
                            break;
                    }
                }
                p6f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, yufVar, num);
            case 22:
                int z35 = p6f.z(parcel);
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
                            str51 = p6f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = p6f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = p6f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = p6f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = p6f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = p6f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = p6f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = p6f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = p6f.u(parcel, readInt22);
                            break;
                        default:
                            p6f.y(parcel, readInt22);
                            break;
                    }
                }
                p6f.m(parcel, z35);
                return new bof(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = p6f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                uhd uhdVar = null;
                uhd uhdVar2 = null;
                um6[] um6VarArr = null;
                nx7[] nx7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                hv5[] hv5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = p6f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = p6f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = p6f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = p6f.h(parcel, readInt23);
                            break;
                        case 6:
                            uhdVar = (uhd) p6f.g(parcel, readInt23, uhd.CREATOR);
                            break;
                        case 7:
                            uhdVar2 = (uhd) p6f.g(parcel, readInt23, uhd.CREATOR);
                            break;
                        case '\b':
                            um6VarArr = (um6[]) p6f.k(parcel, readInt23, um6.CREATOR);
                            break;
                        case '\t':
                            nx7VarArr = (nx7[]) p6f.k(parcel, readInt23, nx7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) p6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) p6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            hv5VarArr = (hv5[]) p6f.k(parcel, readInt23, hv5.CREATOR);
                            break;
                        default:
                            p6f.y(parcel, readInt23);
                            break;
                    }
                }
                p6f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = uhdVar;
                maskedWallet.f = uhdVar2;
                maskedWallet.h = um6VarArr;
                maskedWallet.n = nx7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = hv5VarArr;
                return maskedWallet;
            case 24:
                int z39 = p6f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = p6f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        p6f.y(parcel, readInt24);
                    } else {
                        arrayList2 = p6f.j(parcel, readInt24);
                    }
                }
                p6f.m(parcel, z39);
                return new tpf(arrayList2, z40);
            case 25:
                int z41 = p6f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        p6f.y(parcel, readInt25);
                    } else {
                        arrayList = p6f.l(parcel, readInt25, imf.CREATOR);
                    }
                }
                p6f.m(parcel, z41);
                return new upf(arrayList);
            case 26:
                int z42 = p6f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                tcf[] tcfVarArr = null;
                String str60 = null;
                esf esfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = p6f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = p6f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = p6f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = p6f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = p6f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = p6f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = p6f.h(parcel, readInt26);
                                break;
                            case 7:
                                tcfVarArr = (tcf[]) p6f.k(parcel, readInt26, tcf.CREATOR);
                                break;
                            default:
                                p6f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        esfVar = (esf) p6f.g(parcel, readInt26, esf.CREATOR);
                    }
                }
                p6f.m(parcel, z42);
                return new npf(str57, str58, z43, i20, z44, str59, tcfVarArr, str60, esfVar);
            case 27:
                int z45 = p6f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = p6f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = p6f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = p6f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = p6f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        p6f.y(parcel, readInt27);
                    } else {
                        j2 = p6f.w(parcel, readInt27);
                    }
                }
                p6f.m(parcel, z45);
                return new bsf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = p6f.z(parcel);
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
                            int x = p6f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) p6f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = p6f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = p6f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = p6f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = p6f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = p6f.u(parcel, readInt28);
                            break;
                        default:
                            p6f.y(parcel, readInt28);
                            break;
                    }
                }
                p6f.m(parcel, z46);
                return new nsf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = p6f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = p6f.l(parcel, readInt29, nsf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = p6f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) p6f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        p6f.y(parcel, readInt29);
                    } else {
                        int x3 = p6f.x(parcel, readInt29);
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
                p6f.m(parcel, z47);
                return new psf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new j9f[i];
            case 1:
                return new yy4[i];
            case 2:
                return new c60[i];
            case 3:
                return new l9f[i];
            case 4:
                return new xcf[i];
            case 5:
                return new vf0[i];
            case 6:
                return new tcf[i];
            case 7:
                return new me1[i];
            case 8:
                return new hv5[i];
            case 9:
                return new d1d[i];
            case 10:
                return new ajf[i];
            case 11:
                return new fjf[i];
            case 12:
                return new thf[i];
            case 13:
                return new xhf[i];
            case 14:
                return new yhf[i];
            case 15:
                return new s61[i];
            case 16:
                return new ux5[i];
            case 17:
                return new cmf[i];
            case 18:
                return new dmf[i];
            case 19:
                return new imf[i];
            case 20:
                return new um6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new bof[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new tpf[i];
            case 25:
                return new upf[i];
            case 26:
                return new npf[i];
            case 27:
                return new bsf[i];
            case 28:
                return new nsf[i];
            default:
                return new psf[i];
        }
    }
}
