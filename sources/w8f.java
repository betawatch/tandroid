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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w8f implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ w8f(byte b) {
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
                int z3 = llf.z(parcel);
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
                            latLng = (LatLng) llf.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = llf.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = llf.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = llf.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = llf.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = llf.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = llf.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = llf.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = llf.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = llf.r(parcel, readInt);
                            break;
                        case '\f':
                            f = llf.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = llf.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = llf.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = llf.r(parcel, readInt);
                            break;
                        default:
                            llf.y(parcel, readInt);
                            break;
                    }
                }
                llf.m(parcel, z3);
                oy6 oy6Var = new oy6();
                oy6Var.e = 0.5f;
                oy6Var.f = 1.0f;
                oy6Var.n = true;
                oy6Var.r = false;
                oy6Var.s = 0.0f;
                oy6Var.w = 0.5f;
                oy6Var.x = 0.0f;
                oy6Var.y = 1.0f;
                oy6Var.a = latLng;
                oy6Var.b = str;
                oy6Var.c = str2;
                if (iBinder == null) {
                    oy6Var.d = null;
                } else {
                    oy6Var.d = new pm0(m68.T(iBinder), (byte) 0);
                }
                oy6Var.e = f3;
                oy6Var.f = f4;
                oy6Var.h = z4;
                oy6Var.n = z5;
                oy6Var.r = z6;
                oy6Var.s = f5;
                oy6Var.w = f;
                oy6Var.x = f6;
                oy6Var.y = f2;
                oy6Var.H = f7;
                return oy6Var;
            case 1:
                int z7 = llf.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = llf.u(parcel, readInt2);
                    } else if (c != 3) {
                        llf.y(parcel, readInt2);
                    } else {
                        z8 = llf.n(parcel, readInt2);
                    }
                }
                llf.m(parcel, z7);
                return new n3f(i2, z8);
            case 2:
                int z9 = llf.z(parcel);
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
                            str9 = llf.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = llf.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = llf.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = llf.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = llf.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = llf.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = llf.h(parcel, readInt3);
                            break;
                        default:
                            llf.y(parcel, readInt3);
                            break;
                    }
                }
                llf.m(parcel, z9);
                ph0 ph0Var = new ph0();
                ph0Var.a = str9;
                ph0Var.b = str3;
                ph0Var.c = str4;
                ph0Var.d = str5;
                ph0Var.e = str6;
                ph0Var.f = str7;
                ph0Var.h = str8;
                return ph0Var;
            case 3:
                int z10 = llf.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = llf.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = llf.h(parcel, readInt4);
                            break;
                        case 4:
                            d = llf.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = llf.h(parcel, readInt4);
                            break;
                        case 6:
                            j = llf.w(parcel, readInt4);
                            break;
                        case 7:
                            i = llf.u(parcel, readInt4);
                            break;
                        default:
                            llf.y(parcel, readInt4);
                            break;
                    }
                }
                llf.m(parcel, z10);
                rv6 rv6Var = new rv6();
                rv6Var.a = i11;
                rv6Var.b = str11;
                rv6Var.c = d;
                rv6Var.d = str10;
                rv6Var.e = j;
                rv6Var.f = i;
                return rv6Var;
            case 4:
                int z11 = llf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = llf.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        llf.y(parcel, readInt5);
                    } else {
                        bArr = llf.b(parcel, readInt5);
                    }
                }
                llf.m(parcel, z11);
                return new q3f(z2, bArr == null ? null : v1f.o(bArr.length, bArr));
            case 5:
                int z12 = llf.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = llf.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        llf.y(parcel, readInt6);
                    } else {
                        z13 = llf.n(parcel, readInt6);
                    }
                }
                llf.m(parcel, z12);
                ejf ejfVar = new ejf();
                ejfVar.a = i10;
                ejfVar.b = z13;
                return ejfVar;
            case 6:
                int z14 = llf.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        llf.y(parcel, readInt7);
                    } else {
                        bArr2 = llf.b(parcel, readInt7);
                    }
                }
                llf.m(parcel, z14);
                return new v8f(bArr2);
            case 7:
                int z15 = llf.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = llf.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        llf.y(parcel, readInt8);
                    } else {
                        f8 = llf.s(parcel, readInt8);
                    }
                }
                llf.m(parcel, z15);
                return new oh8(i9, f8);
            case 8:
                int z16 = llf.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = llf.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) llf.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) llf.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = llf.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        llf.y(parcel, readInt9);
                    } else {
                        bArr3 = llf.b(parcel, readInt9);
                    }
                }
                llf.m(parcel, z16);
                f9a f9aVar = new f9a();
                f9aVar.a = str12;
                f9aVar.b = dataHolder;
                f9aVar.c = parcelFileDescriptor;
                f9aVar.d = j;
                f9aVar.e = bArr3;
                return f9aVar;
            case 9:
                int z17 = llf.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = llf.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        llf.y(parcel, readInt10);
                    } else {
                        d2 = llf.q(parcel, readInt10);
                    }
                }
                llf.m(parcel, z17);
                oh0 oh0Var = new oh0();
                oh0Var.a = d;
                oh0Var.b = d2;
                return oh0Var;
            case 10:
                int z18 = llf.z(parcel);
                rv6 rv6Var2 = null;
                zac zacVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = llf.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        rv6Var2 = (rv6) llf.g(parcel, readInt11, rv6.CREATOR);
                    } else if (c7 != 5) {
                        llf.y(parcel, readInt11);
                    } else {
                        zacVar = (zac) llf.g(parcel, readInt11, zac.CREATOR);
                    }
                }
                llf.m(parcel, z18);
                qv6 qv6Var = new qv6();
                qv6Var.a = str13;
                qv6Var.b = rv6Var2;
                qv6Var.c = zacVar;
                return qv6Var;
            case 11:
                int z19 = llf.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = llf.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = llf.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        llf.y(parcel, readInt12);
                    } else {
                        str14 = llf.h(parcel, readInt12);
                    }
                }
                llf.m(parcel, z19);
                return new y8f(b, b2, str14);
            case 12:
                int z20 = llf.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = llf.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = llf.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = llf.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = llf.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        llf.y(parcel, readInt13);
                    } else {
                        bArr8 = llf.b(parcel, readInt13);
                    }
                }
                llf.m(parcel, z20);
                return new u70(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = llf.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = llf.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = llf.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        llf.y(parcel, readInt14);
                    } else {
                        str16 = llf.h(parcel, readInt14);
                    }
                }
                llf.m(parcel, z21);
                return new a9f(str17, str15, str16);
            case 14:
                int z22 = llf.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = llf.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = llf.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = llf.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        llf.y(parcel, readInt15);
                    } else {
                        i13 = llf.u(parcel, readInt15);
                    }
                }
                llf.m(parcel, z22);
                return new vdf(i8, i12, f9, i13);
            case 15:
                int z23 = llf.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = llf.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        llf.y(parcel, readInt16);
                    } else {
                        str18 = llf.h(parcel, readInt16);
                    }
                }
                llf.m(parcel, z23);
                rh0 rh0Var = new rh0();
                rh0Var.a = str19;
                rh0Var.b = str18;
                return rh0Var;
            case 16:
                int z24 = llf.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = llf.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        llf.y(parcel, readInt17);
                    } else {
                        str20 = llf.h(parcel, readInt17);
                    }
                }
                llf.m(parcel, z24);
                p4c p4cVar = new p4c();
                p4cVar.a = str21;
                p4cVar.b = str20;
                return p4cVar;
            case 17:
                int z25 = llf.z(parcel);
                ng4[] ng4VarArr = null;
                vx2 vx2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = llf.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        ng4VarArr = (ng4[]) llf.k(parcel, readInt18, ng4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = llf.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        llf.y(parcel, readInt18);
                    } else {
                        vx2Var = (vx2) llf.g(parcel, readInt18, vx2.CREATOR);
                    }
                }
                llf.m(parcel, z25);
                cef cefVar = new cef();
                cefVar.a = bundle;
                cefVar.b = ng4VarArr;
                cefVar.c = i7;
                cefVar.d = vx2Var;
                return cefVar;
            case 18:
                int z26 = llf.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = llf.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = llf.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = llf.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        llf.y(parcel, readInt19);
                    } else {
                        strArr = llf.i(parcel, readInt19);
                    }
                }
                llf.m(parcel, z26);
                return new v70(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = llf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        llf.y(parcel, readInt20);
                    } else {
                        z = llf.n(parcel, readInt20);
                    }
                }
                llf.m(parcel, z27);
                return new gef(z);
            case 20:
                int z28 = llf.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        llf.y(parcel, readInt21);
                    } else {
                        bArr12 = llf.b(parcel, readInt21);
                    }
                }
                llf.m(parcel, z28);
                return new fjf(bArr12);
            case 21:
                int z29 = llf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = llf.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        llf.y(parcel, readInt22);
                    } else {
                        str22 = llf.h(parcel, readInt22);
                    }
                }
                llf.m(parcel, z29);
                qh0 qh0Var = new qh0();
                qh0Var.a = i6;
                qh0Var.b = str22;
                return qh0Var;
            case 22:
                int z30 = llf.z(parcel);
                String str23 = null;
                xyd xydVar = null;
                String str24 = null;
                lwd lwdVar = null;
                lwd lwdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                w36[] w36VarArr = null;
                xi8 xi8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = llf.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = llf.h(parcel, readInt23);
                            break;
                        case 4:
                            xydVar = (xyd) llf.g(parcel, readInt23, xyd.CREATOR);
                            break;
                        case 5:
                            str24 = llf.h(parcel, readInt23);
                            break;
                        case 6:
                            lwdVar = (lwd) llf.g(parcel, readInt23, lwd.CREATOR);
                            break;
                        case 7:
                            lwdVar2 = (lwd) llf.g(parcel, readInt23, lwd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = llf.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) llf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) llf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            w36VarArr = (w36[]) llf.k(parcel, readInt23, w36.CREATOR);
                            break;
                        case '\f':
                            xi8Var = (xi8) llf.g(parcel, readInt23, xi8.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt23);
                            break;
                    }
                }
                llf.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = xydVar;
                fullWallet.d = str24;
                fullWallet.e = lwdVar;
                fullWallet.f = lwdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = w36VarArr;
                fullWallet.w = xi8Var;
                return fullWallet;
            case 23:
                int z31 = llf.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = llf.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        llf.y(parcel, readInt24);
                    } else {
                        j2 = llf.w(parcel, readInt24);
                    }
                }
                llf.m(parcel, z31);
                zac zacVar2 = new zac();
                zacVar2.a = j;
                zacVar2.b = j2;
                return zacVar2;
            case 24:
                int z32 = llf.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                n3a n3aVar = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            n3aVar = (n3a) llf.g(parcel, readInt25, n3a.CREATOR);
                            break;
                        case 2:
                            z33 = llf.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = llf.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = llf.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = llf.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = llf.d(parcel, readInt25);
                            break;
                        default:
                            llf.y(parcel, readInt25);
                            break;
                    }
                }
                llf.m(parcel, z32);
                return new vx2(n3aVar, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = llf.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = llf.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = llf.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        llf.y(parcel, readInt26);
                    } else {
                        i15 = llf.u(parcel, readInt26);
                    }
                }
                llf.m(parcel, z35);
                return new w70(i5, i15, str26);
            case 26:
                int z36 = llf.z(parcel);
                u3g u3gVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = llf.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        u3gVar = (u3g) llf.g(parcel, readInt27, u3g.CREATOR);
                    } else if (c19 == 4) {
                        i = llf.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        llf.y(parcel, readInt27);
                    } else {
                        bArr13 = llf.b(parcel, readInt27);
                    }
                }
                llf.m(parcel, z36);
                return new kjf(str27, u3gVar, i, bArr13);
            case 27:
                int z37 = llf.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = llf.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = llf.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        llf.y(parcel, readInt28);
                    } else {
                        i4 = llf.u(parcel, readInt28);
                    }
                }
                llf.m(parcel, z37);
                th0 th0Var = new th0();
                th0Var.a = str29;
                th0Var.b = str28;
                th0Var.c = i4;
                return th0Var;
            case 28:
                int z38 = llf.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = llf.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = llf.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = llf.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        llf.y(parcel, readInt29);
                    } else {
                        i16 = llf.u(parcel, readInt29);
                    }
                }
                llf.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = llf.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = llf.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        llf.y(parcel, readInt30);
                    } else {
                        str30 = llf.h(parcel, readInt30);
                    }
                }
                llf.m(parcel, z39);
                ruc rucVar = new ruc();
                rucVar.a = str31;
                rucVar.b = str30;
                return rucVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new oy6[i];
            case 1:
                return new n3f[i];
            case 2:
                return new ph0[i];
            case 3:
                return new rv6[i];
            case 4:
                return new q3f[i];
            case 5:
                return new ejf[i];
            case 6:
                return new v8f[i];
            case 7:
                return new oh8[i];
            case 8:
                return new f9a[i];
            case 9:
                return new oh0[i];
            case 10:
                return new qv6[i];
            case 11:
                return new y8f[i];
            case 12:
                return new u70[i];
            case 13:
                return new a9f[i];
            case 14:
                return new vdf[i];
            case 15:
                return new rh0[i];
            case 16:
                return new p4c[i];
            case 17:
                return new cef[i];
            case 18:
                return new v70[i];
            case 19:
                return new gef[i];
            case 20:
                return new fjf[i];
            case 21:
                return new qh0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new zac[i];
            case 24:
                return new vx2[i];
            case 25:
                return new w70[i];
            case 26:
                return new kjf[i];
            case 27:
                return new th0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new ruc[i];
        }
    }
}
