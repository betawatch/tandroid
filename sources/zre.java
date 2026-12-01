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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zre implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ zre(byte b) {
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
                int z3 = w3f.z(parcel);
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
                            latLng = (LatLng) w3f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = w3f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = w3f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = w3f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = w3f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = w3f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = w3f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = w3f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = w3f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = w3f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = w3f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = w3f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = w3f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = w3f.r(parcel, readInt);
                            break;
                        default:
                            w3f.y(parcel, readInt);
                            break;
                    }
                }
                w3f.m(parcel, z3);
                ko6 ko6Var = new ko6();
                ko6Var.e = 0.5f;
                ko6Var.f = 1.0f;
                ko6Var.n = true;
                ko6Var.r = false;
                ko6Var.s = 0.0f;
                ko6Var.w = 0.5f;
                ko6Var.x = 0.0f;
                ko6Var.y = 1.0f;
                ko6Var.a = latLng;
                ko6Var.b = str;
                ko6Var.c = str2;
                if (iBinder == null) {
                    ko6Var.d = null;
                } else {
                    ko6Var.d = new tr9(iv7.T(iBinder));
                }
                ko6Var.e = f3;
                ko6Var.f = f4;
                ko6Var.h = z4;
                ko6Var.n = z5;
                ko6Var.r = z6;
                ko6Var.s = f5;
                ko6Var.w = f;
                ko6Var.x = f6;
                ko6Var.y = f2;
                ko6Var.E = f7;
                return ko6Var;
            case 1:
                int z7 = w3f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = w3f.u(parcel, readInt2);
                    } else if (c != 3) {
                        w3f.y(parcel, readInt2);
                    } else {
                        z8 = w3f.n(parcel, readInt2);
                    }
                }
                w3f.m(parcel, z7);
                return new qme(i2, z8);
            case 2:
                int z9 = w3f.z(parcel);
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
                            str9 = w3f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = w3f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = w3f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = w3f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = w3f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = w3f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = w3f.h(parcel, readInt3);
                            break;
                        default:
                            w3f.y(parcel, readInt3);
                            break;
                    }
                }
                w3f.m(parcel, z9);
                ef0 ef0Var = new ef0();
                ef0Var.a = str9;
                ef0Var.b = str3;
                ef0Var.c = str4;
                ef0Var.d = str5;
                ef0Var.e = str6;
                ef0Var.f = str7;
                ef0Var.h = str8;
                return ef0Var;
            case 3:
                int z10 = w3f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = w3f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = w3f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = w3f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = w3f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = w3f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = w3f.u(parcel, readInt4);
                            break;
                        default:
                            w3f.y(parcel, readInt4);
                            break;
                    }
                }
                w3f.m(parcel, z10);
                ol6 ol6Var = new ol6();
                ol6Var.a = i11;
                ol6Var.b = str11;
                ol6Var.c = d;
                ol6Var.d = str10;
                ol6Var.e = j;
                ol6Var.f = i;
                return ol6Var;
            case 4:
                int z11 = w3f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = w3f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        w3f.y(parcel, readInt5);
                    } else {
                        bArr = w3f.b(parcel, readInt5);
                    }
                }
                w3f.m(parcel, z11);
                return new tme(z2, bArr == null ? null : yke.o(bArr.length, bArr));
            case 5:
                int z12 = w3f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = w3f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        w3f.y(parcel, readInt6);
                    } else {
                        z13 = w3f.n(parcel, readInt6);
                    }
                }
                w3f.m(parcel, z12);
                i2f i2fVar = new i2f();
                i2fVar.a = i10;
                i2fVar.b = z13;
                return i2fVar;
            case 6:
                int z14 = w3f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        w3f.y(parcel, readInt7);
                    } else {
                        bArr2 = w3f.b(parcel, readInt7);
                    }
                }
                w3f.m(parcel, z14);
                return new yre(bArr2);
            case 7:
                int z15 = w3f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = w3f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        w3f.y(parcel, readInt8);
                    } else {
                        f8 = w3f.s(parcel, readInt8);
                    }
                }
                w3f.m(parcel, z15);
                return new a68(i9, f8);
            case 8:
                int z16 = w3f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = w3f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) w3f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) w3f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = w3f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        w3f.y(parcel, readInt9);
                    } else {
                        bArr3 = w3f.b(parcel, readInt9);
                    }
                }
                w3f.m(parcel, z16);
                yw9 yw9Var = new yw9();
                yw9Var.a = str12;
                yw9Var.b = dataHolder;
                yw9Var.c = parcelFileDescriptor;
                yw9Var.d = j;
                yw9Var.e = bArr3;
                return yw9Var;
            case 9:
                int z17 = w3f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = w3f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        w3f.y(parcel, readInt10);
                    } else {
                        d2 = w3f.q(parcel, readInt10);
                    }
                }
                w3f.m(parcel, z17);
                df0 df0Var = new df0();
                df0Var.a = d;
                df0Var.b = d2;
                return df0Var;
            case 10:
                int z18 = w3f.z(parcel);
                ol6 ol6Var2 = null;
                rwb rwbVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = w3f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        ol6Var2 = (ol6) w3f.g(parcel, readInt11, ol6.CREATOR);
                    } else if (c7 != 5) {
                        w3f.y(parcel, readInt11);
                    } else {
                        rwbVar = (rwb) w3f.g(parcel, readInt11, rwb.CREATOR);
                    }
                }
                w3f.m(parcel, z18);
                nl6 nl6Var = new nl6();
                nl6Var.a = str13;
                nl6Var.b = ol6Var2;
                nl6Var.c = rwbVar;
                return nl6Var;
            case 11:
                int z19 = w3f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = w3f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = w3f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        w3f.y(parcel, readInt12);
                    } else {
                        str14 = w3f.h(parcel, readInt12);
                    }
                }
                w3f.m(parcel, z19);
                return new bse(b, b2, str14);
            case 12:
                int z20 = w3f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = w3f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = w3f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = w3f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = w3f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        w3f.y(parcel, readInt13);
                    } else {
                        bArr8 = w3f.b(parcel, readInt13);
                    }
                }
                w3f.m(parcel, z20);
                return new k50(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = w3f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = w3f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = w3f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        w3f.y(parcel, readInt14);
                    } else {
                        str16 = w3f.h(parcel, readInt14);
                    }
                }
                w3f.m(parcel, z21);
                return new dse(str17, str15, str16);
            case 14:
                int z22 = w3f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = w3f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = w3f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = w3f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        w3f.y(parcel, readInt15);
                    } else {
                        i13 = w3f.u(parcel, readInt15);
                    }
                }
                w3f.m(parcel, z22);
                return new zwe(i8, i12, f9, i13);
            case 15:
                int z23 = w3f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = w3f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        w3f.y(parcel, readInt16);
                    } else {
                        str18 = w3f.h(parcel, readInt16);
                    }
                }
                w3f.m(parcel, z23);
                gf0 gf0Var = new gf0();
                gf0Var.a = str19;
                gf0Var.b = str18;
                return gf0Var;
            case 16:
                int z24 = w3f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = w3f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        w3f.y(parcel, readInt17);
                    } else {
                        str20 = w3f.h(parcel, readInt17);
                    }
                }
                w3f.m(parcel, z24);
                oqb oqbVar = new oqb();
                oqbVar.a = str21;
                oqbVar.b = str20;
                return oqbVar;
            case 17:
                int z25 = w3f.z(parcel);
                ha4[] ha4VarArr = null;
                bu2 bu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = w3f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        ha4VarArr = (ha4[]) w3f.k(parcel, readInt18, ha4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = w3f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        w3f.y(parcel, readInt18);
                    } else {
                        bu2Var = (bu2) w3f.g(parcel, readInt18, bu2.CREATOR);
                    }
                }
                w3f.m(parcel, z25);
                gxe gxeVar = new gxe();
                gxeVar.a = bundle;
                gxeVar.b = ha4VarArr;
                gxeVar.c = i7;
                gxeVar.d = bu2Var;
                return gxeVar;
            case 18:
                int z26 = w3f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = w3f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = w3f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = w3f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        w3f.y(parcel, readInt19);
                    } else {
                        strArr = w3f.i(parcel, readInt19);
                    }
                }
                w3f.m(parcel, z26);
                return new l50(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = w3f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        w3f.y(parcel, readInt20);
                    } else {
                        z = w3f.n(parcel, readInt20);
                    }
                }
                w3f.m(parcel, z27);
                return new kxe(z);
            case 20:
                int z28 = w3f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        w3f.y(parcel, readInt21);
                    } else {
                        bArr12 = w3f.b(parcel, readInt21);
                    }
                }
                w3f.m(parcel, z28);
                return new j2f(bArr12);
            case 21:
                int z29 = w3f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = w3f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        w3f.y(parcel, readInt22);
                    } else {
                        str22 = w3f.h(parcel, readInt22);
                    }
                }
                w3f.m(parcel, z29);
                ff0 ff0Var = new ff0();
                ff0Var.a = i6;
                ff0Var.b = str22;
                return ff0Var;
            case 22:
                int z30 = w3f.z(parcel);
                String str23 = null;
                whd whdVar = null;
                String str24 = null;
                gfd gfdVar = null;
                gfd gfdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                eu5[] eu5VarArr = null;
                l78 l78Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = w3f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = w3f.h(parcel, readInt23);
                            break;
                        case 4:
                            whdVar = (whd) w3f.g(parcel, readInt23, whd.CREATOR);
                            break;
                        case 5:
                            str24 = w3f.h(parcel, readInt23);
                            break;
                        case 6:
                            gfdVar = (gfd) w3f.g(parcel, readInt23, gfd.CREATOR);
                            break;
                        case 7:
                            gfdVar2 = (gfd) w3f.g(parcel, readInt23, gfd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = w3f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) w3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) w3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            eu5VarArr = (eu5[]) w3f.k(parcel, readInt23, eu5.CREATOR);
                            break;
                        case '\f':
                            l78Var = (l78) w3f.g(parcel, readInt23, l78.CREATOR);
                            break;
                        default:
                            w3f.y(parcel, readInt23);
                            break;
                    }
                }
                w3f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = whdVar;
                fullWallet.d = str24;
                fullWallet.e = gfdVar;
                fullWallet.f = gfdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = eu5VarArr;
                fullWallet.w = l78Var;
                return fullWallet;
            case 23:
                int z31 = w3f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = w3f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        w3f.y(parcel, readInt24);
                    } else {
                        j2 = w3f.w(parcel, readInt24);
                    }
                }
                w3f.m(parcel, z31);
                rwb rwbVar2 = new rwb();
                rwbVar2.a = j;
                rwbVar2.b = j2;
                return rwbVar2;
            case 24:
                int z32 = w3f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                ur9 ur9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            ur9Var = (ur9) w3f.g(parcel, readInt25, ur9.CREATOR);
                            break;
                        case 2:
                            z33 = w3f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = w3f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = w3f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = w3f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = w3f.d(parcel, readInt25);
                            break;
                        default:
                            w3f.y(parcel, readInt25);
                            break;
                    }
                }
                w3f.m(parcel, z32);
                return new bu2(ur9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = w3f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = w3f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = w3f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        w3f.y(parcel, readInt26);
                    } else {
                        i15 = w3f.u(parcel, readInt26);
                    }
                }
                w3f.m(parcel, z35);
                return new m50(i5, i15, str26);
            case 26:
                int z36 = w3f.z(parcel);
                ymf ymfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = w3f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        ymfVar = (ymf) w3f.g(parcel, readInt27, ymf.CREATOR);
                    } else if (c19 == 4) {
                        i = w3f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        w3f.y(parcel, readInt27);
                    } else {
                        bArr13 = w3f.b(parcel, readInt27);
                    }
                }
                w3f.m(parcel, z36);
                return new o2f(str27, ymfVar, i, bArr13);
            case 27:
                int z37 = w3f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = w3f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = w3f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        w3f.y(parcel, readInt28);
                    } else {
                        i4 = w3f.u(parcel, readInt28);
                    }
                }
                w3f.m(parcel, z37);
                if0 if0Var = new if0();
                if0Var.a = str29;
                if0Var.b = str28;
                if0Var.c = i4;
                return if0Var;
            case 28:
                int z38 = w3f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = w3f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = w3f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = w3f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        w3f.y(parcel, readInt29);
                    } else {
                        i16 = w3f.u(parcel, readInt29);
                    }
                }
                w3f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = w3f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = w3f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        w3f.y(parcel, readInt30);
                    } else {
                        str30 = w3f.h(parcel, readInt30);
                    }
                }
                w3f.m(parcel, z39);
                ufc ufcVar = new ufc();
                ufcVar.a = str31;
                ufcVar.b = str30;
                return ufcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ko6[i];
            case 1:
                return new qme[i];
            case 2:
                return new ef0[i];
            case 3:
                return new ol6[i];
            case 4:
                return new tme[i];
            case 5:
                return new i2f[i];
            case 6:
                return new yre[i];
            case 7:
                return new a68[i];
            case 8:
                return new yw9[i];
            case 9:
                return new df0[i];
            case 10:
                return new nl6[i];
            case 11:
                return new bse[i];
            case 12:
                return new k50[i];
            case 13:
                return new dse[i];
            case 14:
                return new zwe[i];
            case 15:
                return new gf0[i];
            case 16:
                return new oqb[i];
            case 17:
                return new gxe[i];
            case 18:
                return new l50[i];
            case 19:
                return new kxe[i];
            case 20:
                return new j2f[i];
            case 21:
                return new ff0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new rwb[i];
            case 24:
                return new bu2[i];
            case 25:
                return new m50[i];
            case 26:
                return new o2f[i];
            case 27:
                return new if0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new ufc[i];
        }
    }
}
