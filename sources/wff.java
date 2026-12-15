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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wff implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wff(byte b) {
        this.a = b;
    }

    public static void a(zz4 zz4Var, Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = zz4Var.a;
        q9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = zz4Var.b;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = zz4Var.c;
        q9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        q9f.l(parcel, 4, zz4Var.d);
        q9f.f(parcel, 5, zz4Var.e);
        q9f.o(parcel, 6, zz4Var.f, i);
        q9f.b(parcel, 7, zz4Var.h);
        q9f.k(parcel, 8, zz4Var.n, i);
        q9f.o(parcel, 10, zz4Var.r, i);
        q9f.o(parcel, 11, zz4Var.s, i);
        boolean z = zz4Var.w;
        q9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = zz4Var.x;
        q9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = zz4Var.y;
        q9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q9f.l(parcel, 15, zz4Var.E);
        q9f.s(parcel, r);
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
                int z = p9f.z(parcel);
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
                            i = p9f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = p9f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = p9f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = p9f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = p9f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = p9f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = p9f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = p9f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = p9f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = p9f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = p9f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = p9f.h(parcel, readInt);
                            break;
                        default:
                            p9f.y(parcel, readInt);
                            break;
                    }
                }
                p9f.m(parcel, z);
                return new gcf(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = p9f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = zz4.F;
                yb4[] yb4VarArr = zz4.G;
                yb4[] yb4VarArr2 = yb4VarArr;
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
                            i2 = p9f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = p9f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = p9f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = p9f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = p9f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) p9f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = p9f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) p9f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            p9f.y(parcel, readInt2);
                            break;
                        case '\n':
                            yb4VarArr = (yb4[]) p9f.k(parcel, readInt2, yb4.CREATOR);
                            break;
                        case 11:
                            yb4VarArr2 = (yb4[]) p9f.k(parcel, readInt2, yb4.CREATOR);
                            break;
                        case '\f':
                            z3 = p9f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = p9f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = p9f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = p9f.h(parcel, readInt2);
                            break;
                    }
                }
                p9f.m(parcel, z2);
                return new zz4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, yb4VarArr, yb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = p9f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = p9f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = p9f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = p9f.h(parcel, readInt3);
                    } else if (c != 5) {
                        p9f.y(parcel, readInt3);
                    } else {
                        str18 = p9f.h(parcel, readInt3);
                    }
                }
                p9f.m(parcel, z5);
                return new n60(str, bool, str17, str18);
            case 3:
                int z6 = p9f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        p9f.y(parcel, readInt4);
                    } else {
                        i6 = p9f.u(parcel, readInt4);
                    }
                }
                p9f.m(parcel, z6);
                return new icf(i6);
            case 4:
                int z7 = p9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        p9f.y(parcel, readInt5);
                    } else {
                        bArr = p9f.b(parcel, readInt5);
                    }
                }
                p9f.m(parcel, z7);
                return new uff(bArr);
            case 5:
                int z8 = p9f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = p9f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        p9f.y(parcel, readInt6);
                    } else {
                        str19 = p9f.h(parcel, readInt6);
                    }
                }
                p9f.m(parcel, z8);
                gg0 gg0Var = new gg0();
                gg0Var.a = str7;
                gg0Var.b = str19;
                return gg0Var;
            case 6:
                int z9 = p9f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = p9f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        p9f.y(parcel, readInt7);
                    } else {
                        bundle = p9f.a(parcel, readInt7);
                    }
                }
                p9f.m(parcel, z9);
                return new qff(i7, bundle);
            case 7:
                int z10 = p9f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                x86 x86Var = null;
                xe1 xe1Var = null;
                ArrayList arrayList6 = null;
                v2f v2fVar = null;
                icf icfVar = null;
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
                            str20 = p9f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = p9f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = p9f.n(parcel, readInt8);
                            break;
                        case 5:
                            x86Var = (x86) p9f.g(parcel, readInt8, x86.CREATOR);
                            break;
                        case 6:
                            z12 = p9f.n(parcel, readInt8);
                            break;
                        case 7:
                            xe1Var = (xe1) p9f.g(parcel, readInt8, xe1.CREATOR);
                            break;
                        case '\b':
                            z13 = p9f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = p9f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = p9f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = p9f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = p9f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = p9f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = p9f.n(parcel, readInt8);
                            break;
                        case 15:
                            p9f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = p9f.n(parcel, readInt8);
                            break;
                        case 17:
                            v2fVar = (v2f) p9f.g(parcel, readInt8, v2f.CREATOR);
                            break;
                        case 18:
                            icfVar = (icf) p9f.g(parcel, readInt8, icf.CREATOR);
                            break;
                        default:
                            p9f.y(parcel, readInt8);
                            break;
                    }
                }
                p9f.m(parcel, z10);
                return new ze1(str20, arrayList5, z11, x86Var, z12, xe1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, v2fVar, icfVar);
            case 8:
                int z19 = p9f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = p9f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = p9f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        p9f.y(parcel, readInt9);
                    } else {
                        i8 = p9f.u(parcel, readInt9);
                    }
                }
                p9f.m(parcel, z19);
                px5 px5Var = new px5();
                px5Var.a = str6;
                px5Var.b = str21;
                px5Var.c = i8;
                return px5Var;
            case 9:
                int z20 = p9f.z(parcel);
                String str22 = null;
                a2c a2cVar = null;
                alc alcVar = null;
                alc alcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = p9f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = p9f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        a2cVar = (a2c) p9f.g(parcel, readInt10, a2c.CREATOR);
                    } else if (c5 == 5) {
                        alcVar = (alc) p9f.g(parcel, readInt10, alc.CREATOR);
                    } else if (c5 != 6) {
                        p9f.y(parcel, readInt10);
                    } else {
                        alcVar2 = (alc) p9f.g(parcel, readInt10, alc.CREATOR);
                    }
                }
                p9f.m(parcel, z20);
                c4d c4dVar = new c4d();
                c4dVar.a = str5;
                c4dVar.b = str22;
                c4dVar.c = a2cVar;
                c4dVar.d = alcVar;
                c4dVar.e = alcVar2;
                return c4dVar;
            case 10:
                int z21 = p9f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = p9f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = p9f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = p9f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        p9f.y(parcel, readInt11);
                    } else {
                        i9 = p9f.u(parcel, readInt11);
                    }
                }
                p9f.m(parcel, z21);
                return new xlf(f, i9, str4, str23);
            case 11:
                int z22 = p9f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = p9f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        p9f.y(parcel, readInt12);
                    } else {
                        i10 = p9f.u(parcel, readInt12);
                    }
                }
                p9f.m(parcel, z22);
                return new cmf(f, i10);
            case 12:
                int z23 = p9f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) p9f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = p9f.l(parcel, readInt13, hxf.CREATOR);
                    } else if (c8 != 3) {
                        p9f.y(parcel, readInt13);
                    } else {
                        strArr2 = p9f.i(parcel, readInt13);
                    }
                }
                p9f.m(parcel, z23);
                qkf qkfVar = new qkf();
                qkfVar.a = status;
                qkfVar.b = arrayList7;
                qkfVar.c = strArr2;
                return qkfVar;
            case 13:
                int z24 = p9f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        p9f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) p9f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                p9f.m(parcel, z24);
                return new ukf(pendingIntent);
            case 14:
                int z25 = p9f.z(parcel);
                String str24 = null;
                String str25 = null;
                t1f t1fVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                rsf rsfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = p9f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = p9f.h(parcel, readInt15);
                            break;
                        case 3:
                            t1fVar = (t1f) p9f.g(parcel, readInt15, t1f.CREATOR);
                            break;
                        case 4:
                            str26 = p9f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = p9f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = p9f.s(parcel, readInt15);
                            break;
                        case 7:
                            rsfVar = (rsf) p9f.g(parcel, readInt15, rsf.CREATOR);
                            break;
                        default:
                            p9f.y(parcel, readInt15);
                            break;
                    }
                }
                p9f.m(parcel, z25);
                return new vkf(str24, str25, t1fVar, str26, str27, f2, rsfVar);
            case 15:
                try {
                    return f71.a(parcel.readInt());
                } catch (e71 e) {
                    vrb.c(e);
                    return null;
                }
            case 16:
                int z26 = p9f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = p9f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            p9f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = p9f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = p9f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = p9f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = p9f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = p9f.h(parcel, readInt16);
                            break;
                    }
                }
                p9f.m(parcel, z26);
                d06 d06Var = new d06();
                d06Var.a = arrayList4;
                d06Var.b = str28;
                d06Var.c = str29;
                d06Var.d = arrayList8;
                d06Var.e = z27;
                d06Var.f = str30;
                return d06Var;
            case 17:
                int z28 = p9f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = p9f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = p9f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) p9f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        p9f.y(parcel, readInt17);
                    } else {
                        bArr2 = p9f.b(parcel, readInt17);
                    }
                }
                p9f.m(parcel, z28);
                zof zofVar = new zof();
                zofVar.a = strArr;
                zofVar.b = iArr;
                zofVar.c = remoteViews;
                zofVar.d = bArr2;
                return zofVar;
            case 18:
                int z29 = p9f.z(parcel);
                t1f t1fVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = p9f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = p9f.l(parcel, readInt18, vkf.CREATOR);
                    } else if (c10 != 3) {
                        p9f.y(parcel, readInt18);
                    } else {
                        t1fVar2 = (t1f) p9f.g(parcel, readInt18, t1f.CREATOR);
                    }
                }
                p9f.m(parcel, z29);
                return new apf(i11, arrayList3, t1fVar2);
            case 19:
                int z30 = p9f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = p9f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = p9f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = p9f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        p9f.y(parcel, readInt19);
                    } else {
                        bArr5 = p9f.b(parcel, readInt19);
                    }
                }
                p9f.m(parcel, z30);
                return new fpf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = p9f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                a2c a2cVar2 = null;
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
                dp6 dp6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    a2c a2cVar3 = a2cVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = p9f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = p9f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = p9f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = p9f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = p9f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = p9f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = p9f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = p9f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = p9f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = p9f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = p9f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = p9f.l(parcel, readInt20, c4d.CREATOR);
                            break;
                        case 14:
                            a2cVar2 = (a2c) p9f.g(parcel, readInt20, a2c.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = p9f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = p9f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = p9f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = p9f.l(parcel, readInt20, p56.CREATOR);
                            break;
                        case 19:
                            z32 = p9f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = p9f.l(parcel, readInt20, alc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = p9f.l(parcel, readInt20, tvb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = p9f.l(parcel, readInt20, alc.CREATOR);
                            break;
                        case 23:
                            dp6Var = (dp6) p9f.g(parcel, readInt20, dp6.CREATOR);
                            break;
                        default:
                            p9f.y(parcel, readInt20);
                            break;
                    }
                    a2cVar2 = a2cVar3;
                }
                p9f.m(parcel, z31);
                fp6 fp6Var = new fp6();
                fp6Var.a = str3;
                fp6Var.b = str35;
                fp6Var.c = str36;
                fp6Var.d = str37;
                fp6Var.e = str38;
                fp6Var.f = str39;
                fp6Var.h = str33;
                fp6Var.n = str32;
                fp6Var.r = str31;
                fp6Var.s = str34;
                fp6Var.w = i12;
                fp6Var.x = arrayList9;
                fp6Var.y = a2cVar2;
                fp6Var.E = arrayList12;
                fp6Var.F = str40;
                fp6Var.G = str41;
                fp6Var.H = arrayList13;
                fp6Var.I = z32;
                fp6Var.J = arrayList14;
                fp6Var.K = arrayList15;
                fp6Var.L = arrayList16;
                fp6Var.M = dp6Var;
                return fp6Var;
            case 21:
                int z33 = p9f.z(parcel);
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
                vxf vxfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = p9f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = p9f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = p9f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = p9f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = p9f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = p9f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = p9f.l(parcel, readInt21, q8d.CREATOR);
                            break;
                        case '\t':
                            i15 = p9f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = p9f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = p9f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = p9f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = p9f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = p9f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = p9f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = p9f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = p9f.n(parcel, readInt21);
                            break;
                        case 18:
                            vxfVar = (vxf) p9f.g(parcel, readInt21, vxf.CREATOR);
                            break;
                        case 19:
                            num = p9f.v(parcel, readInt21);
                            break;
                        default:
                            p9f.y(parcel, readInt21);
                            break;
                    }
                }
                p9f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, vxfVar, num);
            case 22:
                int z35 = p9f.z(parcel);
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
                            str51 = p9f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = p9f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = p9f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = p9f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = p9f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = p9f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = p9f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = p9f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = p9f.u(parcel, readInt22);
                            break;
                        default:
                            p9f.y(parcel, readInt22);
                            break;
                    }
                }
                p9f.m(parcel, z35);
                return new zqf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = p9f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                skd skdVar = null;
                skd skdVar2 = null;
                fp6[] fp6VarArr = null;
                rz7[] rz7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                px5[] px5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = p9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = p9f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = p9f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = p9f.h(parcel, readInt23);
                            break;
                        case 6:
                            skdVar = (skd) p9f.g(parcel, readInt23, skd.CREATOR);
                            break;
                        case 7:
                            skdVar2 = (skd) p9f.g(parcel, readInt23, skd.CREATOR);
                            break;
                        case '\b':
                            fp6VarArr = (fp6[]) p9f.k(parcel, readInt23, fp6.CREATOR);
                            break;
                        case '\t':
                            rz7VarArr = (rz7[]) p9f.k(parcel, readInt23, rz7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) p9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) p9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            px5VarArr = (px5[]) p9f.k(parcel, readInt23, px5.CREATOR);
                            break;
                        default:
                            p9f.y(parcel, readInt23);
                            break;
                    }
                }
                p9f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = skdVar;
                maskedWallet.f = skdVar2;
                maskedWallet.h = fp6VarArr;
                maskedWallet.n = rz7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = px5VarArr;
                return maskedWallet;
            case 24:
                int z39 = p9f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = p9f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        p9f.y(parcel, readInt24);
                    } else {
                        arrayList2 = p9f.j(parcel, readInt24);
                    }
                }
                p9f.m(parcel, z39);
                return new rsf(arrayList2, z40);
            case 25:
                int z41 = p9f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        p9f.y(parcel, readInt25);
                    } else {
                        arrayList = p9f.l(parcel, readInt25, fpf.CREATOR);
                    }
                }
                p9f.m(parcel, z41);
                return new ssf(arrayList);
            case 26:
                int z42 = p9f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                qff[] qffVarArr = null;
                String str60 = null;
                cvf cvfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = p9f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = p9f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = p9f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = p9f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = p9f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = p9f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = p9f.h(parcel, readInt26);
                                break;
                            case 7:
                                qffVarArr = (qff[]) p9f.k(parcel, readInt26, qff.CREATOR);
                                break;
                            default:
                                p9f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        cvfVar = (cvf) p9f.g(parcel, readInt26, cvf.CREATOR);
                    }
                }
                p9f.m(parcel, z42);
                return new lsf(str57, str58, z43, i20, z44, str59, qffVarArr, str60, cvfVar);
            case 27:
                int z45 = p9f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = p9f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = p9f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = p9f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = p9f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        p9f.y(parcel, readInt27);
                    } else {
                        j2 = p9f.w(parcel, readInt27);
                    }
                }
                p9f.m(parcel, z45);
                return new zuf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = p9f.z(parcel);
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
                            int x = p9f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) p9f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = p9f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = p9f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = p9f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = p9f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = p9f.u(parcel, readInt28);
                            break;
                        default:
                            p9f.y(parcel, readInt28);
                            break;
                    }
                }
                p9f.m(parcel, z46);
                return new lvf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = p9f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = p9f.l(parcel, readInt29, lvf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = p9f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) p9f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        p9f.y(parcel, readInt29);
                    } else {
                        int x3 = p9f.x(parcel, readInt29);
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
                p9f.m(parcel, z47);
                return new nvf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new gcf[i];
            case 1:
                return new zz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new icf[i];
            case 4:
                return new uff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new qff[i];
            case 7:
                return new ze1[i];
            case 8:
                return new px5[i];
            case 9:
                return new c4d[i];
            case 10:
                return new xlf[i];
            case 11:
                return new cmf[i];
            case 12:
                return new qkf[i];
            case 13:
                return new ukf[i];
            case 14:
                return new vkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new d06[i];
            case 17:
                return new zof[i];
            case 18:
                return new apf[i];
            case 19:
                return new fpf[i];
            case 20:
                return new fp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new zqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new rsf[i];
            case 25:
                return new ssf[i];
            case 26:
                return new lsf[i];
            case 27:
                return new zuf[i];
            case 28:
                return new lvf[i];
            default:
                return new nvf[i];
        }
    }
}
