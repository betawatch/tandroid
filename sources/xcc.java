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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class xcc implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xcc(PhotoViewer photoViewer, String str, vt6 vt6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = vt6Var;
        this.b = j;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                hdc hdcVar = (hdc) obj4;
                ca7 ca7Var = (ca7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = ca7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                hdcVar.getMessagesStorage().a2(j, ca7Var.k);
                ru7.f(hdcVar.currentAccount).k(ru7.O1, ca7Var, Boolean.TRUE);
                break;
            case 1:
                ((cb2) obj4).h0((ce) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (fi1) obj);
                break;
            case 2:
                yi3 yi3Var = (yi3) obj4;
                xi3 xi3Var = (xi3) obj2;
                ((ce) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    bkb D = bkb.D(yi3Var.f0.getParentActivity(), yi3Var.f);
                    D.O = j;
                    rjb rjbVar = D.d1;
                    if (rjbVar != null) {
                        rjbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(wjb.c(xi3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((ce) obj3).dismiss();
                am3 am3Var = ((xk3) obj4).b;
                am3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                ul3 ul3Var = am3Var.E2;
                am3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (ul3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(yk7.a(-j, 0L));
                    ul3Var.t(am3Var, arrayList, null, false, am3Var.L2, am3Var.M2, am3Var.N2, null);
                    break;
                }
                break;
            case 4:
                xa4 xa4Var = (xa4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = xa4Var.a;
                tL_getFactCheck.peer = li7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    wa4 wa4Var = (wa4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(wa4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(wa4Var.a));
                    } else {
                        xa4Var.d.remove(wa4Var);
                        xkc xkcVar = (xkc) hashMap.get(wa4Var);
                        if (xkcVar != null) {
                            xkcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    ru7.f(i).k(ru7.E3, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new jv0((Object) xa4Var, (Object) tL_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                o25 o25Var = (o25) obj3;
                u11 u11Var = (u11) obj;
                u11Var.d();
                o25Var.g1(j, new tv0(obj4, (Object) u11Var, obj2, (Object) o25Var, (byte) 11));
                break;
            case 6:
                li7 li7Var = (li7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                wz wzVar = (wz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    li7Var.P4.add(Long.valueOf(j));
                    li7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, am.G2(am.Q2(jh6.M0(2131745224, null), -1, 2, new hh0(S, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    wzVar.run();
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, jh6.M0(2131754296, null), jh6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                vt6 vt6Var = (vt6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (bitmap == null) {
                    am.f3(new kh8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(am.M(26.0f), am.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        am.f3(new tf7((Object) photoViewer, (Object) vt6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        am.f3(new kh8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                d3b d3bVar = (d3b) obj4;
                d3bVar.b2.setLoading(false);
                da6 da6Var = new da6(26, d3bVar.a, d3bVar.H0, d3bVar.getContext(), new zv0(d3bVar, (byte) 14));
                da6Var.m1((fi1) obj);
                da6Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                da6Var.n1(j);
                TLRPC.Chat M0 = ((li7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    da6Var.H2 = new bo0(d3bVar, M0);
                }
                da6Var.show();
                break;
            case 9:
                meb mebVar = (meb) obj4;
                xkc xkcVar2 = (xkc) obj3;
                li7 li7Var2 = (li7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    xkcVar2.a(Boolean.FALSE);
                    break;
                } else {
                    gi1 G0 = li7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new xcc((Object) mebVar, (Object) xkcVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    xkcVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                meb mebVar2 = (meb) obj4;
                xkc xkcVar3 = (xkc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                fi1 fi1Var = (fi1) obj;
                if (fi1Var == null) {
                    xkcVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    tya tyaVar = mebVar2.i(j) ? new tya(mebVar2, j, (byte) 3) : null;
                    int i4 = da6.N2;
                    if (Q != null && Q.getContext() != null) {
                        da6 da6Var2 = new da6(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                        da6Var2.m1(fi1Var);
                        da6Var2.l1(tL_premium_boostsStatus2, true);
                        da6Var2.n1(j);
                        da6Var2.H2 = tyaVar;
                        da6Var2.show();
                    }
                    xkcVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ xcc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ xcc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ xcc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
