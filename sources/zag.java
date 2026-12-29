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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zag implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ zag(byte b) {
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
        ht htVar = null;
        te1 te1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = m0i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = m0i.u(parcel, readInt);
                    } else if (c != 3) {
                        m0i.y(parcel, readInt);
                    } else {
                        strArr = m0i.i(parcel, readInt);
                    }
                }
                m0i.m(parcel, z7);
                mg0 mg0Var = new mg0();
                mg0Var.a = i;
                mg0Var.b = strArr;
                return mg0Var;
            case 1:
                int z8 = m0i.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        m0i.y(parcel, readInt2);
                    } else {
                        intent = (Intent) m0i.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                m0i.m(parcel, z8);
                return new ql2(intent);
            case 2:
                int z9 = m0i.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = m0i.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = m0i.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) m0i.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = m0i.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        m0i.y(parcel, readInt3);
                    } else {
                        num = m0i.v(parcel, readInt3);
                    }
                }
                m0i.m(parcel, z9);
                return new wu2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = m0i.z(parcel);
                hl6 hl6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) m0i.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        m0i.y(parcel, readInt4);
                    } else {
                        hl6Var = (hl6) m0i.g(parcel, readInt4, hl6.CREATOR);
                    }
                }
                m0i.m(parcel, z10);
                return new gl6(status, hl6Var);
            case 4:
                int z11 = m0i.z(parcel);
                se1 se1Var = null;
                UserAddress userAddress = null;
                id8 id8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = m0i.h(parcel, readInt5);
                            break;
                        case 2:
                            se1Var = (se1) m0i.g(parcel, readInt5, se1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) m0i.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            id8Var = (id8) m0i.g(parcel, readInt5, id8.CREATOR);
                            break;
                        case 5:
                            str11 = m0i.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = m0i.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = m0i.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = m0i.a(parcel, readInt5);
                            break;
                        default:
                            m0i.y(parcel, readInt5);
                            break;
                    }
                }
                m0i.m(parcel, z11);
                fc8 fc8Var = new fc8();
                fc8Var.a = str9;
                fc8Var.b = se1Var;
                fc8Var.c = userAddress;
                fc8Var.d = id8Var;
                fc8Var.e = str11;
                fc8Var.f = bundle2;
                fc8Var.h = str12;
                fc8Var.n = bundle3;
                return fc8Var;
            case 5:
                int z12 = m0i.z(parcel);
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
                            arrayList2 = m0i.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = m0i.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = m0i.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = m0i.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = m0i.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = m0i.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = m0i.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = m0i.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = m0i.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = m0i.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = m0i.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = m0i.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = m0i.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = m0i.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = m0i.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = m0i.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = m0i.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = m0i.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = m0i.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = m0i.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = m0i.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = m0i.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = m0i.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = m0i.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = m0i.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = m0i.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = m0i.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = m0i.u(parcel, readInt6);
                            break;
                        case ex7.S /* 30 */:
                            i34 = m0i.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = m0i.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = m0i.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = m0i.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = m0i.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = m0i.n(parcel, readInt6);
                            break;
                        default:
                            m0i.y(parcel, readInt6);
                            break;
                    }
                }
                m0i.m(parcel, z12);
                return new ky7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = m0i.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = m0i.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = m0i.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        m0i.y(parcel, readInt7);
                    } else {
                        z17 = m0i.n(parcel, readInt7);
                    }
                }
                m0i.m(parcel, z15);
                return new vni(i7, z16, z17);
            case 7:
                int z18 = m0i.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        m0i.y(parcel, readInt8);
                    } else {
                        z6 = m0i.n(parcel, readInt8);
                    }
                }
                m0i.m(parcel, z18);
                return new qni(z6);
            case 8:
                int z19 = m0i.z(parcel);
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
                            z20 = m0i.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = m0i.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = m0i.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = m0i.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = m0i.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = m0i.n(parcel, readInt9);
                            break;
                        default:
                            m0i.y(parcel, readInt9);
                            break;
                    }
                }
                m0i.m(parcel, z19);
                return new hl6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = m0i.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                lta ltaVar = null;
                ArrayList arrayList3 = null;
                jd8 jd8Var = null;
                s0f s0fVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = m0i.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = m0i.n(parcel, readInt10);
                            break;
                        case 3:
                            te1Var = (te1) m0i.g(parcel, readInt10, te1.CREATOR);
                            break;
                        case 4:
                            z28 = m0i.n(parcel, readInt10);
                            break;
                        case 5:
                            ltaVar = (lta) m0i.g(parcel, readInt10, lta.CREATOR);
                            break;
                        case 6:
                            arrayList3 = m0i.e(parcel, readInt10);
                            break;
                        case 7:
                            jd8Var = (jd8) m0i.g(parcel, readInt10, jd8.CREATOR);
                            break;
                        case '\b':
                            s0fVar = (s0f) m0i.g(parcel, readInt10, s0f.CREATOR);
                            break;
                        case '\t':
                            z = m0i.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = m0i.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = m0i.a(parcel, readInt10);
                            break;
                        default:
                            m0i.y(parcel, readInt10);
                            break;
                    }
                }
                m0i.m(parcel, z26);
                gc8 gc8Var = new gc8();
                gc8Var.a = z5;
                gc8Var.b = z27;
                gc8Var.c = te1Var;
                gc8Var.d = z28;
                gc8Var.e = ltaVar;
                gc8Var.f = arrayList3;
                gc8Var.h = jd8Var;
                gc8Var.n = s0fVar;
                gc8Var.r = z;
                gc8Var.s = str14;
                gc8Var.w = bundle4;
                return gc8Var;
            case 10:
                int z29 = m0i.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                egg eggVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = m0i.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = m0i.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = m0i.u(parcel, readInt11);
                            break;
                        case 5:
                            htVar = (ht) m0i.g(parcel, readInt11, ht.CREATOR);
                            break;
                        case 6:
                            i38 = m0i.u(parcel, readInt11);
                            break;
                        case 7:
                            eggVar = (egg) m0i.g(parcel, readInt11, egg.CREATOR);
                            break;
                        case '\b':
                            d2 = m0i.q(parcel, readInt11);
                            break;
                        default:
                            m0i.y(parcel, readInt11);
                            break;
                    }
                }
                m0i.m(parcel, z29);
                rbg rbgVar = new rbg();
                rbgVar.a = d;
                rbgVar.b = z4;
                rbgVar.c = i37;
                rbgVar.d = htVar;
                rbgVar.e = i38;
                rbgVar.f = eggVar;
                rbgVar.h = d2;
                return rbgVar;
            case 11:
                int z30 = m0i.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        m0i.y(parcel, readInt12);
                    } else {
                        j = m0i.w(parcel, readInt12);
                    }
                }
                m0i.m(parcel, z30);
                return new tbg(j);
            case 12:
                int z31 = m0i.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = m0i.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = m0i.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = m0i.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        m0i.y(parcel, readInt13);
                    } else {
                        j4 = m0i.w(parcel, readInt13);
                    }
                }
                m0i.m(parcel, z31);
                return new bcg(i39, i40, j3, j4);
            case 13:
                int z32 = m0i.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = m0i.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        m0i.y(parcel, readInt14);
                    } else {
                        str8 = m0i.h(parcel, readInt14);
                    }
                }
                m0i.m(parcel, z32);
                id8 id8Var2 = new id8();
                id8Var2.a = i6;
                id8Var2.b = str8;
                return id8Var2;
            case 14:
                int z33 = m0i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        m0i.y(parcel, readInt15);
                    } else {
                        z3 = m0i.n(parcel, readInt15);
                    }
                }
                m0i.m(parcel, z33);
                return new ecg(z3);
            case 15:
                int z34 = m0i.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = m0i.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        m0i.y(parcel, readInt16);
                    } else {
                        bundle = m0i.a(parcel, readInt16);
                    }
                }
                m0i.m(parcel, z34);
                jd8 jd8Var2 = new jd8();
                jd8Var2.a = i5;
                jd8Var2.b = bundle;
                return jd8Var2;
            case 16:
                int z35 = m0i.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        m0i.y(parcel, readInt17);
                    } else {
                        z2 = m0i.n(parcel, readInt17);
                    }
                }
                m0i.m(parcel, z35);
                return new u85(z2);
            case 17:
                int z36 = m0i.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = m0i.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = m0i.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = m0i.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = m0i.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        m0i.y(parcel, readInt18);
                    } else {
                        i43 = m0i.u(parcel, readInt18);
                    }
                }
                m0i.m(parcel, z36);
                return new tw9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = m0i.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        m0i.y(parcel, readInt19);
                    } else {
                        str7 = m0i.h(parcel, readInt19);
                    }
                }
                m0i.m(parcel, z39);
                return new vcg(str7);
            case 19:
                int z40 = m0i.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = m0i.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = m0i.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = m0i.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        m0i.y(parcel, readInt20);
                    } else {
                        i4 = m0i.u(parcel, readInt20);
                    }
                }
                m0i.m(parcel, z40);
                return new gdg(bArr2 == null ? null : lgh.o(bArr2.length, bArr2), bArr3 == null ? null : lgh.o(bArr3.length, bArr3), bArr4 != null ? lgh.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = m0i.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = m0i.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = m0i.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = m0i.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        m0i.y(parcel, readInt21);
                    } else {
                        i44 = m0i.u(parcel, readInt21);
                    }
                }
                m0i.m(parcel, z41);
                return new odg(i3, i44, str6, str15);
            case 21:
                int z42 = m0i.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        m0i.y(parcel, readInt22);
                    } else {
                        bArr = m0i.c(parcel, readInt22);
                    }
                }
                m0i.m(parcel, z42);
                return new zdg(bArr);
            case 22:
                int z43 = m0i.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        m0i.y(parcel, readInt23);
                    } else {
                        arrayList = m0i.j(parcel, readInt23);
                    }
                }
                m0i.m(parcel, z43);
                lta ltaVar2 = new lta();
                ltaVar2.a = arrayList;
                return ltaVar2;
            case 23:
                int z44 = m0i.z(parcel);
                g89 g89Var = null;
                j89 j89Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                g70 g70Var = null;
                Integer num2 = null;
                fse fseVar = null;
                String str16 = null;
                z60 z60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            g89Var = (g89) m0i.g(parcel, readInt24, g89.CREATOR);
                            break;
                        case 3:
                            j89Var = (j89) m0i.g(parcel, readInt24, j89.CREATOR);
                            break;
                        case 4:
                            bArr5 = m0i.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = m0i.l(parcel, readInt24, f89.CREATOR);
                            break;
                        case 6:
                            int x = m0i.x(parcel, readInt24);
                            if (x != 0) {
                                m0i.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = m0i.l(parcel, readInt24, e89.CREATOR);
                            break;
                        case '\b':
                            g70Var = (g70) m0i.g(parcel, readInt24, g70.CREATOR);
                            break;
                        case '\t':
                            num2 = m0i.v(parcel, readInt24);
                            break;
                        case '\n':
                            fseVar = (fse) m0i.g(parcel, readInt24, fse.CREATOR);
                            break;
                        case 11:
                            str16 = m0i.h(parcel, readInt24);
                            break;
                        case '\f':
                            z60Var = (z60) m0i.g(parcel, readInt24, z60.CREATOR);
                            break;
                        case '\r':
                            str17 = m0i.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) m0i.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt24);
                            break;
                    }
                }
                m0i.m(parcel, z44);
                return new d89(g89Var, j89Var, bArr5, arrayList4, d3, arrayList5, g70Var, num2, fseVar, str16, z60Var, str17, resultReceiver);
            case 24:
                int z45 = m0i.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                d70 d70Var = null;
                c70 c70Var = null;
                e70 e70Var = null;
                a70 a70Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = m0i.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = m0i.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = m0i.b(parcel, readInt25);
                            break;
                        case 4:
                            d70Var = (d70) m0i.g(parcel, readInt25, d70.CREATOR);
                            break;
                        case 5:
                            c70Var = (c70) m0i.g(parcel, readInt25, c70.CREATOR);
                            break;
                        case 6:
                            e70Var = (e70) m0i.g(parcel, readInt25, e70.CREATOR);
                            break;
                        case 7:
                            a70Var = (a70) m0i.g(parcel, readInt25, a70.CREATOR);
                            break;
                        case '\b':
                            str20 = m0i.h(parcel, readInt25);
                            break;
                        case '\t':
                            m0i.h(parcel, readInt25);
                            break;
                        default:
                            m0i.y(parcel, readInt25);
                            break;
                    }
                }
                m0i.m(parcel, z45);
                return new b89(str18, str19, bArr6, d70Var, c70Var, e70Var, a70Var, str20);
            case 25:
                int z46 = m0i.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = m0i.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = m0i.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        m0i.y(parcel, readInt26);
                    } else {
                        str21 = m0i.h(parcel, readInt26);
                    }
                }
                m0i.m(parcel, z46);
                s0f s0fVar2 = new s0f();
                s0fVar2.a = i2;
                s0fVar2.b = str5;
                s0fVar2.c = str21;
                return s0fVar2;
            case 26:
                int z47 = m0i.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = m0i.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        m0i.y(parcel, readInt27);
                    } else {
                        arrayList6 = m0i.l(parcel, readInt27, weh.CREATOR);
                    }
                }
                m0i.m(parcel, z47);
                return new seg(str4, arrayList6);
            case 27:
                int z48 = m0i.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = m0i.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = m0i.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        m0i.y(parcel, readInt28);
                    } else {
                        arrayList7 = m0i.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                m0i.m(parcel, z48);
                return new e89(str3, bArr7, arrayList7);
            case 28:
                int z49 = m0i.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = m0i.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        m0i.y(parcel, readInt29);
                    } else {
                        num3 = m0i.v(parcel, readInt29);
                    }
                }
                m0i.m(parcel, z49);
                return new f89(str2, num3.intValue());
            default:
                int z50 = m0i.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = m0i.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = m0i.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        m0i.y(parcel, readInt30);
                    } else {
                        str23 = m0i.h(parcel, readInt30);
                    }
                }
                m0i.m(parcel, z50);
                return new g89(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mg0[i];
            case 1:
                return new ql2[i];
            case 2:
                return new wu2[i];
            case 3:
                return new gl6[i];
            case 4:
                return new fc8[i];
            case 5:
                return new ky7[i];
            case 6:
                return new vni[i];
            case 7:
                return new qni[i];
            case 8:
                return new hl6[i];
            case 9:
                return new gc8[i];
            case 10:
                return new rbg[i];
            case 11:
                return new tbg[i];
            case 12:
                return new bcg[i];
            case 13:
                return new id8[i];
            case 14:
                return new ecg[i];
            case 15:
                return new jd8[i];
            case 16:
                return new u85[i];
            case 17:
                return new tw9[i];
            case 18:
                return new vcg[i];
            case 19:
                return new gdg[i];
            case 20:
                return new odg[i];
            case 21:
                return new zdg[i];
            case 22:
                return new lta[i];
            case 23:
                return new d89[i];
            case 24:
                return new b89[i];
            case 25:
                return new s0f[i];
            case 26:
                return new seg[i];
            case 27:
                return new e89[i];
            case 28:
                return new f89[i];
            default:
                return new g89[i];
        }
    }
}
