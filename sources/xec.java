// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xec implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xec(PhotoViewer photoViewer, String str, tu6 tu6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = tu6Var;
        this.b = j;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                hfc hfcVar = (hfc) obj4;
                ab7 ab7Var = (ab7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = ab7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                hfcVar.getMessagesStorage().c2(j, ab7Var.k);
                rv7.f(hfcVar.currentAccount).k(rv7.O1, ab7Var, Boolean.TRUE);
                break;
            case 1:
                ((fb2) obj4).h0((de) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (ii1) obj);
                break;
            case 2:
                lj3 lj3Var = (lj3) obj4;
                kj3 kj3Var = (kj3) obj2;
                ((de) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ulb D = ulb.D(lj3Var.f0.getParentActivity(), lj3Var.f);
                    D.O = j;
                    klb klbVar = D.d1;
                    if (klbVar != null) {
                        klbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(plb.c(kj3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((de) obj3).dismiss();
                om3 om3Var = ((ll3) obj4).b;
                om3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                im3 im3Var = om3Var.E2;
                om3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (im3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(yl7.a(-j, 0L));
                    im3Var.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                    break;
                }
                break;
            case 4:
                nb4 nb4Var = (nb4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = nb4Var.a;
                tL_getFactCheck.peer = lj7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    mb4 mb4Var = (mb4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(mb4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(mb4Var.a));
                    } else {
                        nb4Var.d.remove(mb4Var);
                        xmc xmcVar = (xmc) hashMap.get(mb4Var);
                        if (xmcVar != null) {
                            xmcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    rv7.f(i).k(rv7.E3, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new jv0((Object) nb4Var, (Object) tL_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                d35 d35Var = (d35) obj3;
                u11 u11Var = (u11) obj;
                u11Var.d();
                d35Var.g1(j, new tv0(obj4, (Object) u11Var, obj2, (Object) d35Var, (byte) 11));
                break;
            case 6:
                lj7 lj7Var = (lj7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                xz xzVar = (xz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    lj7Var.P4.add(Long.valueOf(j));
                    lj7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, bm.G2(bm.Q2(hi6.M0(2131745208, null), -1, 2, new hh0(S, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    xzVar.run();
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, hi6.M0(2131754296, null), hi6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                tu6 tu6Var = (tu6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (bitmap == null) {
                    bm.f3(new oi8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        bm.f3(new tg7((Object) photoViewer, (Object) tu6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        bm.f3(new oi8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                s4b s4bVar = (s4b) obj4;
                s4bVar.b2.setLoading(false);
                bb6 bb6Var = new bb6(26, s4bVar.a, s4bVar.H0, s4bVar.getContext(), new zv0(s4bVar, (byte) 14));
                bb6Var.m1((ii1) obj);
                bb6Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                bb6Var.n1(j);
                TLRPC.Chat M0 = ((lj7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    bb6Var.H2 = new bo0(s4bVar, M0);
                }
                bb6Var.show();
                break;
            case 9:
                bgb bgbVar = (bgb) obj4;
                xmc xmcVar2 = (xmc) obj3;
                lj7 lj7Var2 = (lj7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    xmcVar2.a(Boolean.FALSE);
                    break;
                } else {
                    ji1 G0 = lj7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new xec((Object) bgbVar, (Object) xmcVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    xmcVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                bgb bgbVar2 = (bgb) obj4;
                xmc xmcVar3 = (xmc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                ii1 ii1Var = (ii1) obj;
                if (ii1Var == null) {
                    xmcVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    g0b g0bVar = bgbVar2.i(j) ? new g0b(bgbVar2, j, (byte) 3) : null;
                    int i4 = bb6.N2;
                    if (Q != null && Q.getContext() != null) {
                        bb6 bb6Var2 = new bb6(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                        bb6Var2.m1(ii1Var);
                        bb6Var2.l1(tL_premium_boostsStatus2, true);
                        bb6Var2.n1(j);
                        bb6Var2.H2 = g0bVar;
                        bb6Var2.show();
                    }
                    xmcVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ xec(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ xec(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ xec(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
