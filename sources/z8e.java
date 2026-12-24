// default package

import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z8e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ z8e(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        float f = 0.0f;
        double d = 0.0d;
        long j = 0;
        int i = 0;
        LatLng latLng = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        ArrayList arrayList = null;
        String str8 = null;
        PointF[] pointFArr = null;
        String str9 = null;
        switch (this.a) {
            case 0:
                int z = tmf.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        tmf.y(parcel, readInt);
                    } else {
                        i = tmf.u(parcel, readInt);
                    }
                }
                tmf.m(parcel, z);
                return new t8e(i);
            case 1:
                int z2 = tmf.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = tmf.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = tmf.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = tmf.n(parcel, readInt2);
                    } else if (c != 5) {
                        tmf.y(parcel, readInt2);
                    } else {
                        z4 = tmf.n(parcel, readInt2);
                    }
                }
                tmf.m(parcel, z2);
                return new v67(j2, j3, z3, z4);
            case 2:
                int z5 = tmf.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) tmf.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = tmf.q(parcel, readInt3);
                            break;
                        case 4:
                            f = tmf.r(parcel, readInt3);
                            break;
                        case 5:
                            i = tmf.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = tmf.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = tmf.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = tmf.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = tmf.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = tmf.l(parcel, readInt3, oi8.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt3);
                            break;
                    }
                }
                tmf.m(parcel, z5);
                pm2 pm2Var = new pm2();
                pm2Var.a = latLng;
                pm2Var.b = d;
                pm2Var.c = f;
                pm2Var.d = i;
                pm2Var.e = i2;
                pm2Var.f = f2;
                pm2Var.h = z6;
                pm2Var.n = z7;
                pm2Var.r = arrayList2;
                return pm2Var;
            case 3:
                int z8 = tmf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = tmf.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = tmf.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        tmf.y(parcel, readInt4);
                    } else {
                        i = tmf.u(parcel, readInt4);
                    }
                }
                tmf.m(parcel, z8);
                return new zq5(i, str9, bArr);
            case 4:
                int z9 = tmf.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) tmf.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        tmf.y(parcel, readInt5);
                    } else {
                        i = tmf.u(parcel, readInt5);
                    }
                }
                tmf.m(parcel, z9);
                return new txd(pointFArr, i);
            case 5:
                int z10 = tmf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                kcc kccVar = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    String str19 = str12;
                    switch ((char) readInt6) {
                        case 2:
                            str8 = tmf.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = tmf.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = tmf.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = tmf.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = tmf.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = tmf.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = tmf.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = tmf.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = tmf.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = tmf.l(parcel, readInt6, xgd.CREATOR);
                            break;
                        case '\f':
                            kccVar = (kcc) tmf.g(parcel, readInt6, kcc.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = tmf.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = tmf.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = tmf.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = tmf.l(parcel, readInt6, cc6.CREATOR);
                            break;
                        case 17:
                            z11 = tmf.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = tmf.l(parcel, readInt6, awc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = tmf.l(parcel, readInt6, v5c.CREATOR);
                            break;
                        case 20:
                            arrayList9 = tmf.l(parcel, readInt6, awc.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                tmf.m(parcel, z10);
                CommonWalletObject commonWalletObject = new CommonWalletObject();
                commonWalletObject.a = str8;
                commonWalletObject.b = str13;
                commonWalletObject.c = str14;
                commonWalletObject.d = str15;
                commonWalletObject.e = str16;
                commonWalletObject.f = str17;
                commonWalletObject.h = str11;
                commonWalletObject.n = str10;
                commonWalletObject.r = i;
                commonWalletObject.s = arrayList3;
                commonWalletObject.w = kccVar;
                commonWalletObject.x = arrayList4;
                commonWalletObject.y = str12;
                commonWalletObject.H = str18;
                commonWalletObject.I = arrayList6;
                commonWalletObject.J = z11;
                commonWalletObject.K = arrayList7;
                commonWalletObject.L = arrayList8;
                commonWalletObject.M = arrayList9;
                return commonWalletObject;
            case 6:
                int z12 = tmf.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = tmf.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = tmf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = tmf.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        tmf.y(parcel, readInt7);
                    } else {
                        z13 = tmf.n(parcel, readInt7);
                    }
                }
                tmf.m(parcel, z12);
                return new vu2(i, i3, i4, z13);
            case 7:
                int z14 = tmf.z(parcel);
                ryc rycVar = null;
                mre mreVar = null;
                t70 t70Var = null;
                z4f z4fVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        rycVar = (ryc) tmf.g(parcel, readInt8, ryc.CREATOR);
                    } else if (c5 == 2) {
                        mreVar = (mre) tmf.g(parcel, readInt8, mre.CREATOR);
                    } else if (c5 == 3) {
                        t70Var = (t70) tmf.g(parcel, readInt8, t70.CREATOR);
                    } else if (c5 == 4) {
                        z4fVar = (z4f) tmf.g(parcel, readInt8, z4f.CREATOR);
                    } else if (c5 != 5) {
                        tmf.y(parcel, readInt8);
                    } else {
                        str20 = tmf.h(parcel, readInt8);
                    }
                }
                tmf.m(parcel, z14);
                return new s70(rycVar, mreVar, t70Var, z4fVar, str20);
            case 8:
                int z15 = tmf.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = tmf.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = tmf.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = tmf.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = tmf.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        tmf.y(parcel, readInt9);
                    } else {
                        j6 = tmf.w(parcel, readInt9);
                    }
                }
                tmf.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = tmf.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                o77 o77Var = null;
                Boolean bool = null;
                long[] jArr = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 2:
                            mediaInfo = (MediaInfo) tmf.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            o77Var = (o77) tmf.g(parcel, readInt10, o77.CREATOR);
                            break;
                        case 4:
                            bool = tmf.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = tmf.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = tmf.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = tmf.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = tmf.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = tmf.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = tmf.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = tmf.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = tmf.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = tmf.w(parcel, readInt10);
                            break;
                        default:
                            tmf.y(parcel, readInt10);
                            break;
                    }
                }
                tmf.m(parcel, z16);
                Pattern pattern = vg1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new x67(mediaInfo, o77Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new x67(mediaInfo, o77Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = tmf.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        tmf.y(parcel, readInt11);
                    } else {
                        i = tmf.u(parcel, readInt11);
                    }
                }
                tmf.m(parcel, z17);
                return new tae(i);
            case 11:
                int z18 = tmf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = tmf.l(parcel, readInt12, lld.CREATOR);
                    } else if (c7 == 3) {
                        bundle = tmf.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        tmf.y(parcel, readInt12);
                    } else {
                        i = tmf.u(parcel, readInt12);
                    }
                }
                tmf.m(parcel, z18);
                return new z67(arrayList, bundle, i);
            case 12:
                int z19 = tmf.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = tmf.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = tmf.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = tmf.l(parcel, readInt13, z67.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = tmf.l(parcel, readInt13, lld.CREATOR);
                    } else if (c8 != 6) {
                        tmf.y(parcel, readInt13);
                    } else {
                        d = tmf.q(parcel, readInt13);
                    }
                }
                tmf.m(parcel, z19);
                n77 n77Var = new n77();
                n77Var.a = i;
                n77Var.b = str7;
                n77Var.c = arrayList10;
                n77Var.d = arrayList11;
                n77Var.e = d;
                return n77Var;
            case 13:
                int z20 = tmf.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = tmf.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = tmf.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = tmf.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = tmf.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        tmf.y(parcel, readInt14);
                    } else {
                        z24 = tmf.n(parcel, readInt14);
                    }
                }
                tmf.m(parcel, z20);
                return new ibe(i5, z21, z22, z23, z24);
            case 14:
                int z25 = tmf.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                n77 n77Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = tmf.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = tmf.h(parcel, readInt15);
                            break;
                        case 4:
                            i = tmf.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = tmf.h(parcel, readInt15);
                            break;
                        case 6:
                            n77Var2 = (n77) tmf.g(parcel, readInt15, n77.CREATOR);
                            break;
                        case 7:
                            i6 = tmf.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = tmf.l(parcel, readInt15, p77.CREATOR);
                            break;
                        case '\t':
                            i7 = tmf.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = tmf.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = tmf.n(parcel, readInt15);
                            break;
                        default:
                            tmf.y(parcel, readInt15);
                            break;
                    }
                }
                tmf.m(parcel, z25);
                o77 o77Var2 = new o77();
                o77Var2.a = str6;
                o77Var2.b = str28;
                o77Var2.c = i;
                o77Var2.d = str29;
                o77Var2.e = n77Var2;
                o77Var2.f = i6;
                o77Var2.h = arrayList12;
                o77Var2.n = i7;
                o77Var2.r = j;
                o77Var2.s = z26;
                return o77Var2;
            case 15:
                int z27 = tmf.z(parcel);
                double d3 = 0.0d;
                double d4 = 0.0d;
                double d5 = 0.0d;
                int i8 = 0;
                boolean z28 = false;
                MediaInfo mediaInfo2 = null;
                long[] jArr2 = null;
                String str30 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            mediaInfo2 = (MediaInfo) tmf.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = tmf.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = tmf.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = tmf.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = tmf.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = tmf.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = tmf.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = tmf.h(parcel, readInt16);
                            break;
                        default:
                            tmf.y(parcel, readInt16);
                            break;
                    }
                }
                tmf.m(parcel, z27);
                return new p77(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = tmf.z(parcel);
                double d6 = 0.0d;
                double d7 = 0.0d;
                long j9 = 0;
                long j10 = 0;
                long j11 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                boolean z30 = false;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean z31 = false;
                MediaInfo mediaInfo3 = null;
                long[] jArr3 = null;
                String str31 = null;
                ArrayList arrayList13 = null;
                ea eaVar = null;
                p1d p1dVar = null;
                v67 v67Var = null;
                o77 o77Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) tmf.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = tmf.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = tmf.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = tmf.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = tmf.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = tmf.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = tmf.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = tmf.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = tmf.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = tmf.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = tmf.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = tmf.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = tmf.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = tmf.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = tmf.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = tmf.l(parcel, readInt17, p77.CREATOR);
                            break;
                        case 18:
                            z31 = tmf.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) tmf.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            p1dVar = (p1d) tmf.g(parcel, readInt17, p1d.CREATOR);
                            break;
                        case 21:
                            v67Var = (v67) tmf.g(parcel, readInt17, v67.CREATOR);
                            break;
                        case 22:
                            o77Var3 = (o77) tmf.g(parcel, readInt17, o77.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt17);
                            break;
                    }
                }
                tmf.m(parcel, z29);
                return new td7(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, p1dVar, v67Var, o77Var3);
            case 17:
                int z32 = tmf.z(parcel);
                long j12 = 0;
                int i15 = 0;
                int i16 = 0;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                ArrayList arrayList14 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            j12 = tmf.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = tmf.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = tmf.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = tmf.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = tmf.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = tmf.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = tmf.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = tmf.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = tmf.h(parcel, readInt18);
                            break;
                        default:
                            tmf.y(parcel, readInt18);
                            break;
                    }
                }
                tmf.m(parcel, z32);
                Pattern pattern2 = vg1.a;
                if (str32 != null) {
                    try {
                        jSONObject2 = new JSONObject(str32);
                    } catch (JSONException unused2) {
                    }
                    return new MediaTrack(j12, i15, str33, str34, str35, str36, i16, arrayList14, jSONObject2);
                }
                jSONObject2 = null;
                return new MediaTrack(j12, i15, str33, str34, str35, str36, i16, arrayList14, jSONObject2);
            case 18:
                int z33 = tmf.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = tmf.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = tmf.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        tmf.y(parcel, readInt19);
                    } else {
                        j13 = tmf.w(parcel, readInt19);
                    }
                }
                tmf.m(parcel, z33);
                return new k9e(j13, j14, z34);
            case 19:
                int z35 = tmf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        tmf.y(parcel, readInt20);
                    } else {
                        str5 = tmf.h(parcel, readInt20);
                    }
                }
                tmf.m(parcel, z35);
                pc4 pc4Var = new pc4();
                pc4Var.a = str5;
                return pc4Var;
            case 20:
                int z36 = tmf.z(parcel);
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                boolean z37 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            i = tmf.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = tmf.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = tmf.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = tmf.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = tmf.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = tmf.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = tmf.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = tmf.h(parcel, readInt21);
                            break;
                        default:
                            tmf.y(parcel, readInt21);
                            break;
                    }
                }
                tmf.m(parcel, z36);
                jh0 jh0Var = new jh0();
                jh0Var.a = i;
                jh0Var.b = i17;
                jh0Var.c = i18;
                jh0Var.d = i19;
                jh0Var.e = i20;
                jh0Var.f = i21;
                jh0Var.h = z37;
                jh0Var.n = str4;
                return jh0Var;
            case 21:
                int z38 = tmf.z(parcel);
                float f3 = Float.MAX_VALUE;
                float f4 = Float.MAX_VALUE;
                float f5 = Float.MAX_VALUE;
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                float f10 = 0.0f;
                float f11 = 0.0f;
                float f12 = 0.0f;
                float f13 = -1.0f;
                int i22 = 0;
                int i23 = 0;
                LandmarkParcel[] landmarkParcelArr = null;
                txd[] txdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = tmf.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = tmf.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = tmf.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = tmf.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = tmf.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = tmf.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = tmf.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = tmf.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) tmf.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = tmf.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = tmf.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = tmf.r(parcel, readInt22);
                            break;
                        case '\r':
                            txdVarArr = (txd[]) tmf.k(parcel, readInt22, txd.CREATOR);
                            break;
                        case 14:
                            f5 = tmf.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = tmf.r(parcel, readInt22);
                            break;
                        default:
                            tmf.y(parcel, readInt22);
                            break;
                    }
                }
                tmf.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, txdVarArr, f13);
            case 22:
                int z39 = tmf.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = tmf.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        tmf.y(parcel, readInt23);
                    } else {
                        str37 = tmf.h(parcel, readInt23);
                    }
                }
                tmf.m(parcel, z39);
                bc6 bc6Var = new bc6();
                bc6Var.a = str3;
                bc6Var.b = str37;
                return bc6Var;
            case 23:
                int z40 = tmf.z(parcel);
                int i24 = 0;
                int i25 = 0;
                boolean z41 = false;
                boolean z42 = false;
                boolean z43 = false;
                int i26 = 0;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                ArrayList arrayList15 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str38 = tmf.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = tmf.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = tmf.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = tmf.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = tmf.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = tmf.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = tmf.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = tmf.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = tmf.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = tmf.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = tmf.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = tmf.j(parcel, readInt24);
                            break;
                        default:
                            tmf.y(parcel, readInt24);
                            break;
                    }
                }
                tmf.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = tmf.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                e4e e4eVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = tmf.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = tmf.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = tmf.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = tmf.h(parcel, readInt25);
                            break;
                        case 5:
                            e4eVar = (e4e) tmf.g(parcel, readInt25, e4e.CREATOR);
                            break;
                        case 6:
                            str47 = tmf.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = tmf.a(parcel, readInt25);
                            break;
                        default:
                            tmf.y(parcel, readInt25);
                            break;
                    }
                }
                tmf.m(parcel, z44);
                return new w9e(str43, str44, str45, str46, e4eVar, str47, bundle2);
            case 25:
                int z45 = tmf.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = tmf.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        tmf.y(parcel, readInt26);
                    } else {
                        str2 = tmf.h(parcel, readInt26);
                    }
                }
                tmf.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = tmf.z(parcel);
                ij4 ij4Var = null;
                k5g k5gVar = null;
                cxc cxcVar = null;
                iag iagVar = null;
                lyd lydVar = null;
                wyd wydVar = null;
                t7g t7gVar = null;
                nzd nzdVar = null;
                cd5 cd5Var = null;
                r0e r0eVar = null;
                b3e b3eVar = null;
                yzd yzdVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            ij4Var = (ij4) tmf.g(parcel, readInt27, ij4.CREATOR);
                            break;
                        case 3:
                            k5gVar = (k5g) tmf.g(parcel, readInt27, k5g.CREATOR);
                            break;
                        case 4:
                            cxcVar = (cxc) tmf.g(parcel, readInt27, cxc.CREATOR);
                            break;
                        case 5:
                            iagVar = (iag) tmf.g(parcel, readInt27, iag.CREATOR);
                            break;
                        case 6:
                            lydVar = (lyd) tmf.g(parcel, readInt27, lyd.CREATOR);
                            break;
                        case 7:
                            wydVar = (wyd) tmf.g(parcel, readInt27, wyd.CREATOR);
                            break;
                        case '\b':
                            t7gVar = (t7g) tmf.g(parcel, readInt27, t7g.CREATOR);
                            break;
                        case '\t':
                            nzdVar = (nzd) tmf.g(parcel, readInt27, nzd.CREATOR);
                            break;
                        case '\n':
                            cd5Var = (cd5) tmf.g(parcel, readInt27, cd5.CREATOR);
                            break;
                        case 11:
                            r0eVar = (r0e) tmf.g(parcel, readInt27, r0e.CREATOR);
                            break;
                        case '\f':
                            b3eVar = (b3e) tmf.g(parcel, readInt27, b3e.CREATOR);
                            break;
                        case '\r':
                            yzdVar = (yzd) tmf.g(parcel, readInt27, yzd.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt27);
                            break;
                    }
                }
                tmf.m(parcel, z46);
                return new r70(ij4Var, k5gVar, cxcVar, iagVar, lydVar, wydVar, t7gVar, nzdVar, cd5Var, r0eVar, b3eVar, yzdVar);
            case 27:
                int z47 = tmf.z(parcel);
                String str48 = null;
                String str49 = null;
                ArrayList arrayList16 = null;
                String str50 = null;
                Uri uri = null;
                String str51 = null;
                String str52 = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 2:
                            str48 = tmf.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = tmf.h(parcel, readInt28);
                            break;
                        case 4:
                            tmf.l(parcel, readInt28, lld.CREATOR);
                            break;
                        case 5:
                            arrayList16 = tmf.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = tmf.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) tmf.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = tmf.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = tmf.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = tmf.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = tmf.o(parcel, readInt28);
                            break;
                        default:
                            tmf.y(parcel, readInt28);
                            break;
                    }
                }
                tmf.m(parcel, z47);
                return new xt(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = tmf.z(parcel);
                long j15 = Long.MAX_VALUE;
                boolean z49 = false;
                boolean z50 = false;
                boolean z51 = false;
                boolean z52 = false;
                LocationRequest locationRequest = null;
                ArrayList arrayList17 = null;
                String str53 = null;
                String str54 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt29 = parcel.readInt();
                    char c13 = (char) readInt29;
                    if (c13 == 1) {
                        locationRequest = (LocationRequest) tmf.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = tmf.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = tmf.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = tmf.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = tmf.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = tmf.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = tmf.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = tmf.w(parcel, readInt29);
                                break;
                            default:
                                tmf.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = tmf.l(parcel, readInt29, vn2.CREATOR);
                    }
                }
                tmf.m(parcel, z48);
                return new ahe(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = tmf.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = tmf.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        tmf.y(parcel, readInt30);
                    } else {
                        str55 = tmf.h(parcel, readInt30);
                    }
                }
                tmf.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new t8e[i];
            case 1:
                return new v67[i];
            case 2:
                return new pm2[i];
            case 3:
                return new zq5[i];
            case 4:
                return new txd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new vu2[i];
            case 7:
                return new s70[i];
            case 8:
                return new ea[i];
            case 9:
                return new x67[i];
            case 10:
                return new tae[i];
            case 11:
                return new z67[i];
            case 12:
                return new n77[i];
            case 13:
                return new ibe[i];
            case 14:
                return new o77[i];
            case 15:
                return new p77[i];
            case 16:
                return new td7[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new k9e[i];
            case 19:
                return new pc4[i];
            case 20:
                return new jh0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new bc6[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new w9e[i];
            case 25:
                return new Scope[i];
            case 26:
                return new r70[i];
            case 27:
                return new xt[i];
            case 28:
                return new ahe[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
