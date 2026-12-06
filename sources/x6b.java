// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6b implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        hhc hhcVar;
        String str3;
        byte b = this.a;
        byte b2 = 3;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                z6b z6bVar = (z6b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = z6bVar.e;
                int i4 = z6bVar.d;
                long j = z6bVar.f;
                int i5 = z6bVar.c;
                if (j == 0) {
                    x4b v = x4b.v(i5, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && y55.c(i5)) {
                        if (z6bVar.n == null) {
                            z6bVar.n = new cac();
                        }
                        z6bVar.r = c.D(i5).y();
                        ArrayList arrayList3 = arrayListArr[i4];
                        cac cacVar = z6bVar.n;
                        x55 x55Var = y55.b[i5];
                        String y = c.D(i5).y();
                        HashSet hashSet = cacVar.a;
                        HashSet hashSet2 = cacVar.a;
                        HashMap hashMap = cacVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        cacVar.b(4, new ArrayList(hashSet2));
                        if (x55Var == null || x55Var.g != null) {
                            str = "earnings:";
                        } else if (System.currentTimeMillis() - x55Var.e > 600000 || i4 == 1) {
                            str = "earnings:";
                        } else {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            str = "earnings:";
                            wallettransaction.id = str + x55Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = x55Var.c;
                            wallettransaction.date = x55Var.d;
                            wallettransaction.peer = new z9c(y);
                            arrayList2.add(bac.i(wallettransaction, cacVar));
                        }
                        HashSet e = y55.e(i5);
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList3.get(i6);
                            i6++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e.contains(str4) && (x55Var == null || !starsTransaction.id.equals(x55Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList3;
                                i2 = i4;
                                int i7 = u6b.b;
                                yfc L = yfc.L(u6b.class);
                                L.H = starsTransaction;
                                L.r = false;
                                arrayList2.add(L);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str);
                                if (x55Var != null) {
                                    arrayList = arrayList3;
                                    if (starsTransaction.id.equals(x55Var.g)) {
                                        str2 = x55Var.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        i2 = i4;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new z9c(y);
                                        arrayList2.add(bac.i(wallettransaction2, cacVar));
                                    }
                                } else {
                                    arrayList = arrayList3;
                                }
                                str2 = starsTransaction.id;
                                sb.append(str2);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                wallettransaction2.failed = starsTransaction.failed;
                                i2 = i4;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new z9c(y);
                                arrayList2.add(bac.i(wallettransaction2, cacVar));
                            }
                            arrayList3 = arrayList;
                            i4 = i2;
                        }
                        i = i4;
                    } else {
                        i = i4;
                        ArrayList arrayList4 = arrayListArr[i];
                        int size2 = arrayList4.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj5 = arrayList4.get(i8);
                            i8++;
                            int i9 = u6b.b;
                            yfc L2 = yfc.L(u6b.class);
                            L2.H = (TL_stars.StarsTransaction) obj5;
                            L2.r = false;
                            arrayList2.add(L2);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    ou0 g = ou0.g(i5);
                    ArrayList arrayList5 = g.k(j).a[i4];
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj6 = arrayList5.get(i3);
                        i3++;
                        int i10 = u6b.b;
                        yfc L3 = yfc.L(u6b.class);
                        L3.H = (TL_stars.StarsTransaction) obj6;
                        L3.r = true;
                        arrayList2.add(L3);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                icb icbVar = (icb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                icbVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = yw6.b0(icbVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(uic.t0).sendRequest(tL_stickers_renameStickerSet, new bi1((mkc) obj2, b2));
                break;
            case 2:
                jgb jgbVar = (jgb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (jgbVar.Y1 || jgbVar.X1 != null) {
                    TLRPC.WebPage webPage = jgbVar.X1;
                    egb egbVar = new egb(jgbVar, (byte) 0);
                    int i11 = hgb.b;
                    yfc L4 = yfc.L(hgb.class);
                    L4.H = webPage;
                    L4.E = egbVar;
                    arrayList6.add(L4);
                }
                arrayList6.add(yfc.k(jgbVar.P1));
                arrayList6.add(yfc.C(1, null));
                yfc i12 = yfc.i(2, fg6.M0(2131744233, null));
                i12.M(jgbVar.d2);
                arrayList6.add(i12);
                if (jgbVar.d2) {
                    arrayList6.add(yfc.k(jgbVar.Q1));
                }
                arrayList6.add(yfc.C(3, null));
                arrayList6.add(yfc.k(jgbVar.R1));
                break;
            case 3:
                kjb kjbVar = (kjb) obj3;
                Float f = (Float) obj2;
                long duration = kjbVar.Y0.getDuration() < 100 ? kjbVar.L1.h0 : kjbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                ufb ufbVar = kjbVar.L1;
                float f2 = ufbVar.a0;
                float f3 = ufbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j2 = (long) (f4 * f5);
                zib zibVar = kjbVar.Y0;
                long j3 = (long) ((f3 * f5) + j2);
                kjbVar.N1 = j3;
                zibVar.m(j3);
                oib oibVar = kjbVar.w1;
                if (oibVar != null) {
                    oibVar.setCoverTime(kjbVar.N1);
                }
                ufb ufbVar2 = kjbVar.L1;
                if (ufbVar2 != null && ufbVar2.g) {
                    ufbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((smb) obj3).Z((ArrayList) obj, (hhc) obj2);
                break;
            case 5:
                ((kpb) obj3).D0((ArrayList) obj, (hhc) obj2);
                break;
            case 6:
                jpb jpbVar = (jpb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(yfc.k(jpbVar.P1));
                arrayList7.add(yfc.k(jpbVar.Q1));
                break;
            case 7:
                ((xzb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((p0c) obj3).Z((ArrayList) obj, (hhc) obj2);
                break;
            case 9:
                f1c f1cVar = (f1c) obj3;
                m35 m35Var = f1cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                f1cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                f1cVar.w = paint;
                Bitmap bitmap2 = f1cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                f1cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                ul.i(colorMatrix, svb.I.o() ? 0.05f : 0.25f);
                ul.h(colorMatrix, svb.I.o() ? -0.02f : -0.04f);
                f1cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                f1cVar.x = new Matrix();
                m35Var.b(bitmap);
                yl0.d(m35Var, f1cVar.b);
                f1cVar.G.d();
                break;
            case 10:
                jbc jbcVar = (jbc) obj3;
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                tac tacVar = jbcVar.u1;
                ibc ibcVar = jbcVar.D1;
                if (str5 == null) {
                    if (!jbcVar.I) {
                        if (!jbcVar.K1) {
                            pvb.x(null, bool.booleanValue() ? 2131743544 : 2131743543, new h41((FrameLayout) jbcVar.b, jbcVar.H0), null);
                            ebc ebcVar = jbcVar.s1.e;
                            String str6 = jbcVar.r1;
                            jbcVar.q1 = str6;
                            ebcVar.setText(jbc.F0(str6, null, null, false));
                            ibcVar.D(tacVar);
                            break;
                        } else {
                            jbcVar.dismiss();
                            yt7.e().k(yt7.U4, 1, fg6.M0(bool.booleanValue() ? 2131743544 : 2131743543, null));
                            break;
                        }
                    }
                } else {
                    jbcVar.K1 = false;
                    jbcVar.v1.setText(jbcVar.I0(str5));
                    ibcVar.D(tacVar);
                    break;
                }
                break;
            case 11:
                ((jhc) obj3).Z((ArrayList) obj, (hhc) obj2);
                break;
            case 12:
                wyc wycVar = (wyc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    wycVar.a1 = true;
                    wycVar.b1 = password.has_password;
                    ya yaVar = wycVar.a;
                    if (yaVar != null && (hhcVar = yaVar.h3) != null) {
                        hhcVar.O(true);
                        break;
                    }
                }
                break;
            case 13:
                lxc lxcVar = (lxc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    lxcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        q11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str3 = tL_error.text) == null) {
                        str3 = "NO_SESSION";
                    }
                    lxcVar.a(str3);
                    break;
                }
                break;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 15:
                ((m2d) obj3).h = false;
                break;
            default:
                ((do3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
