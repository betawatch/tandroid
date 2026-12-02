// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class z9e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ z9e(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z2 = false;
        int i13 = 0;
        int i14 = 0;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        byte[] bArr = null;
        String str3 = null;
        String str4 = null;
        Status status = null;
        n3f[] n3fVarArr = null;
        t0e t0eVar = null;
        String str5 = null;
        String str6 = null;
        zpd zpdVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = v4f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    v4f.y(parcel, parcel.readInt());
                }
                v4f.m(parcel, z3);
                return new jt5();
            case 1:
                int z4 = v4f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                lf0 lf0Var = null;
                lf0 lf0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = v4f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = v4f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = v4f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = v4f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = v4f.h(parcel, readInt);
                            break;
                        case 7:
                            lf0Var = (lf0) v4f.g(parcel, readInt, lf0.CREATOR);
                            break;
                        case '\b':
                            lf0Var2 = (lf0) v4f.g(parcel, readInt, lf0.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt);
                            break;
                    }
                }
                v4f.m(parcel, z4);
                mf0 mf0Var = new mf0();
                mf0Var.a = str;
                mf0Var.b = str13;
                mf0Var.c = str14;
                mf0Var.d = str15;
                mf0Var.e = str16;
                mf0Var.f = lf0Var;
                mf0Var.h = lf0Var2;
                return mf0Var;
            case 2:
                int z5 = v4f.z(parcel);
                boolean z6 = true;
                nmf nmfVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                h94[] h94VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            nmfVar = (nmf) v4f.g(parcel, readInt2, nmf.CREATOR);
                            break;
                        case 3:
                            bArr2 = v4f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = v4f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = v4f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = v4f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = v4f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = v4f.n(parcel, readInt2);
                            break;
                        case '\t':
                            h94VarArr = (h94[]) v4f.k(parcel, readInt2, h94.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt2);
                            break;
                    }
                }
                v4f.m(parcel, z5);
                return new v4e(nmfVar, bArr2, iArr, strArr, iArr2, bArr3, z6, h94VarArr);
            case 3:
                int z7 = v4f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = v4f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = v4f.h(parcel, readInt3);
                    } else if (c != 4) {
                        v4f.y(parcel, readInt3);
                    } else {
                        arrayList3 = v4f.l(parcel, readInt3, v26.CREATOR);
                    }
                }
                v4f.m(parcel, z7);
                w26 w26Var = new w26();
                w26Var.a = str12;
                w26Var.b = str17;
                w26Var.c = arrayList3;
                return w26Var;
            case 4:
                int z8 = v4f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = v4f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = v4f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        v4f.y(parcel, readInt4);
                    } else {
                        i15 = v4f.u(parcel, readInt4);
                    }
                }
                v4f.m(parcel, z8);
                return new hxe(str11, i, i15);
            case 5:
                int z9 = v4f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = v4f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = v4f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = v4f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        v4f.y(parcel, readInt5);
                    } else {
                        str18 = v4f.h(parcel, readInt5);
                    }
                }
                v4f.m(parcel, z9);
                return new qge(i14, str10, str18, bArr4);
            case 6:
                int z10 = v4f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = v4f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        v4f.y(parcel, readInt6);
                    } else {
                        d2 = v4f.q(parcel, readInt6);
                    }
                }
                v4f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = v4f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    v4f.y(parcel, parcel.readInt());
                }
                v4f.m(parcel, z11);
                return new kt5();
            case 8:
                int z12 = v4f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        v4f.y(parcel, readInt7);
                    } else {
                        str9 = v4f.h(parcel, readInt7);
                    }
                }
                v4f.m(parcel, z12);
                return new aae(str9);
            case 9:
                int z13 = v4f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = v4f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = v4f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = v4f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        v4f.y(parcel, readInt8);
                    } else {
                        str20 = v4f.h(parcel, readInt8);
                    }
                }
                v4f.m(parcel, z13);
                pf0 pf0Var = new pf0();
                pf0Var.a = i13;
                pf0Var.b = str8;
                pf0Var.c = str19;
                pf0Var.d = str20;
                return pf0Var;
            case 10:
                int z14 = v4f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = v4f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = v4f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = v4f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        v4f.y(parcel, readInt9);
                    } else {
                        i16 = v4f.u(parcel, readInt9);
                    }
                }
                v4f.m(parcel, z14);
                ce1 ce1Var = new ce1();
                ce1Var.a = arrayList2;
                ce1Var.b = z15;
                ce1Var.c = z2;
                ce1Var.d = i16;
                return ce1Var;
            case 11:
                int z16 = v4f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        v4f.y(parcel, readInt10);
                    } else {
                        i12 = v4f.u(parcel, readInt10);
                    }
                }
                v4f.m(parcel, z16);
                return new cae(i12);
            case 12:
                int z17 = v4f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = v4f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        v4f.y(parcel, readInt11);
                    } else {
                        bArr6 = v4f.b(parcel, readInt11);
                    }
                }
                v4f.m(parcel, z17);
                return new fae(bArr5 == null ? null : yle.o(bArr5.length, bArr5), bArr6 != null ? yle.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = v4f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = v4f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = v4f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = v4f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        v4f.y(parcel, readInt12);
                    } else {
                        z19 = v4f.n(parcel, readInt12);
                    }
                }
                v4f.m(parcel, z18);
                return new ike(i11, str7, str21, z19);
            case 14:
                int z20 = v4f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = v4f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        v4f.y(parcel, readInt13);
                    } else {
                        zpdVar = (zpd) v4f.g(parcel, readInt13, zpd.CREATOR);
                    }
                }
                v4f.m(parcel, z20);
                return new uke(i10, zpdVar);
            case 15:
                int z21 = v4f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = v4f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = v4f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        v4f.y(parcel, readInt14);
                    } else {
                        j = v4f.w(parcel, readInt14);
                    }
                }
                v4f.m(parcel, z21);
                return new ele(j, str6, str22);
            case 16:
                int z22 = v4f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = v4f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        v4f.y(parcel, readInt15);
                    } else {
                        str5 = v4f.h(parcel, readInt15);
                    }
                }
                v4f.m(parcel, z22);
                return new sle(i9, str5);
            case 17:
                int z23 = v4f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = v4f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        v4f.y(parcel, readInt16);
                    } else {
                        t0eVar = (t0e) v4f.g(parcel, readInt16, t0e.CREATOR);
                    }
                }
                v4f.m(parcel, z23);
                return new eme(i8, t0eVar);
            case 18:
                int z24 = v4f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        v4f.y(parcel, readInt17);
                    } else {
                        i7 = v4f.u(parcel, readInt17);
                    }
                }
                v4f.m(parcel, z24);
                return new cne(i7);
            case 19:
                int z25 = v4f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        n3fVarArr = (n3f[]) v4f.k(parcel, readInt18, n3f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = v4f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = v4f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        v4f.y(parcel, readInt18);
                    } else {
                        account = (Account) v4f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                v4f.m(parcel, z25);
                return new ehe(n3fVarArr, str23, z, account);
            case 20:
                int z26 = v4f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        v4f.y(parcel, readInt19);
                    } else {
                        status = (Status) v4f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                v4f.m(parcel, z26);
                return new fhe(status);
            case 21:
                int z27 = v4f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = v4f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = v4f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        v4f.y(parcel, readInt20);
                    } else {
                        i18 = v4f.u(parcel, readInt20);
                    }
                }
                v4f.m(parcel, z27);
                return new bq5(i6, i17, i18);
            case 22:
                int z28 = v4f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        v4f.y(parcel, readInt21);
                    } else {
                        str4 = v4f.h(parcel, readInt21);
                    }
                }
                v4f.m(parcel, z28);
                return new ko6(str4);
            case 23:
                int z29 = v4f.z(parcel);
                String str24 = null;
                byte[] bArr7 = null;
                byte[][] bArr8 = null;
                byte[][] bArr9 = null;
                byte[][] bArr10 = null;
                byte[][] bArr11 = null;
                int[] iArr3 = null;
                byte[][] bArr12 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            str24 = v4f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = v4f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = v4f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = v4f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = v4f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = v4f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = v4f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = v4f.c(parcel, readInt22);
                            break;
                        default:
                            v4f.y(parcel, readInt22);
                            break;
                    }
                }
                v4f.m(parcel, z29);
                return new h94(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = v4f.z(parcel);
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    String str38 = str37;
                    switch ((char) readInt23) {
                        case 2:
                            str3 = v4f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = v4f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = v4f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = v4f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = v4f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = v4f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = v4f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = v4f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = v4f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = v4f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = v4f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = v4f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = v4f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = v4f.h(parcel, readInt23);
                            break;
                        default:
                            v4f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                v4f.m(parcel, z30);
                of0 of0Var = new of0();
                of0Var.a = str3;
                of0Var.b = str26;
                of0Var.c = str27;
                of0Var.d = str28;
                of0Var.e = str29;
                of0Var.f = str30;
                of0Var.h = str31;
                of0Var.n = str32;
                of0Var.r = str33;
                of0Var.s = str34;
                of0Var.w = str35;
                of0Var.x = str36;
                of0Var.y = str37;
                of0Var.E = str25;
                return of0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = v4f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = v4f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = v4f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        v4f.y(parcel, readInt24);
                    } else {
                        bArr = v4f.b(parcel, readInt24);
                    }
                }
                v4f.m(parcel, z31);
                return new aoe(i5, i19, bArr);
            case 27:
                int z32 = v4f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = v4f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        v4f.y(parcel, readInt25);
                    } else {
                        i20 = v4f.u(parcel, readInt25);
                    }
                }
                v4f.m(parcel, z32);
                return new moe(i4, i20);
            case 28:
                int z33 = v4f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = v4f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = v4f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        v4f.y(parcel, readInt26);
                    } else {
                        arrayList = v4f.l(parcel, readInt26, ele.CREATOR);
                    }
                }
                v4f.m(parcel, z33);
                return new epe(i3, j, arrayList);
            default:
                int z34 = v4f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = v4f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = v4f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = v4f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        v4f.y(parcel, readInt27);
                    } else {
                        i2 = v4f.u(parcel, readInt27);
                    }
                }
                v4f.m(parcel, z34);
                return new lne(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jt5[i];
            case 1:
                return new mf0[i];
            case 2:
                return new v4e[i];
            case 3:
                return new w26[i];
            case 4:
                return new hxe[i];
            case 5:
                return new qge[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new kt5[i];
            case 8:
                return new aae[i];
            case 9:
                return new pf0[i];
            case 10:
                return new ce1[i];
            case 11:
                return new cae[i];
            case 12:
                return new fae[i];
            case 13:
                return new ike[i];
            case 14:
                return new uke[i];
            case 15:
                return new ele[i];
            case 16:
                return new sle[i];
            case 17:
                return new eme[i];
            case 18:
                return new cne[i];
            case 19:
                return new ehe[i];
            case 20:
                return new fhe[i];
            case 21:
                return new bq5[i];
            case 22:
                return new ko6[i];
            case 23:
                return new h94[i];
            case 24:
                return new of0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new aoe[i];
            case 27:
                return new moe[i];
            case 28:
                return new epe[i];
            default:
                return new lne[i];
        }
    }
}
