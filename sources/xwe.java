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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xwe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ xwe(byte b) {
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
                int z3 = b9f.z(parcel);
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
                            latLng = (LatLng) b9f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = b9f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = b9f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = b9f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = b9f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = b9f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = b9f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = b9f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = b9f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = b9f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = b9f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = b9f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = b9f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = b9f.r(parcel, readInt);
                            break;
                        default:
                            b9f.y(parcel, readInt);
                            break;
                    }
                }
                b9f.m(parcel, z3);
                ur6 ur6Var = new ur6();
                ur6Var.e = 0.5f;
                ur6Var.f = 1.0f;
                ur6Var.n = true;
                ur6Var.r = false;
                ur6Var.s = 0.0f;
                ur6Var.w = 0.5f;
                ur6Var.x = 0.0f;
                ur6Var.y = 1.0f;
                ur6Var.a = latLng;
                ur6Var.b = str;
                ur6Var.c = str2;
                if (iBinder == null) {
                    ur6Var.d = null;
                } else {
                    ur6Var.d = new el0(ez7.T(iBinder), (byte) 0);
                }
                ur6Var.e = f3;
                ur6Var.f = f4;
                ur6Var.h = z4;
                ur6Var.n = z5;
                ur6Var.r = z6;
                ur6Var.s = f5;
                ur6Var.w = f;
                ur6Var.x = f6;
                ur6Var.y = f2;
                ur6Var.E = f7;
                return ur6Var;
            case 1:
                int z7 = b9f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = b9f.u(parcel, readInt2);
                    } else if (c != 3) {
                        b9f.y(parcel, readInt2);
                    } else {
                        z8 = b9f.n(parcel, readInt2);
                    }
                }
                b9f.m(parcel, z7);
                return new ore(i2, z8);
            case 2:
                int z9 = b9f.z(parcel);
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
                            str9 = b9f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = b9f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = b9f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = b9f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = b9f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = b9f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = b9f.h(parcel, readInt3);
                            break;
                        default:
                            b9f.y(parcel, readInt3);
                            break;
                    }
                }
                b9f.m(parcel, z9);
                dg0 dg0Var = new dg0();
                dg0Var.a = str9;
                dg0Var.b = str3;
                dg0Var.c = str4;
                dg0Var.d = str5;
                dg0Var.e = str6;
                dg0Var.f = str7;
                dg0Var.h = str8;
                return dg0Var;
            case 3:
                int z10 = b9f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = b9f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = b9f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = b9f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = b9f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = b9f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = b9f.u(parcel, readInt4);
                            break;
                        default:
                            b9f.y(parcel, readInt4);
                            break;
                    }
                }
                b9f.m(parcel, z10);
                zo6 zo6Var = new zo6();
                zo6Var.a = i11;
                zo6Var.b = str11;
                zo6Var.c = d;
                zo6Var.d = str10;
                zo6Var.e = j;
                zo6Var.f = i;
                return zo6Var;
            case 4:
                int z11 = b9f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = b9f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        b9f.y(parcel, readInt5);
                    } else {
                        bArr = b9f.b(parcel, readInt5);
                    }
                }
                b9f.m(parcel, z11);
                return new rre(z2, bArr == null ? null : wpe.o(bArr.length, bArr));
            case 5:
                int z12 = b9f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = b9f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        b9f.y(parcel, readInt6);
                    } else {
                        z13 = b9f.n(parcel, readInt6);
                    }
                }
                b9f.m(parcel, z12);
                f7f f7fVar = new f7f();
                f7fVar.a = i10;
                f7fVar.b = z13;
                return f7fVar;
            case 6:
                int z14 = b9f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        b9f.y(parcel, readInt7);
                    } else {
                        bArr2 = b9f.b(parcel, readInt7);
                    }
                }
                b9f.m(parcel, z14);
                return new wwe(bArr2);
            case 7:
                int z15 = b9f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = b9f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        b9f.y(parcel, readInt8);
                    } else {
                        f8 = b9f.s(parcel, readInt8);
                    }
                }
                b9f.m(parcel, z15);
                return new fa8(i9, f8);
            case 8:
                int z16 = b9f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = b9f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) b9f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) b9f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = b9f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        b9f.y(parcel, readInt9);
                    } else {
                        bArr3 = b9f.b(parcel, readInt9);
                    }
                }
                b9f.m(parcel, z16);
                z0a z0aVar = new z0a();
                z0aVar.a = str12;
                z0aVar.b = dataHolder;
                z0aVar.c = parcelFileDescriptor;
                z0aVar.d = j;
                z0aVar.e = bArr3;
                return z0aVar;
            case 9:
                int z17 = b9f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = b9f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        b9f.y(parcel, readInt10);
                    } else {
                        d2 = b9f.q(parcel, readInt10);
                    }
                }
                b9f.m(parcel, z17);
                cg0 cg0Var = new cg0();
                cg0Var.a = d;
                cg0Var.b = d2;
                return cg0Var;
            case 10:
                int z18 = b9f.z(parcel);
                zo6 zo6Var2 = null;
                p1c p1cVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = b9f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        zo6Var2 = (zo6) b9f.g(parcel, readInt11, zo6.CREATOR);
                    } else if (c7 != 5) {
                        b9f.y(parcel, readInt11);
                    } else {
                        p1cVar = (p1c) b9f.g(parcel, readInt11, p1c.CREATOR);
                    }
                }
                b9f.m(parcel, z18);
                yo6 yo6Var = new yo6();
                yo6Var.a = str13;
                yo6Var.b = zo6Var2;
                yo6Var.c = p1cVar;
                return yo6Var;
            case 11:
                int z19 = b9f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = b9f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = b9f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        b9f.y(parcel, readInt12);
                    } else {
                        str14 = b9f.h(parcel, readInt12);
                    }
                }
                b9f.m(parcel, z19);
                return new zwe(b, b2, str14);
            case 12:
                int z20 = b9f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = b9f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = b9f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = b9f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = b9f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        b9f.y(parcel, readInt13);
                    } else {
                        bArr8 = b9f.b(parcel, readInt13);
                    }
                }
                b9f.m(parcel, z20);
                return new j60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = b9f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = b9f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = b9f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        b9f.y(parcel, readInt14);
                    } else {
                        str16 = b9f.h(parcel, readInt14);
                    }
                }
                b9f.m(parcel, z21);
                return new bxe(str17, str15, str16);
            case 14:
                int z22 = b9f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = b9f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = b9f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = b9f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        b9f.y(parcel, readInt15);
                    } else {
                        i13 = b9f.u(parcel, readInt15);
                    }
                }
                b9f.m(parcel, z22);
                return new w1f(i8, i12, f9, i13);
            case 15:
                int z23 = b9f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = b9f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        b9f.y(parcel, readInt16);
                    } else {
                        str18 = b9f.h(parcel, readInt16);
                    }
                }
                b9f.m(parcel, z23);
                fg0 fg0Var = new fg0();
                fg0Var.a = str19;
                fg0Var.b = str18;
                return fg0Var;
            case 16:
                int z24 = b9f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = b9f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        b9f.y(parcel, readInt17);
                    } else {
                        str20 = b9f.h(parcel, readInt17);
                    }
                }
                b9f.m(parcel, z24);
                ivb ivbVar = new ivb();
                ivbVar.a = str21;
                ivbVar.b = str20;
                return ivbVar;
            case 17:
                int z25 = b9f.z(parcel);
                vb4[] vb4VarArr = null;
                ov2 ov2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = b9f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        vb4VarArr = (vb4[]) b9f.k(parcel, readInt18, vb4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = b9f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        b9f.y(parcel, readInt18);
                    } else {
                        ov2Var = (ov2) b9f.g(parcel, readInt18, ov2.CREATOR);
                    }
                }
                b9f.m(parcel, z25);
                d2f d2fVar = new d2f();
                d2fVar.a = bundle;
                d2fVar.b = vb4VarArr;
                d2fVar.c = i7;
                d2fVar.d = ov2Var;
                return d2fVar;
            case 18:
                int z26 = b9f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = b9f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = b9f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = b9f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        b9f.y(parcel, readInt19);
                    } else {
                        strArr = b9f.i(parcel, readInt19);
                    }
                }
                b9f.m(parcel, z26);
                return new k60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = b9f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        b9f.y(parcel, readInt20);
                    } else {
                        z = b9f.n(parcel, readInt20);
                    }
                }
                b9f.m(parcel, z27);
                return new h2f(z);
            case 20:
                int z28 = b9f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        b9f.y(parcel, readInt21);
                    } else {
                        bArr12 = b9f.b(parcel, readInt21);
                    }
                }
                b9f.m(parcel, z28);
                return new g7f(bArr12);
            case 21:
                int z29 = b9f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = b9f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        b9f.y(parcel, readInt22);
                    } else {
                        str22 = b9f.h(parcel, readInt22);
                    }
                }
                b9f.m(parcel, z29);
                eg0 eg0Var = new eg0();
                eg0Var.a = i6;
                eg0Var.b = str22;
                return eg0Var;
            case 22:
                int z30 = b9f.z(parcel);
                String str23 = null;
                vmd vmdVar = null;
                String str24 = null;
                fkd fkdVar = null;
                fkd fkdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                kx5[] kx5VarArr = null;
                pb8 pb8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = b9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = b9f.h(parcel, readInt23);
                            break;
                        case 4:
                            vmdVar = (vmd) b9f.g(parcel, readInt23, vmd.CREATOR);
                            break;
                        case 5:
                            str24 = b9f.h(parcel, readInt23);
                            break;
                        case 6:
                            fkdVar = (fkd) b9f.g(parcel, readInt23, fkd.CREATOR);
                            break;
                        case 7:
                            fkdVar2 = (fkd) b9f.g(parcel, readInt23, fkd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = b9f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) b9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) b9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            kx5VarArr = (kx5[]) b9f.k(parcel, readInt23, kx5.CREATOR);
                            break;
                        case '\f':
                            pb8Var = (pb8) b9f.g(parcel, readInt23, pb8.CREATOR);
                            break;
                        default:
                            b9f.y(parcel, readInt23);
                            break;
                    }
                }
                b9f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = vmdVar;
                fullWallet.d = str24;
                fullWallet.e = fkdVar;
                fullWallet.f = fkdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = kx5VarArr;
                fullWallet.w = pb8Var;
                return fullWallet;
            case 23:
                int z31 = b9f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = b9f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        b9f.y(parcel, readInt24);
                    } else {
                        j2 = b9f.w(parcel, readInt24);
                    }
                }
                b9f.m(parcel, z31);
                p1c p1cVar2 = new p1c();
                p1cVar2.a = j;
                p1cVar2.b = j2;
                return p1cVar2;
            case 24:
                int z32 = b9f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                wv9 wv9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            wv9Var = (wv9) b9f.g(parcel, readInt25, wv9.CREATOR);
                            break;
                        case 2:
                            z33 = b9f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = b9f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = b9f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = b9f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = b9f.d(parcel, readInt25);
                            break;
                        default:
                            b9f.y(parcel, readInt25);
                            break;
                    }
                }
                b9f.m(parcel, z32);
                return new ov2(wv9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = b9f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = b9f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = b9f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        b9f.y(parcel, readInt26);
                    } else {
                        i15 = b9f.u(parcel, readInt26);
                    }
                }
                b9f.m(parcel, z35);
                return new l60(i5, i15, str26);
            case 26:
                int z36 = b9f.z(parcel);
                xrf xrfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = b9f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        xrfVar = (xrf) b9f.g(parcel, readInt27, xrf.CREATOR);
                    } else if (c19 == 4) {
                        i = b9f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        b9f.y(parcel, readInt27);
                    } else {
                        bArr13 = b9f.b(parcel, readInt27);
                    }
                }
                b9f.m(parcel, z36);
                return new l7f(str27, xrfVar, i, bArr13);
            case 27:
                int z37 = b9f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = b9f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = b9f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        b9f.y(parcel, readInt28);
                    } else {
                        i4 = b9f.u(parcel, readInt28);
                    }
                }
                b9f.m(parcel, z37);
                hg0 hg0Var = new hg0();
                hg0Var.a = str29;
                hg0Var.b = str28;
                hg0Var.c = i4;
                return hg0Var;
            case 28:
                int z38 = b9f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = b9f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = b9f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = b9f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        b9f.y(parcel, readInt29);
                    } else {
                        i16 = b9f.u(parcel, readInt29);
                    }
                }
                b9f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = b9f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = b9f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        b9f.y(parcel, readInt30);
                    } else {
                        str30 = b9f.h(parcel, readInt30);
                    }
                }
                b9f.m(parcel, z39);
                pkc pkcVar = new pkc();
                pkcVar.a = str31;
                pkcVar.b = str30;
                return pkcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ur6[i];
            case 1:
                return new ore[i];
            case 2:
                return new dg0[i];
            case 3:
                return new zo6[i];
            case 4:
                return new rre[i];
            case 5:
                return new f7f[i];
            case 6:
                return new wwe[i];
            case 7:
                return new fa8[i];
            case 8:
                return new z0a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new yo6[i];
            case 11:
                return new zwe[i];
            case 12:
                return new j60[i];
            case 13:
                return new bxe[i];
            case 14:
                return new w1f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new ivb[i];
            case 17:
                return new d2f[i];
            case 18:
                return new k60[i];
            case 19:
                return new h2f[i];
            case 20:
                return new g7f[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new p1c[i];
            case 24:
                return new ov2[i];
            case 25:
                return new l60[i];
            case 26:
                return new l7f[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new pkc[i];
        }
    }
}
