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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xqe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ xqe(byte b) {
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
                int z3 = t2f.z(parcel);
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
                            latLng = (LatLng) t2f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = t2f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = t2f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = t2f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = t2f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = t2f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = t2f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = t2f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = t2f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = t2f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = t2f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = t2f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = t2f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = t2f.r(parcel, readInt);
                            break;
                        default:
                            t2f.y(parcel, readInt);
                            break;
                    }
                }
                t2f.m(parcel, z3);
                mn6 mn6Var = new mn6();
                mn6Var.e = 0.5f;
                mn6Var.f = 1.0f;
                mn6Var.n = true;
                mn6Var.r = false;
                mn6Var.s = 0.0f;
                mn6Var.w = 0.5f;
                mn6Var.x = 0.0f;
                mn6Var.y = 1.0f;
                mn6Var.a = latLng;
                mn6Var.b = str;
                mn6Var.c = str2;
                if (iBinder == null) {
                    mn6Var.d = null;
                } else {
                    mn6Var.d = new rq9(eu7.T(iBinder));
                }
                mn6Var.e = f3;
                mn6Var.f = f4;
                mn6Var.h = z4;
                mn6Var.n = z5;
                mn6Var.r = z6;
                mn6Var.s = f5;
                mn6Var.w = f;
                mn6Var.x = f6;
                mn6Var.y = f2;
                mn6Var.E = f7;
                return mn6Var;
            case 1:
                int z7 = t2f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = t2f.u(parcel, readInt2);
                    } else if (c != 3) {
                        t2f.y(parcel, readInt2);
                    } else {
                        z8 = t2f.n(parcel, readInt2);
                    }
                }
                t2f.m(parcel, z7);
                return new ole(i2, z8);
            case 2:
                int z9 = t2f.z(parcel);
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
                            str9 = t2f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = t2f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = t2f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = t2f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = t2f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = t2f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = t2f.h(parcel, readInt3);
                            break;
                        default:
                            t2f.y(parcel, readInt3);
                            break;
                    }
                }
                t2f.m(parcel, z9);
                ue0 ue0Var = new ue0();
                ue0Var.a = str9;
                ue0Var.b = str3;
                ue0Var.c = str4;
                ue0Var.d = str5;
                ue0Var.e = str6;
                ue0Var.f = str7;
                ue0Var.h = str8;
                return ue0Var;
            case 3:
                int z10 = t2f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = t2f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = t2f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = t2f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = t2f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = t2f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = t2f.u(parcel, readInt4);
                            break;
                        default:
                            t2f.y(parcel, readInt4);
                            break;
                    }
                }
                t2f.m(parcel, z10);
                qk6 qk6Var = new qk6();
                qk6Var.a = i11;
                qk6Var.b = str11;
                qk6Var.c = d;
                qk6Var.d = str10;
                qk6Var.e = j;
                qk6Var.f = i;
                return qk6Var;
            case 4:
                int z11 = t2f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = t2f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        t2f.y(parcel, readInt5);
                    } else {
                        bArr = t2f.b(parcel, readInt5);
                    }
                }
                t2f.m(parcel, z11);
                return new rle(z2, bArr == null ? null : wje.o(bArr.length, bArr));
            case 5:
                int z12 = t2f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = t2f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        t2f.y(parcel, readInt6);
                    } else {
                        z13 = t2f.n(parcel, readInt6);
                    }
                }
                t2f.m(parcel, z12);
                g1f g1fVar = new g1f();
                g1fVar.a = i10;
                g1fVar.b = z13;
                return g1fVar;
            case 6:
                int z14 = t2f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        t2f.y(parcel, readInt7);
                    } else {
                        bArr2 = t2f.b(parcel, readInt7);
                    }
                }
                t2f.m(parcel, z14);
                return new wqe(bArr2);
            case 7:
                int z15 = t2f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = t2f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        t2f.y(parcel, readInt8);
                    } else {
                        f8 = t2f.s(parcel, readInt8);
                    }
                }
                t2f.m(parcel, z15);
                return new x48(i9, f8);
            case 8:
                int z16 = t2f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = t2f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) t2f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) t2f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = t2f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        t2f.y(parcel, readInt9);
                    } else {
                        bArr3 = t2f.b(parcel, readInt9);
                    }
                }
                t2f.m(parcel, z16);
                wv9 wv9Var = new wv9();
                wv9Var.a = str12;
                wv9Var.b = dataHolder;
                wv9Var.c = parcelFileDescriptor;
                wv9Var.d = j;
                wv9Var.e = bArr3;
                return wv9Var;
            case 9:
                int z17 = t2f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = t2f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        t2f.y(parcel, readInt10);
                    } else {
                        d2 = t2f.q(parcel, readInt10);
                    }
                }
                t2f.m(parcel, z17);
                te0 te0Var = new te0();
                te0Var.a = d;
                te0Var.b = d2;
                return te0Var;
            case 10:
                int z18 = t2f.z(parcel);
                qk6 qk6Var2 = null;
                mvb mvbVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = t2f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        qk6Var2 = (qk6) t2f.g(parcel, readInt11, qk6.CREATOR);
                    } else if (c7 != 5) {
                        t2f.y(parcel, readInt11);
                    } else {
                        mvbVar = (mvb) t2f.g(parcel, readInt11, mvb.CREATOR);
                    }
                }
                t2f.m(parcel, z18);
                pk6 pk6Var = new pk6();
                pk6Var.a = str13;
                pk6Var.b = qk6Var2;
                pk6Var.c = mvbVar;
                return pk6Var;
            case 11:
                int z19 = t2f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = t2f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = t2f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        t2f.y(parcel, readInt12);
                    } else {
                        str14 = t2f.h(parcel, readInt12);
                    }
                }
                t2f.m(parcel, z19);
                return new zqe(b, b2, str14);
            case 12:
                int z20 = t2f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = t2f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = t2f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = t2f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = t2f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        t2f.y(parcel, readInt13);
                    } else {
                        bArr8 = t2f.b(parcel, readInt13);
                    }
                }
                t2f.m(parcel, z20);
                return new a50(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = t2f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = t2f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = t2f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        t2f.y(parcel, readInt14);
                    } else {
                        str16 = t2f.h(parcel, readInt14);
                    }
                }
                t2f.m(parcel, z21);
                return new bre(str17, str15, str16);
            case 14:
                int z22 = t2f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = t2f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = t2f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = t2f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        t2f.y(parcel, readInt15);
                    } else {
                        i13 = t2f.u(parcel, readInt15);
                    }
                }
                t2f.m(parcel, z22);
                return new xve(i8, i12, f9, i13);
            case 15:
                int z23 = t2f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = t2f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        t2f.y(parcel, readInt16);
                    } else {
                        str18 = t2f.h(parcel, readInt16);
                    }
                }
                t2f.m(parcel, z23);
                we0 we0Var = new we0();
                we0Var.a = str19;
                we0Var.b = str18;
                return we0Var;
            case 16:
                int z24 = t2f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = t2f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        t2f.y(parcel, readInt17);
                    } else {
                        str20 = t2f.h(parcel, readInt17);
                    }
                }
                t2f.m(parcel, z24);
                ipb ipbVar = new ipb();
                ipbVar.a = str21;
                ipbVar.b = str20;
                return ipbVar;
            case 17:
                int z25 = t2f.z(parcel);
                l94[] l94VarArr = null;
                it2 it2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = t2f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        l94VarArr = (l94[]) t2f.k(parcel, readInt18, l94.CREATOR);
                    } else if (c14 == 3) {
                        i7 = t2f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        t2f.y(parcel, readInt18);
                    } else {
                        it2Var = (it2) t2f.g(parcel, readInt18, it2.CREATOR);
                    }
                }
                t2f.m(parcel, z25);
                ewe eweVar = new ewe();
                eweVar.a = bundle;
                eweVar.b = l94VarArr;
                eweVar.c = i7;
                eweVar.d = it2Var;
                return eweVar;
            case 18:
                int z26 = t2f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = t2f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = t2f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = t2f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        t2f.y(parcel, readInt19);
                    } else {
                        strArr = t2f.i(parcel, readInt19);
                    }
                }
                t2f.m(parcel, z26);
                return new b50(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = t2f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        t2f.y(parcel, readInt20);
                    } else {
                        z = t2f.n(parcel, readInt20);
                    }
                }
                t2f.m(parcel, z27);
                return new iwe(z);
            case 20:
                int z28 = t2f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        t2f.y(parcel, readInt21);
                    } else {
                        bArr12 = t2f.b(parcel, readInt21);
                    }
                }
                t2f.m(parcel, z28);
                return new h1f(bArr12);
            case 21:
                int z29 = t2f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = t2f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        t2f.y(parcel, readInt22);
                    } else {
                        str22 = t2f.h(parcel, readInt22);
                    }
                }
                t2f.m(parcel, z29);
                ve0 ve0Var = new ve0();
                ve0Var.a = i6;
                ve0Var.b = str22;
                return ve0Var;
            case 22:
                int z30 = t2f.z(parcel);
                String str23 = null;
                tgd tgdVar = null;
                String str24 = null;
                ded dedVar = null;
                ded dedVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                gt5[] gt5VarArr = null;
                i68 i68Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = t2f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = t2f.h(parcel, readInt23);
                            break;
                        case 4:
                            tgdVar = (tgd) t2f.g(parcel, readInt23, tgd.CREATOR);
                            break;
                        case 5:
                            str24 = t2f.h(parcel, readInt23);
                            break;
                        case 6:
                            dedVar = (ded) t2f.g(parcel, readInt23, ded.CREATOR);
                            break;
                        case 7:
                            dedVar2 = (ded) t2f.g(parcel, readInt23, ded.CREATOR);
                            break;
                        case '\b':
                            strArr2 = t2f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) t2f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) t2f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            gt5VarArr = (gt5[]) t2f.k(parcel, readInt23, gt5.CREATOR);
                            break;
                        case '\f':
                            i68Var = (i68) t2f.g(parcel, readInt23, i68.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt23);
                            break;
                    }
                }
                t2f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = tgdVar;
                fullWallet.d = str24;
                fullWallet.e = dedVar;
                fullWallet.f = dedVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = gt5VarArr;
                fullWallet.w = i68Var;
                return fullWallet;
            case 23:
                int z31 = t2f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = t2f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        t2f.y(parcel, readInt24);
                    } else {
                        j2 = t2f.w(parcel, readInt24);
                    }
                }
                t2f.m(parcel, z31);
                mvb mvbVar2 = new mvb();
                mvbVar2.a = j;
                mvbVar2.b = j2;
                return mvbVar2;
            case 24:
                int z32 = t2f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                sq9 sq9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            sq9Var = (sq9) t2f.g(parcel, readInt25, sq9.CREATOR);
                            break;
                        case 2:
                            z33 = t2f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = t2f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = t2f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = t2f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = t2f.d(parcel, readInt25);
                            break;
                        default:
                            t2f.y(parcel, readInt25);
                            break;
                    }
                }
                t2f.m(parcel, z32);
                return new it2(sq9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = t2f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = t2f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = t2f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        t2f.y(parcel, readInt26);
                    } else {
                        i15 = t2f.u(parcel, readInt26);
                    }
                }
                t2f.m(parcel, z35);
                return new c50(i5, i15, str26);
            case 26:
                int z36 = t2f.z(parcel);
                wlf wlfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = t2f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        wlfVar = (wlf) t2f.g(parcel, readInt27, wlf.CREATOR);
                    } else if (c19 == 4) {
                        i = t2f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        t2f.y(parcel, readInt27);
                    } else {
                        bArr13 = t2f.b(parcel, readInt27);
                    }
                }
                t2f.m(parcel, z36);
                return new m1f(str27, wlfVar, i, bArr13);
            case 27:
                int z37 = t2f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = t2f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = t2f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        t2f.y(parcel, readInt28);
                    } else {
                        i4 = t2f.u(parcel, readInt28);
                    }
                }
                t2f.m(parcel, z37);
                ye0 ye0Var = new ye0();
                ye0Var.a = str29;
                ye0Var.b = str28;
                ye0Var.c = i4;
                return ye0Var;
            case 28:
                int z38 = t2f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = t2f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = t2f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = t2f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        t2f.y(parcel, readInt29);
                    } else {
                        i16 = t2f.u(parcel, readInt29);
                    }
                }
                t2f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = t2f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = t2f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        t2f.y(parcel, readInt30);
                    } else {
                        str30 = t2f.h(parcel, readInt30);
                    }
                }
                t2f.m(parcel, z39);
                pec pecVar = new pec();
                pecVar.a = str31;
                pecVar.b = str30;
                return pecVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mn6[i];
            case 1:
                return new ole[i];
            case 2:
                return new ue0[i];
            case 3:
                return new qk6[i];
            case 4:
                return new rle[i];
            case 5:
                return new g1f[i];
            case 6:
                return new wqe[i];
            case 7:
                return new x48[i];
            case 8:
                return new wv9[i];
            case 9:
                return new te0[i];
            case 10:
                return new pk6[i];
            case 11:
                return new zqe[i];
            case 12:
                return new a50[i];
            case 13:
                return new bre[i];
            case 14:
                return new xve[i];
            case 15:
                return new we0[i];
            case 16:
                return new ipb[i];
            case 17:
                return new ewe[i];
            case 18:
                return new b50[i];
            case 19:
                return new iwe[i];
            case 20:
                return new h1f[i];
            case 21:
                return new ve0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new mvb[i];
            case 24:
                return new it2[i];
            case 25:
                return new c50[i];
            case 26:
                return new m1f[i];
            case 27:
                return new ye0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new pec[i];
        }
    }
}
