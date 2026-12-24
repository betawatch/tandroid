// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_stickers_renameStickerSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zib implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zib(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        Class cls;
        ArrayList arrayList;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        float f;
        int M;
        suc sucVar;
        String str;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ajb ajbVar = (ajb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = ajbVar.e;
                int i3 = ajbVar.d;
                long j = ajbVar.f;
                int i4 = ajbVar.c;
                if (j != 0) {
                    gw0 g = gw0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = wib.b;
                        htc M2 = htc.M(wib.class);
                        M2.H = (TL_stars.StarsTransaction) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(htc.q(arrayList2.size(), 7));
                        arrayList2.add(htc.q(arrayList2.size(), 7));
                        arrayList2.add(htc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    ygb v = ygb.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && ud5.c(i4)) {
                        if (ajbVar.n == null) {
                            ajbVar.n = new hnc();
                        }
                        ajbVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        hnc hncVar = ajbVar.n;
                        td5 td5Var = ud5.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = hncVar.a;
                        HashSet hashSet2 = hncVar.a;
                        HashMap hashMap = hncVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        hncVar.b(4, new ArrayList(hashSet2));
                        if (td5Var == null || td5Var.g != null) {
                            cls = wib.class;
                        } else {
                            cls = wib.class;
                            if (System.currentTimeMillis() - td5Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + td5Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = td5Var.c;
                                wallettransaction.date = td5Var.d;
                                wallettransaction.peer = new enc(A);
                                arrayList2.add(gnc.i(wallettransaction, hncVar));
                            }
                        }
                        HashSet e = ud5.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) arrayList4.get(i7);
                            String str3 = starsTransaction.id;
                            if (str3 == null || ((!e.contains(str3) && (td5Var == null || !starsTransaction.id.equals(td5Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = wib.b;
                                htc M3 = htc.M(cls);
                                M3.H = starsTransaction;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((td5Var == null || !starsTransaction.id.equals(td5Var.g)) ? starsTransaction.id : td5Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = starsTransaction.pending && !starsTransaction.failed;
                                wallettransaction2.failed = starsTransaction.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new enc(A);
                                arrayList2.add(gnc.i(wallettransaction2, hncVar));
                            }
                            i3 = i2;
                            i7 = i8;
                            arrayList4 = arrayList;
                        }
                        i = i3;
                    } else {
                        i = i3;
                        ArrayList arrayList5 = arrayListArr[i];
                        int size3 = arrayList5.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList5.get(i10);
                            i10++;
                            int i11 = wib.b;
                            htc M4 = htc.M(wib.class);
                            M4.H = (TL_stars.StarsTransaction) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(htc.q(arrayList2.size(), 7));
                        arrayList2.add(htc.q(arrayList2.size(), 7));
                        arrayList2.add(htc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                iob iobVar = (iob) obj3;
                CharSequence charSequence = (CharSequence) obj;
                iobVar.p1.setText(charSequence);
                TLMethod_stickers_renameStickerSet tLMethod_stickers_renameStickerSet = new TLMethod_stickers_renameStickerSet();
                tLMethod_stickers_renameStickerSet.stickerset = x57.c0(iobVar.L1.set);
                tLMethod_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_stickers_renameStickerSet, new yj1((kyc) obj2, b2));
                break;
            case 2:
                qsb qsbVar = (qsb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (qsbVar.b2 || qsbVar.a2 != null) {
                    TLRPC.WebPage webPage = qsbVar.a2;
                    lsb lsbVar = new lsb(qsbVar, (byte) 0);
                    int i12 = osb.b;
                    htc M5 = htc.M(osb.class);
                    M5.H = webPage;
                    M5.E = lsbVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(htc.k(qsbVar.S1));
                arrayList6.add(htc.D(1, null));
                htc i13 = htc.i(2, xo6.M0(2131744084, null));
                i13.N(qsbVar.g2);
                arrayList6.add(i13);
                if (qsbVar.g2) {
                    arrayList6.add(htc.k(qsbVar.T1));
                }
                arrayList6.add(htc.D(3, null));
                arrayList6.add(htc.k(qsbVar.U1));
                break;
            case 3:
                svb svbVar = (svb) obj3;
                Float f2 = (Float) obj2;
                long duration = svbVar.b1.getDuration() < 100 ? svbVar.O1.h0 : svbVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                bsb bsbVar = svbVar.O1;
                float f3 = bsbVar.a0;
                float f4 = bsbVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                ivb ivbVar = svbVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                svbVar.Q1 = j3;
                ivbVar.m(j3);
                xub xubVar = svbVar.z1;
                if (xubVar != null) {
                    xubVar.setCoverTime(svbVar.Q1);
                }
                bsb bsbVar2 = svbVar.O1;
                if (bsbVar2 != null && bsbVar2.g) {
                    bsbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((kzb) obj3).g0((ArrayList) obj, (suc) obj2);
                break;
            case 5:
                ((d2c) obj3).L0((ArrayList) obj, (suc) obj2);
                break;
            case 6:
                c2c c2cVar = (c2c) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(htc.k(c2cVar.S1));
                arrayList7.add(htc.k(c2cVar.T1));
                break;
            case 7:
                ((cdc) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((vdc) obj3).g0((ArrayList) obj, (suc) obj2);
                break;
            case 9:
                kec kecVar = (kec) obj3;
                gb5 gb5Var = kecVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                kecVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                kecVar.w = paint;
                Bitmap bitmap2 = kecVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                kecVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, l8c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix, l8c.I.o() ? -0.02f : -0.04f);
                kecVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                kecVar.x = new Matrix();
                gb5Var.b(bitmap);
                vn0.d(gb5Var, kecVar.b);
                kecVar.J.d();
                break;
            case 10:
                voc vocVar = (voc) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                foc focVar = vocVar.x1;
                uoc uocVar = vocVar.G1;
                if (str4 != null) {
                    vocVar.N1 = false;
                    vocVar.y1.setText(vocVar.J0(str4));
                    uocVar.D(focVar);
                    break;
                } else if (!vocVar.L) {
                    if (vocVar.N1) {
                        vocVar.dismiss();
                        j38.e().k(j38.Y4, 1, xo6.M0(bool.booleanValue() ? 2131743393 : 2131743392, null));
                        break;
                    } else {
                        xyb.v(null, bool.booleanValue() ? 2131743393 : 2131743392, new d61((FrameLayout) vocVar.b, vocVar.K0), null);
                        qoc qocVar = vocVar.v1.e;
                        String str5 = vocVar.u1;
                        vocVar.t1 = str5;
                        qocVar.setText(voc.G0(str5, null, null));
                        uocVar.D(focVar);
                        break;
                    }
                }
                break;
            case 11:
                ((uuc) obj3).g0((ArrayList) obj, (suc) obj2);
                break;
            case 12:
                evc evcVar = (evc) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                dvc dvcVar = evcVar.U1;
                dvc dvcVar2 = evcVar.T1;
                if (dvcVar2 != null) {
                    ArrayList arrayList9 = dvcVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(htc.u(-2, xo6.M0(2131749254, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(v85.j((TL_stars.SavedStarGift) obj6, false, false));
                        }
                    }
                    if (!dvcVar2.e) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            htc q = htc.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = dvcVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(htc.u(-3, xo6.M0(2131749255, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(v85.j((TL_stars.SavedStarGift) obj7, false, false));
                            }
                        }
                        if (!dvcVar.e) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                htc q2 = htc.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(htc.g(xo6.M0(2131749879, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                mxc mxcVar = (mxc) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                uo9 uo9Var = mxcVar.m1;
                ((suc) obj2).J = true;
                lxc lxcVar = mxcVar.R1;
                if (lxcVar != null) {
                    arrayList11.add(htc.F(cn.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = lxcVar.b;
                    ArrayList arrayList12 = lxcVar.i;
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = lxcVar.e;
                    TLRPC.User f7 = hwc.h(i18).f();
                    String r = uwc.r(f7);
                    String M0 = xo6.M0(2131750398, null);
                    long j4 = lxcVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(kxc.i(f7, r, M0, j4 == f7.id));
                    TLRPC.User user = lxcVar.k;
                    if (user != null) {
                        arrayList11.add(kxc.i(user, uwc.r(user), null, true));
                    }
                    boolean z2 = tL_collectibleInfo.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = tL_collectibleInfo.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = g85.X0(l8c.u0(l8c.s6, lxcVar.f), A2);
                            arrayList11.add(kxc.i(null, xo6.M0(2131750397, null), spannableStringBuilder, z2));
                            nxc.a(lxcVar, arrayList11, 2131750723, lxcVar.g, "Subscribers");
                            nxc.a(lxcVar, arrayList11, 2131750697, lxcVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(htc.F(cn.M(14.0f)));
                                arrayList11.add(htc.v(xo6.M0(2131750724, null)));
                                long e2 = oxc.e(i18, lxcVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    TLRPC.User user2 = (TLRPC.User) obj8;
                                    float f9 = f8;
                                    arrayList11.add(kxc.i(user2, uwc.r(user2), xo6.M0(user2.id == e2 ? 2131750423 : 2131750399, str2), j4 == user2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(htc.F(cn.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                htc htcVar = (htc) arrayList11.get(i22);
                                if (htcVar.J(kxc.class)) {
                                    f = 56.0f;
                                } else if (htcVar.a == 28) {
                                    M = cn.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = cn.M(f);
                                i21 += M;
                            }
                            arrayList11.add(htc.F(Math.max(0, cn.M(2.0f) + (((((uo9Var.getMeasuredHeight() <= 0 ? uo9Var.getMeasuredHeight() : cn.q.y) - uo9Var.getPaddingBottom()) - cn.m) - (cn.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(kxc.i(null, xo6.M0(2131750397, null), spannableStringBuilder, z2));
                    nxc.a(lxcVar, arrayList11, 2131750723, lxcVar.g, "Subscribers");
                    nxc.a(lxcVar, arrayList11, 2131750697, lxcVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(htc.F(cn.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(htc.F(Math.max(0, cn.M(2.0f) + (((((uo9Var.getMeasuredHeight() <= 0 ? uo9Var.getMeasuredHeight() : cn.q.y) - uo9Var.getPaddingBottom()) - cn.m) - (cn.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                ied iedVar = (ied) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    iedVar.d1 = true;
                    iedVar.e1 = password.has_password;
                    za zaVar = iedVar.a;
                    if (zaVar != null && (sucVar = zaVar.j3) != null) {
                        sucVar.O(true);
                        break;
                    }
                }
                break;
            case 15:
                xcd xcdVar = (xcd) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    xcdVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        m31.u(T.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    xcdVar.a(str);
                    break;
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((cid) obj3).h = false;
                break;
        }
    }
}
