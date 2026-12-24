// default package

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.identity.intents.model.UserAddress;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ynd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ynd(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        boolean z3 = false;
        int i6 = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i7 = 0;
        String[] strArr = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ArrayList arrayList = null;
        byte[][] bArr = null;
        String str6 = null;
        String str7 = null;
        Bundle bundle = null;
        String str8 = null;
        vs vsVar = null;
        me1 me1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = ucf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = ucf.u(parcel, readInt);
                    } else if (c != 3) {
                        ucf.y(parcel, readInt);
                    } else {
                        strArr = ucf.i(parcel, readInt);
                    }
                }
                ucf.m(parcel, z7);
                wf0 wf0Var = new wf0();
                wf0Var.a = i;
                wf0Var.b = strArr;
                return wf0Var;
            case 1:
                int z8 = ucf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        ucf.y(parcel, readInt2);
                    } else {
                        intent = (Intent) ucf.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                ucf.m(parcel, z8);
                return new gm2(intent);
            case 2:
                int z9 = ucf.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = ucf.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = ucf.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) ucf.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = ucf.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        ucf.y(parcel, readInt3);
                    } else {
                        num = ucf.v(parcel, readInt3);
                    }
                }
                ucf.m(parcel, z9);
                return new kv2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = ucf.z(parcel);
                yk6 yk6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) ucf.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        ucf.y(parcel, readInt4);
                    } else {
                        yk6Var = (yk6) ucf.g(parcel, readInt4, yk6.CREATOR);
                    }
                }
                ucf.m(parcel, z10);
                return new xk6(status, yk6Var);
            case 4:
                int z11 = ucf.z(parcel);
                le1 le1Var = null;
                UserAddress userAddress = null;
                kd8 kd8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = ucf.h(parcel, readInt5);
                            break;
                        case 2:
                            le1Var = (le1) ucf.g(parcel, readInt5, le1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) ucf.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            kd8Var = (kd8) ucf.g(parcel, readInt5, kd8.CREATOR);
                            break;
                        case 5:
                            str11 = ucf.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = ucf.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = ucf.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = ucf.a(parcel, readInt5);
                            break;
                        default:
                            ucf.y(parcel, readInt5);
                            break;
                    }
                }
                ucf.m(parcel, z11);
                cc8 cc8Var = new cc8();
                cc8Var.a = str9;
                cc8Var.b = le1Var;
                cc8Var.c = userAddress;
                cc8Var.d = kd8Var;
                cc8Var.e = str11;
                cc8Var.f = bundle2;
                cc8Var.h = str12;
                cc8Var.n = bundle3;
                return cc8Var;
            case 5:
                int z12 = ucf.z(parcel);
                long j2 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                int i36 = 0;
                boolean z13 = false;
                boolean z14 = false;
                ArrayList arrayList2 = null;
                int[] iArr = null;
                String str13 = null;
                IBinder iBinder = null;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 2:
                            arrayList2 = ucf.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = ucf.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = ucf.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = ucf.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = ucf.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = ucf.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = ucf.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = ucf.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = ucf.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = ucf.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = ucf.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = ucf.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = ucf.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = ucf.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = ucf.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = ucf.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = ucf.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = ucf.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = ucf.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = ucf.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = ucf.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = ucf.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = ucf.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = ucf.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = ucf.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = ucf.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = ucf.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = ucf.u(parcel, readInt6);
                            break;
                        case xw7.S /* 30 */:
                            i34 = ucf.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = ucf.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = ucf.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = ucf.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = ucf.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = ucf.n(parcel, readInt6);
                            break;
                        default:
                            ucf.y(parcel, readInt6);
                            break;
                    }
                }
                ucf.m(parcel, z12);
                return new dy7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = ucf.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = ucf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = ucf.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        ucf.y(parcel, readInt7);
                    } else {
                        z17 = ucf.n(parcel, readInt7);
                    }
                }
                ucf.m(parcel, z15);
                return new d1g(i7, z16, z17);
            case 7:
                int z18 = ucf.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        ucf.y(parcel, readInt8);
                    } else {
                        z6 = ucf.n(parcel, readInt8);
                    }
                }
                ucf.m(parcel, z18);
                return new y0g(z6);
            case 8:
                int z19 = ucf.z(parcel);
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            z20 = ucf.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = ucf.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = ucf.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = ucf.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = ucf.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = ucf.n(parcel, readInt9);
                            break;
                        default:
                            ucf.y(parcel, readInt9);
                            break;
                    }
                }
                ucf.m(parcel, z19);
                return new yk6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = ucf.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                iva ivaVar = null;
                ArrayList arrayList3 = null;
                ld8 ld8Var = null;
                kfc kfcVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = ucf.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = ucf.n(parcel, readInt10);
                            break;
                        case 3:
                            me1Var = (me1) ucf.g(parcel, readInt10, me1.CREATOR);
                            break;
                        case 4:
                            z28 = ucf.n(parcel, readInt10);
                            break;
                        case 5:
                            ivaVar = (iva) ucf.g(parcel, readInt10, iva.CREATOR);
                            break;
                        case 6:
                            arrayList3 = ucf.e(parcel, readInt10);
                            break;
                        case 7:
                            ld8Var = (ld8) ucf.g(parcel, readInt10, ld8.CREATOR);
                            break;
                        case '\b':
                            kfcVar = (kfc) ucf.g(parcel, readInt10, kfc.CREATOR);
                            break;
                        case '\t':
                            z = ucf.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = ucf.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = ucf.a(parcel, readInt10);
                            break;
                        default:
                            ucf.y(parcel, readInt10);
                            break;
                    }
                }
                ucf.m(parcel, z26);
                dc8 dc8Var = new dc8();
                dc8Var.a = z5;
                dc8Var.b = z27;
                dc8Var.c = me1Var;
                dc8Var.d = z28;
                dc8Var.e = ivaVar;
                dc8Var.f = arrayList3;
                dc8Var.h = ld8Var;
                dc8Var.n = kfcVar;
                dc8Var.r = z;
                dc8Var.s = str14;
                dc8Var.w = bundle4;
                return dc8Var;
            case 10:
                int z29 = ucf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                htd htdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = ucf.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = ucf.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = ucf.u(parcel, readInt11);
                            break;
                        case 5:
                            vsVar = (vs) ucf.g(parcel, readInt11, vs.CREATOR);
                            break;
                        case 6:
                            i38 = ucf.u(parcel, readInt11);
                            break;
                        case 7:
                            htdVar = (htd) ucf.g(parcel, readInt11, htd.CREATOR);
                            break;
                        case '\b':
                            d2 = ucf.q(parcel, readInt11);
                            break;
                        default:
                            ucf.y(parcel, readInt11);
                            break;
                    }
                }
                ucf.m(parcel, z29);
                rod rodVar = new rod();
                rodVar.a = d;
                rodVar.b = z4;
                rodVar.c = i37;
                rodVar.d = vsVar;
                rodVar.e = i38;
                rodVar.f = htdVar;
                rodVar.h = d2;
                return rodVar;
            case 11:
                int z30 = ucf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        ucf.y(parcel, readInt12);
                    } else {
                        j = ucf.w(parcel, readInt12);
                    }
                }
                ucf.m(parcel, z30);
                return new sod(j);
            case 12:
                int z31 = ucf.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = ucf.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = ucf.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = ucf.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        ucf.y(parcel, readInt13);
                    } else {
                        j4 = ucf.w(parcel, readInt13);
                    }
                }
                ucf.m(parcel, z31);
                return new apd(i39, i40, j3, j4);
            case 13:
                int z32 = ucf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = ucf.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        ucf.y(parcel, readInt14);
                    } else {
                        str8 = ucf.h(parcel, readInt14);
                    }
                }
                ucf.m(parcel, z32);
                kd8 kd8Var2 = new kd8();
                kd8Var2.a = i6;
                kd8Var2.b = str8;
                return kd8Var2;
            case 14:
                int z33 = ucf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        ucf.y(parcel, readInt15);
                    } else {
                        z3 = ucf.n(parcel, readInt15);
                    }
                }
                ucf.m(parcel, z33);
                return new epd(z3);
            case 15:
                int z34 = ucf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = ucf.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        ucf.y(parcel, readInt16);
                    } else {
                        bundle = ucf.a(parcel, readInt16);
                    }
                }
                ucf.m(parcel, z34);
                ld8 ld8Var2 = new ld8();
                ld8Var2.a = i5;
                ld8Var2.b = bundle;
                return ld8Var2;
            case 16:
                int z35 = ucf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        ucf.y(parcel, readInt17);
                    } else {
                        z2 = ucf.n(parcel, readInt17);
                    }
                }
                ucf.m(parcel, z35);
                return new n75(z2);
            case 17:
                int z36 = ucf.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = ucf.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = ucf.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = ucf.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = ucf.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        ucf.y(parcel, readInt18);
                    } else {
                        i43 = ucf.u(parcel, readInt18);
                    }
                }
                ucf.m(parcel, z36);
                return new wx9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = ucf.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        ucf.y(parcel, readInt19);
                    } else {
                        str7 = ucf.h(parcel, readInt19);
                    }
                }
                ucf.m(parcel, z39);
                return new xpd(str7);
            case 19:
                int z40 = ucf.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = ucf.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = ucf.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = ucf.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        ucf.y(parcel, readInt20);
                    } else {
                        i4 = ucf.u(parcel, readInt20);
                    }
                }
                ucf.m(parcel, z40);
                return new iqd(bArr2 == null ? null : ste.o(bArr2.length, bArr2), bArr3 == null ? null : ste.o(bArr3.length, bArr3), bArr4 != null ? ste.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = ucf.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = ucf.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = ucf.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = ucf.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        ucf.y(parcel, readInt21);
                    } else {
                        i44 = ucf.u(parcel, readInt21);
                    }
                }
                ucf.m(parcel, z41);
                return new qqd(i3, i44, str6, str15);
            case 21:
                int z42 = ucf.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        ucf.y(parcel, readInt22);
                    } else {
                        bArr = ucf.c(parcel, readInt22);
                    }
                }
                ucf.m(parcel, z42);
                return new brd(bArr);
            case 22:
                int z43 = ucf.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        ucf.y(parcel, readInt23);
                    } else {
                        arrayList = ucf.j(parcel, readInt23);
                    }
                }
                ucf.m(parcel, z43);
                iva ivaVar2 = new iva();
                ivaVar2.a = arrayList;
                return ivaVar2;
            case 23:
                int z44 = ucf.z(parcel);
                a99 a99Var = null;
                d99 d99Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                n60 n60Var = null;
                Integer num2 = null;
                c7c c7cVar = null;
                String str16 = null;
                g60 g60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            a99Var = (a99) ucf.g(parcel, readInt24, a99.CREATOR);
                            break;
                        case 3:
                            d99Var = (d99) ucf.g(parcel, readInt24, d99.CREATOR);
                            break;
                        case 4:
                            bArr5 = ucf.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = ucf.l(parcel, readInt24, z89.CREATOR);
                            break;
                        case 6:
                            int x = ucf.x(parcel, readInt24);
                            if (x != 0) {
                                ucf.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = ucf.l(parcel, readInt24, y89.CREATOR);
                            break;
                        case '\b':
                            n60Var = (n60) ucf.g(parcel, readInt24, n60.CREATOR);
                            break;
                        case '\t':
                            num2 = ucf.v(parcel, readInt24);
                            break;
                        case '\n':
                            c7cVar = (c7c) ucf.g(parcel, readInt24, c7c.CREATOR);
                            break;
                        case 11:
                            str16 = ucf.h(parcel, readInt24);
                            break;
                        case '\f':
                            g60Var = (g60) ucf.g(parcel, readInt24, g60.CREATOR);
                            break;
                        case '\r':
                            str17 = ucf.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) ucf.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt24);
                            break;
                    }
                }
                ucf.m(parcel, z44);
                return new x89(a99Var, d99Var, bArr5, arrayList4, d3, arrayList5, n60Var, num2, c7cVar, str16, g60Var, str17, resultReceiver);
            case 24:
                int z45 = ucf.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                k60 k60Var = null;
                j60 j60Var = null;
                l60 l60Var = null;
                h60 h60Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = ucf.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = ucf.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = ucf.b(parcel, readInt25);
                            break;
                        case 4:
                            k60Var = (k60) ucf.g(parcel, readInt25, k60.CREATOR);
                            break;
                        case 5:
                            j60Var = (j60) ucf.g(parcel, readInt25, j60.CREATOR);
                            break;
                        case 6:
                            l60Var = (l60) ucf.g(parcel, readInt25, l60.CREATOR);
                            break;
                        case 7:
                            h60Var = (h60) ucf.g(parcel, readInt25, h60.CREATOR);
                            break;
                        case '\b':
                            str20 = ucf.h(parcel, readInt25);
                            break;
                        case '\t':
                            ucf.h(parcel, readInt25);
                            break;
                        default:
                            ucf.y(parcel, readInt25);
                            break;
                    }
                }
                ucf.m(parcel, z45);
                return new v89(str18, str19, bArr6, k60Var, j60Var, l60Var, h60Var, str20);
            case 25:
                int z46 = ucf.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = ucf.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = ucf.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        ucf.y(parcel, readInt26);
                    } else {
                        str21 = ucf.h(parcel, readInt26);
                    }
                }
                ucf.m(parcel, z46);
                kfc kfcVar2 = new kfc();
                kfcVar2.a = i2;
                kfcVar2.b = str5;
                kfcVar2.c = str21;
                return kfcVar2;
            case 26:
                int z47 = ucf.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = ucf.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        ucf.y(parcel, readInt27);
                    } else {
                        arrayList6 = ucf.l(parcel, readInt27, cse.CREATOR);
                    }
                }
                ucf.m(parcel, z47);
                return new urd(str4, arrayList6);
            case 27:
                int z48 = ucf.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = ucf.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = ucf.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        ucf.y(parcel, readInt28);
                    } else {
                        arrayList7 = ucf.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                ucf.m(parcel, z48);
                return new y89(str3, bArr7, arrayList7);
            case 28:
                int z49 = ucf.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = ucf.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        ucf.y(parcel, readInt29);
                    } else {
                        num3 = ucf.v(parcel, readInt29);
                    }
                }
                ucf.m(parcel, z49);
                return new z89(str2, num3.intValue());
            default:
                int z50 = ucf.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = ucf.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = ucf.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        ucf.y(parcel, readInt30);
                    } else {
                        str23 = ucf.h(parcel, readInt30);
                    }
                }
                ucf.m(parcel, z50);
                return new a99(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wf0[i];
            case 1:
                return new gm2[i];
            case 2:
                return new kv2[i];
            case 3:
                return new xk6[i];
            case 4:
                return new cc8[i];
            case 5:
                return new dy7[i];
            case 6:
                return new d1g[i];
            case 7:
                return new y0g[i];
            case 8:
                return new yk6[i];
            case 9:
                return new dc8[i];
            case 10:
                return new rod[i];
            case 11:
                return new sod[i];
            case 12:
                return new apd[i];
            case 13:
                return new kd8[i];
            case 14:
                return new epd[i];
            case 15:
                return new ld8[i];
            case 16:
                return new n75[i];
            case 17:
                return new wx9[i];
            case 18:
                return new xpd[i];
            case 19:
                return new iqd[i];
            case 20:
                return new qqd[i];
            case 21:
                return new brd[i];
            case 22:
                return new iva[i];
            case 23:
                return new x89[i];
            case 24:
                return new v89[i];
            case 25:
                return new kfc[i];
            case 26:
                return new urd[i];
            case 27:
                return new y89[i];
            case 28:
                return new z89[i];
            default:
                return new a99[i];
        }
    }
}
