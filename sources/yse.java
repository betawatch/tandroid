// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yse implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ yse(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        double d = 0.0d;
        int i = -1;
        long j = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        byte b = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z2 = false;
        int i11 = 0;
        switch (this.a) {
            case 0:
                int z3 = u4f.z(parcel);
                float f = 0.5f;
                float f2 = 1.0f;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                LatLng latLng = null;
                String str = null;
                String str2 = null;
                IBinder iBinder = null;
                float f3 = 0.0f;
                float f4 = 0.0f;
                float f5 = 0.0f;
                float f6 = 0.0f;
                float f7 = 0.0f;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            latLng = (LatLng) u4f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = u4f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = u4f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = u4f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = u4f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = u4f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = u4f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = u4f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = u4f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = u4f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = u4f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = u4f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = u4f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = u4f.r(parcel, readInt);
                            break;
                        default:
                            u4f.y(parcel, readInt);
                            break;
                    }
                }
                u4f.m(parcel, z3);
                ep6 ep6Var = new ep6();
                ep6Var.e = 0.5f;
                ep6Var.f = 1.0f;
                ep6Var.n = true;
                ep6Var.r = false;
                ep6Var.s = 0.0f;
                ep6Var.w = 0.5f;
                ep6Var.x = 0.0f;
                ep6Var.y = 1.0f;
                ep6Var.a = latLng;
                ep6Var.b = str;
                ep6Var.c = str2;
                if (iBinder == null) {
                    ep6Var.d = null;
                } else {
                    ep6Var.d = new ls9(zv7.T(iBinder));
                }
                ep6Var.e = f3;
                ep6Var.f = f4;
                ep6Var.h = z4;
                ep6Var.n = z5;
                ep6Var.r = z6;
                ep6Var.s = f5;
                ep6Var.w = f;
                ep6Var.x = f6;
                ep6Var.y = f2;
                ep6Var.E = f7;
                return ep6Var;
            case 1:
                int z7 = u4f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = u4f.u(parcel, readInt2);
                    } else if (c != 3) {
                        u4f.y(parcel, readInt2);
                    } else {
                        z8 = u4f.n(parcel, readInt2);
                    }
                }
                u4f.m(parcel, z7);
                return new pne(i2, z8);
            case 2:
                int z9 = u4f.z(parcel);
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                String str9 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            str9 = u4f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = u4f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = u4f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = u4f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = u4f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = u4f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = u4f.h(parcel, readInt3);
                            break;
                        default:
                            u4f.y(parcel, readInt3);
                            break;
                    }
                }
                u4f.m(parcel, z9);
                sf0 sf0Var = new sf0();
                sf0Var.a = str9;
                sf0Var.b = str3;
                sf0Var.c = str4;
                sf0Var.d = str5;
                sf0Var.e = str6;
                sf0Var.f = str7;
                sf0Var.h = str8;
                return sf0Var;
            case 3:
                int z10 = u4f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = u4f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = u4f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = u4f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = u4f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = u4f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = u4f.u(parcel, readInt4);
                            break;
                        default:
                            u4f.y(parcel, readInt4);
                            break;
                    }
                }
                u4f.m(parcel, z10);
                jm6 jm6Var = new jm6();
                jm6Var.a = i11;
                jm6Var.b = str11;
                jm6Var.c = d;
                jm6Var.d = str10;
                jm6Var.e = j;
                jm6Var.f = i;
                return jm6Var;
            case 4:
                int z11 = u4f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = u4f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        u4f.y(parcel, readInt5);
                    } else {
                        bArr = u4f.b(parcel, readInt5);
                    }
                }
                u4f.m(parcel, z11);
                return new sne(z2, bArr == null ? null : xle.o(bArr.length, bArr));
            case 5:
                int z12 = u4f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = u4f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        u4f.y(parcel, readInt6);
                    } else {
                        z13 = u4f.n(parcel, readInt6);
                    }
                }
                u4f.m(parcel, z12);
                g3f g3fVar = new g3f();
                g3fVar.a = i10;
                g3fVar.b = z13;
                return g3fVar;
            case 6:
                int z14 = u4f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        u4f.y(parcel, readInt7);
                    } else {
                        bArr2 = u4f.b(parcel, readInt7);
                    }
                }
                u4f.m(parcel, z14);
                return new xse(bArr2);
            case 7:
                int z15 = u4f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = u4f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        u4f.y(parcel, readInt8);
                    } else {
                        f8 = u4f.s(parcel, readInt8);
                    }
                }
                u4f.m(parcel, z15);
                return new s68(i9, f8);
            case 8:
                int z16 = u4f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = u4f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) u4f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) u4f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = u4f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        u4f.y(parcel, readInt9);
                    } else {
                        bArr3 = u4f.b(parcel, readInt9);
                    }
                }
                u4f.m(parcel, z16);
                px9 px9Var = new px9();
                px9Var.a = str12;
                px9Var.b = dataHolder;
                px9Var.c = parcelFileDescriptor;
                px9Var.d = j;
                px9Var.e = bArr3;
                return px9Var;
            case 9:
                int z17 = u4f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = u4f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        u4f.y(parcel, readInt10);
                    } else {
                        d2 = u4f.q(parcel, readInt10);
                    }
                }
                u4f.m(parcel, z17);
                rf0 rf0Var = new rf0();
                rf0Var.a = d;
                rf0Var.b = d2;
                return rf0Var;
            case 10:
                int z18 = u4f.z(parcel);
                jm6 jm6Var2 = null;
                lxb lxbVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = u4f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        jm6Var2 = (jm6) u4f.g(parcel, readInt11, jm6.CREATOR);
                    } else if (c7 != 5) {
                        u4f.y(parcel, readInt11);
                    } else {
                        lxbVar = (lxb) u4f.g(parcel, readInt11, lxb.CREATOR);
                    }
                }
                u4f.m(parcel, z18);
                im6 im6Var = new im6();
                im6Var.a = str13;
                im6Var.b = jm6Var2;
                im6Var.c = lxbVar;
                return im6Var;
            case 11:
                int z19 = u4f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = u4f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = u4f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        u4f.y(parcel, readInt12);
                    } else {
                        str14 = u4f.h(parcel, readInt12);
                    }
                }
                u4f.m(parcel, z19);
                return new ate(b, b2, str14);
            case 12:
                int z20 = u4f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = u4f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = u4f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = u4f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = u4f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        u4f.y(parcel, readInt13);
                    } else {
                        bArr8 = u4f.b(parcel, readInt13);
                    }
                }
                u4f.m(parcel, z20);
                return new y50(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = u4f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = u4f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = u4f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        u4f.y(parcel, readInt14);
                    } else {
                        str16 = u4f.h(parcel, readInt14);
                    }
                }
                u4f.m(parcel, z21);
                return new cte(str17, str15, str16);
            case 14:
                int z22 = u4f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = u4f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = u4f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = u4f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        u4f.y(parcel, readInt15);
                    } else {
                        i13 = u4f.u(parcel, readInt15);
                    }
                }
                u4f.m(parcel, z22);
                return new xxe(i8, i12, f9, i13);
            case 15:
                int z23 = u4f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = u4f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        u4f.y(parcel, readInt16);
                    } else {
                        str18 = u4f.h(parcel, readInt16);
                    }
                }
                u4f.m(parcel, z23);
                uf0 uf0Var = new uf0();
                uf0Var.a = str19;
                uf0Var.b = str18;
                return uf0Var;
            case 16:
                int z24 = u4f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = u4f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        u4f.y(parcel, readInt17);
                    } else {
                        str20 = u4f.h(parcel, readInt17);
                    }
                }
                u4f.m(parcel, z24);
                jrb jrbVar = new jrb();
                jrbVar.a = str21;
                jrbVar.b = str20;
                return jrbVar;
            case 17:
                int z25 = u4f.z(parcel);
                bb4[] bb4VarArr = null;
                uu2 uu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = u4f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        bb4VarArr = (bb4[]) u4f.k(parcel, readInt18, bb4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = u4f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        u4f.y(parcel, readInt18);
                    } else {
                        uu2Var = (uu2) u4f.g(parcel, readInt18, uu2.CREATOR);
                    }
                }
                u4f.m(parcel, z25);
                eye eyeVar = new eye();
                eyeVar.a = bundle;
                eyeVar.b = bb4VarArr;
                eyeVar.c = i7;
                eyeVar.d = uu2Var;
                return eyeVar;
            case 18:
                int z26 = u4f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = u4f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = u4f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = u4f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        u4f.y(parcel, readInt19);
                    } else {
                        strArr = u4f.i(parcel, readInt19);
                    }
                }
                u4f.m(parcel, z26);
                return new z50(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = u4f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        u4f.y(parcel, readInt20);
                    } else {
                        z = u4f.n(parcel, readInt20);
                    }
                }
                u4f.m(parcel, z27);
                return new iye(z);
            case 20:
                int z28 = u4f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        u4f.y(parcel, readInt21);
                    } else {
                        bArr12 = u4f.b(parcel, readInt21);
                    }
                }
                u4f.m(parcel, z28);
                return new h3f(bArr12);
            case 21:
                int z29 = u4f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = u4f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        u4f.y(parcel, readInt22);
                    } else {
                        str22 = u4f.h(parcel, readInt22);
                    }
                }
                u4f.m(parcel, z29);
                tf0 tf0Var = new tf0();
                tf0Var.a = i6;
                tf0Var.b = str22;
                return tf0Var;
            case 22:
                int z30 = u4f.z(parcel);
                String str23 = null;
                vid vidVar = null;
                String str24 = null;
                fgd fgdVar = null;
                fgd fgdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                zu5[] zu5VarArr = null;
                c88 c88Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = u4f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = u4f.h(parcel, readInt23);
                            break;
                        case 4:
                            vidVar = (vid) u4f.g(parcel, readInt23, vid.CREATOR);
                            break;
                        case 5:
                            str24 = u4f.h(parcel, readInt23);
                            break;
                        case 6:
                            fgdVar = (fgd) u4f.g(parcel, readInt23, fgd.CREATOR);
                            break;
                        case 7:
                            fgdVar2 = (fgd) u4f.g(parcel, readInt23, fgd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = u4f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) u4f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) u4f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            zu5VarArr = (zu5[]) u4f.k(parcel, readInt23, zu5.CREATOR);
                            break;
                        case '\f':
                            c88Var = (c88) u4f.g(parcel, readInt23, c88.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt23);
                            break;
                    }
                }
                u4f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = vidVar;
                fullWallet.d = str24;
                fullWallet.e = fgdVar;
                fullWallet.f = fgdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = zu5VarArr;
                fullWallet.w = c88Var;
                return fullWallet;
            case 23:
                int z31 = u4f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = u4f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        u4f.y(parcel, readInt24);
                    } else {
                        j2 = u4f.w(parcel, readInt24);
                    }
                }
                u4f.m(parcel, z31);
                lxb lxbVar2 = new lxb();
                lxbVar2.a = j;
                lxbVar2.b = j2;
                return lxbVar2;
            case 24:
                int z32 = u4f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                ms9 ms9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            ms9Var = (ms9) u4f.g(parcel, readInt25, ms9.CREATOR);
                            break;
                        case 2:
                            z33 = u4f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = u4f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = u4f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = u4f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = u4f.d(parcel, readInt25);
                            break;
                        default:
                            u4f.y(parcel, readInt25);
                            break;
                    }
                }
                u4f.m(parcel, z32);
                return new uu2(ms9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = u4f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = u4f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = u4f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        u4f.y(parcel, readInt26);
                    } else {
                        i15 = u4f.u(parcel, readInt26);
                    }
                }
                u4f.m(parcel, z35);
                return new a60(i5, i15, str26);
            case 26:
                int z36 = u4f.z(parcel);
                ynf ynfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = u4f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        ynfVar = (ynf) u4f.g(parcel, readInt27, ynf.CREATOR);
                    } else if (c19 == 4) {
                        i = u4f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        u4f.y(parcel, readInt27);
                    } else {
                        bArr13 = u4f.b(parcel, readInt27);
                    }
                }
                u4f.m(parcel, z36);
                return new m3f(str27, ynfVar, i, bArr13);
            case 27:
                int z37 = u4f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = u4f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = u4f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        u4f.y(parcel, readInt28);
                    } else {
                        i4 = u4f.u(parcel, readInt28);
                    }
                }
                u4f.m(parcel, z37);
                wf0 wf0Var = new wf0();
                wf0Var.a = str29;
                wf0Var.b = str28;
                wf0Var.c = i4;
                return wf0Var;
            case 28:
                int z38 = u4f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = u4f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = u4f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = u4f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        u4f.y(parcel, readInt29);
                    } else {
                        i16 = u4f.u(parcel, readInt29);
                    }
                }
                u4f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = u4f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = u4f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        u4f.y(parcel, readInt30);
                    } else {
                        str30 = u4f.h(parcel, readInt30);
                    }
                }
                u4f.m(parcel, z39);
                rgc rgcVar = new rgc();
                rgcVar.a = str31;
                rgcVar.b = str30;
                return rgcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ep6[i];
            case 1:
                return new pne[i];
            case 2:
                return new sf0[i];
            case 3:
                return new jm6[i];
            case 4:
                return new sne[i];
            case 5:
                return new g3f[i];
            case 6:
                return new xse[i];
            case 7:
                return new s68[i];
            case 8:
                return new px9[i];
            case 9:
                return new rf0[i];
            case 10:
                return new im6[i];
            case 11:
                return new ate[i];
            case 12:
                return new y50[i];
            case 13:
                return new cte[i];
            case 14:
                return new xxe[i];
            case 15:
                return new uf0[i];
            case 16:
                return new jrb[i];
            case 17:
                return new eye[i];
            case 18:
                return new z50[i];
            case 19:
                return new iye[i];
            case 20:
                return new h3f[i];
            case 21:
                return new tf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new lxb[i];
            case 24:
                return new uu2[i];
            case 25:
                return new a60[i];
            case 26:
                return new m3f[i];
            case 27:
                return new wf0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new rgc[i];
        }
    }
}
