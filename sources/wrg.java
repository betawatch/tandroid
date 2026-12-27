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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wrg implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wrg(byte b) {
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
                int z3 = r4h.z(parcel);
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
                            latLng = (LatLng) r4h.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = r4h.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = r4h.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = r4h.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = r4h.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = r4h.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = r4h.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = r4h.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = r4h.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = r4h.r(parcel, readInt);
                            break;
                        case '\f':
                            f = r4h.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = r4h.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = r4h.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = r4h.r(parcel, readInt);
                            break;
                        default:
                            r4h.y(parcel, readInt);
                            break;
                    }
                }
                r4h.m(parcel, z3);
                iy6 iy6Var = new iy6();
                iy6Var.e = 0.5f;
                iy6Var.f = 1.0f;
                iy6Var.n = true;
                iy6Var.r = false;
                iy6Var.s = 0.0f;
                iy6Var.w = 0.5f;
                iy6Var.x = 0.0f;
                iy6Var.y = 1.0f;
                iy6Var.a = latLng;
                iy6Var.b = str;
                iy6Var.c = str2;
                if (iBinder == null) {
                    iy6Var.d = null;
                } else {
                    iy6Var.d = new mm0(h68.T(iBinder), (byte) 0);
                }
                iy6Var.e = f3;
                iy6Var.f = f4;
                iy6Var.h = z4;
                iy6Var.n = z5;
                iy6Var.r = z6;
                iy6Var.s = f5;
                iy6Var.w = f;
                iy6Var.x = f6;
                iy6Var.y = f2;
                iy6Var.H = f7;
                return iy6Var;
            case 1:
                int z7 = r4h.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = r4h.u(parcel, readInt2);
                    } else if (c != 3) {
                        r4h.y(parcel, readInt2);
                    } else {
                        z8 = r4h.n(parcel, readInt2);
                    }
                }
                r4h.m(parcel, z7);
                return new nmg(i2, z8);
            case 2:
                int z9 = r4h.z(parcel);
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
                            str9 = r4h.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = r4h.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = r4h.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = r4h.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = r4h.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = r4h.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = r4h.h(parcel, readInt3);
                            break;
                        default:
                            r4h.y(parcel, readInt3);
                            break;
                    }
                }
                r4h.m(parcel, z9);
                mh0 mh0Var = new mh0();
                mh0Var.a = str9;
                mh0Var.b = str3;
                mh0Var.c = str4;
                mh0Var.d = str5;
                mh0Var.e = str6;
                mh0Var.f = str7;
                mh0Var.h = str8;
                return mh0Var;
            case 3:
                int z10 = r4h.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = r4h.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = r4h.h(parcel, readInt4);
                            break;
                        case 4:
                            d = r4h.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = r4h.h(parcel, readInt4);
                            break;
                        case 6:
                            j = r4h.w(parcel, readInt4);
                            break;
                        case 7:
                            i = r4h.u(parcel, readInt4);
                            break;
                        default:
                            r4h.y(parcel, readInt4);
                            break;
                    }
                }
                r4h.m(parcel, z10);
                lv6 lv6Var = new lv6();
                lv6Var.a = i11;
                lv6Var.b = str11;
                lv6Var.c = d;
                lv6Var.d = str10;
                lv6Var.e = j;
                lv6Var.f = i;
                return lv6Var;
            case 4:
                int z11 = r4h.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = r4h.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        r4h.y(parcel, readInt5);
                    } else {
                        bArr = r4h.b(parcel, readInt5);
                    }
                }
                r4h.m(parcel, z11);
                return new qmg(z2, bArr == null ? null : vkg.o(bArr.length, bArr));
            case 5:
                int z12 = r4h.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = r4h.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        r4h.y(parcel, readInt6);
                    } else {
                        z13 = r4h.n(parcel, readInt6);
                    }
                }
                r4h.m(parcel, z12);
                e2h e2hVar = new e2h();
                e2hVar.a = i10;
                e2hVar.b = z13;
                return e2hVar;
            case 6:
                int z14 = r4h.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        r4h.y(parcel, readInt7);
                    } else {
                        bArr2 = r4h.b(parcel, readInt7);
                    }
                }
                r4h.m(parcel, z14);
                return new vrg(bArr2);
            case 7:
                int z15 = r4h.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = r4h.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        r4h.y(parcel, readInt8);
                    } else {
                        f8 = r4h.s(parcel, readInt8);
                    }
                }
                r4h.m(parcel, z15);
                return new jh8(i9, f8);
            case 8:
                int z16 = r4h.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = r4h.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) r4h.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) r4h.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = r4h.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        r4h.y(parcel, readInt9);
                    } else {
                        bArr3 = r4h.b(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z16);
                y8a y8aVar = new y8a();
                y8aVar.a = str12;
                y8aVar.b = dataHolder;
                y8aVar.c = parcelFileDescriptor;
                y8aVar.d = j;
                y8aVar.e = bArr3;
                return y8aVar;
            case 9:
                int z17 = r4h.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = r4h.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        r4h.y(parcel, readInt10);
                    } else {
                        d2 = r4h.q(parcel, readInt10);
                    }
                }
                r4h.m(parcel, z17);
                lh0 lh0Var = new lh0();
                lh0Var.a = d;
                lh0Var.b = d2;
                return lh0Var;
            case 10:
                int z18 = r4h.z(parcel);
                lv6 lv6Var2 = null;
                bud budVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = r4h.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        lv6Var2 = (lv6) r4h.g(parcel, readInt11, lv6.CREATOR);
                    } else if (c7 != 5) {
                        r4h.y(parcel, readInt11);
                    } else {
                        budVar = (bud) r4h.g(parcel, readInt11, bud.CREATOR);
                    }
                }
                r4h.m(parcel, z18);
                kv6 kv6Var = new kv6();
                kv6Var.a = str13;
                kv6Var.b = lv6Var2;
                kv6Var.c = budVar;
                return kv6Var;
            case 11:
                int z19 = r4h.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = r4h.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = r4h.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        r4h.y(parcel, readInt12);
                    } else {
                        str14 = r4h.h(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z19);
                return new yrg(b, b2, str14);
            case 12:
                int z20 = r4h.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = r4h.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = r4h.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = r4h.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = r4h.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        r4h.y(parcel, readInt13);
                    } else {
                        bArr8 = r4h.b(parcel, readInt13);
                    }
                }
                r4h.m(parcel, z20);
                return new s70(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = r4h.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = r4h.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = r4h.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        r4h.y(parcel, readInt14);
                    } else {
                        str16 = r4h.h(parcel, readInt14);
                    }
                }
                r4h.m(parcel, z21);
                return new asg(str17, str15, str16);
            case 14:
                int z22 = r4h.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = r4h.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = r4h.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = r4h.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        r4h.y(parcel, readInt15);
                    } else {
                        i13 = r4h.u(parcel, readInt15);
                    }
                }
                r4h.m(parcel, z22);
                return new vwg(i8, i12, f9, i13);
            case 15:
                int z23 = r4h.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = r4h.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        r4h.y(parcel, readInt16);
                    } else {
                        str18 = r4h.h(parcel, readInt16);
                    }
                }
                r4h.m(parcel, z23);
                oh0 oh0Var = new oh0();
                oh0Var.a = str19;
                oh0Var.b = str18;
                return oh0Var;
            case 16:
                int z24 = r4h.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = r4h.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        r4h.y(parcel, readInt17);
                    } else {
                        str20 = r4h.h(parcel, readInt17);
                    }
                }
                r4h.m(parcel, z24);
                rnd rndVar = new rnd();
                rndVar.a = str21;
                rndVar.b = str20;
                return rndVar;
            case 17:
                int z25 = r4h.z(parcel);
                hg4[] hg4VarArr = null;
                ox2 ox2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = r4h.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        hg4VarArr = (hg4[]) r4h.k(parcel, readInt18, hg4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = r4h.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        r4h.y(parcel, readInt18);
                    } else {
                        ox2Var = (ox2) r4h.g(parcel, readInt18, ox2.CREATOR);
                    }
                }
                r4h.m(parcel, z25);
                cxg cxgVar = new cxg();
                cxgVar.a = bundle;
                cxgVar.b = hg4VarArr;
                cxgVar.c = i7;
                cxgVar.d = ox2Var;
                return cxgVar;
            case 18:
                int z26 = r4h.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = r4h.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = r4h.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = r4h.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        r4h.y(parcel, readInt19);
                    } else {
                        strArr = r4h.i(parcel, readInt19);
                    }
                }
                r4h.m(parcel, z26);
                return new t70(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = r4h.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        r4h.y(parcel, readInt20);
                    } else {
                        z = r4h.n(parcel, readInt20);
                    }
                }
                r4h.m(parcel, z27);
                return new gxg(z);
            case 20:
                int z28 = r4h.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        r4h.y(parcel, readInt21);
                    } else {
                        bArr12 = r4h.b(parcel, readInt21);
                    }
                }
                r4h.m(parcel, z28);
                return new f2h(bArr12);
            case 21:
                int z29 = r4h.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = r4h.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        r4h.y(parcel, readInt22);
                    } else {
                        str22 = r4h.h(parcel, readInt22);
                    }
                }
                r4h.m(parcel, z29);
                nh0 nh0Var = new nh0();
                nh0Var.a = i6;
                nh0Var.b = str22;
                return nh0Var;
            case 22:
                int z30 = r4h.z(parcel);
                String str23 = null;
                yhf yhfVar = null;
                String str24 = null;
                mff mffVar = null;
                mff mffVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                p36[] p36VarArr = null;
                si8 si8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = r4h.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = r4h.h(parcel, readInt23);
                            break;
                        case 4:
                            yhfVar = (yhf) r4h.g(parcel, readInt23, yhf.CREATOR);
                            break;
                        case 5:
                            str24 = r4h.h(parcel, readInt23);
                            break;
                        case 6:
                            mffVar = (mff) r4h.g(parcel, readInt23, mff.CREATOR);
                            break;
                        case 7:
                            mffVar2 = (mff) r4h.g(parcel, readInt23, mff.CREATOR);
                            break;
                        case '\b':
                            strArr2 = r4h.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) r4h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) r4h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            p36VarArr = (p36[]) r4h.k(parcel, readInt23, p36.CREATOR);
                            break;
                        case '\f':
                            si8Var = (si8) r4h.g(parcel, readInt23, si8.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt23);
                            break;
                    }
                }
                r4h.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = yhfVar;
                fullWallet.d = str24;
                fullWallet.e = mffVar;
                fullWallet.f = mffVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = p36VarArr;
                fullWallet.w = si8Var;
                return fullWallet;
            case 23:
                int z31 = r4h.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = r4h.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        r4h.y(parcel, readInt24);
                    } else {
                        j2 = r4h.w(parcel, readInt24);
                    }
                }
                r4h.m(parcel, z31);
                bud budVar2 = new bud();
                budVar2.a = j;
                budVar2.b = j2;
                return budVar2;
            case 24:
                int z32 = r4h.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                i3a i3aVar = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            i3aVar = (i3a) r4h.g(parcel, readInt25, i3a.CREATOR);
                            break;
                        case 2:
                            z33 = r4h.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = r4h.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = r4h.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = r4h.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = r4h.d(parcel, readInt25);
                            break;
                        default:
                            r4h.y(parcel, readInt25);
                            break;
                    }
                }
                r4h.m(parcel, z32);
                return new ox2(i3aVar, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = r4h.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = r4h.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = r4h.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        r4h.y(parcel, readInt26);
                    } else {
                        i15 = r4h.u(parcel, readInt26);
                    }
                }
                r4h.m(parcel, z35);
                return new u70(i5, i15, str26);
            case 26:
                int z36 = r4h.z(parcel);
                umh umhVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = r4h.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        umhVar = (umh) r4h.g(parcel, readInt27, umh.CREATOR);
                    } else if (c19 == 4) {
                        i = r4h.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        r4h.y(parcel, readInt27);
                    } else {
                        bArr13 = r4h.b(parcel, readInt27);
                    }
                }
                r4h.m(parcel, z36);
                return new k2h(str27, umhVar, i, bArr13);
            case 27:
                int z37 = r4h.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = r4h.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = r4h.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        r4h.y(parcel, readInt28);
                    } else {
                        i4 = r4h.u(parcel, readInt28);
                    }
                }
                r4h.m(parcel, z37);
                qh0 qh0Var = new qh0();
                qh0Var.a = str29;
                qh0Var.b = str28;
                qh0Var.c = i4;
                return qh0Var;
            case 28:
                int z38 = r4h.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = r4h.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = r4h.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = r4h.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        r4h.y(parcel, readInt29);
                    } else {
                        i16 = r4h.u(parcel, readInt29);
                    }
                }
                r4h.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = r4h.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = r4h.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        r4h.y(parcel, readInt30);
                    } else {
                        str30 = r4h.h(parcel, readInt30);
                    }
                }
                r4h.m(parcel, z39);
                tde tdeVar = new tde();
                tdeVar.a = str31;
                tdeVar.b = str30;
                return tdeVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new iy6[i];
            case 1:
                return new nmg[i];
            case 2:
                return new mh0[i];
            case 3:
                return new lv6[i];
            case 4:
                return new qmg[i];
            case 5:
                return new e2h[i];
            case 6:
                return new vrg[i];
            case 7:
                return new jh8[i];
            case 8:
                return new y8a[i];
            case 9:
                return new lh0[i];
            case 10:
                return new kv6[i];
            case 11:
                return new yrg[i];
            case 12:
                return new s70[i];
            case 13:
                return new asg[i];
            case 14:
                return new vwg[i];
            case 15:
                return new oh0[i];
            case 16:
                return new rnd[i];
            case 17:
                return new cxg[i];
            case 18:
                return new t70[i];
            case 19:
                return new gxg[i];
            case 20:
                return new f2h[i];
            case 21:
                return new nh0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new bud[i];
            case 24:
                return new ox2[i];
            case 25:
                return new u70[i];
            case 26:
                return new k2h[i];
            case 27:
                return new qh0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new tde[i];
        }
    }
}
