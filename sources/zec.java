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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zec implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zec(PhotoViewer photoViewer, String str, uu6 uu6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = uu6Var;
        this.b = j;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                jfc jfcVar = (jfc) obj4;
                bb7 bb7Var = (bb7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = bb7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                jfcVar.getMessagesStorage().c2(j, bb7Var.k);
                sv7.f(jfcVar.currentAccount).k(sv7.O1, bb7Var, Boolean.TRUE);
                break;
            case 1:
                ((fb2) obj4).h0((de) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (ii1) obj);
                break;
            case 2:
                lj3 lj3Var = (lj3) obj4;
                kj3 kj3Var = (kj3) obj2;
                ((de) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xlb D = xlb.D(lj3Var.f0.getParentActivity(), lj3Var.f);
                    D.O = j;
                    nlb nlbVar = D.d1;
                    if (nlbVar != null) {
                        nlbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(slb.c(kj3Var));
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
                    arrayList.add(zl7.a(-j, 0L));
                    im3Var.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                    break;
                }
                break;
            case 4:
                ob4 ob4Var = (ob4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = ob4Var.a;
                tL_getFactCheck.peer = mj7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    nb4 nb4Var = (nb4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(nb4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(nb4Var.a));
                    } else {
                        ob4Var.d.remove(nb4Var);
                        zmc zmcVar = (zmc) hashMap.get(nb4Var);
                        if (zmcVar != null) {
                            zmcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    sv7.f(i).k(sv7.E3, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new jv0((Object) ob4Var, (Object) tL_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                e35 e35Var = (e35) obj3;
                u11 u11Var = (u11) obj;
                u11Var.d();
                e35Var.g1(j, new tv0(obj4, (Object) u11Var, obj2, (Object) e35Var, (byte) 11));
                break;
            case 6:
                mj7 mj7Var = (mj7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                xz xzVar = (xz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    mj7Var.P4.add(Long.valueOf(j));
                    mj7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, bm.G2(bm.Q2(ii6.M0(2131745208, null), -1, 2, new hh0(S, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    xzVar.run();
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, ii6.M0(2131754296, null), ii6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                uu6 uu6Var = (uu6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (bitmap == null) {
                    bm.f3(new pi8(photoViewer, (byte) 15));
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
                        bm.f3(new ug7((Object) photoViewer, (Object) uu6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        bm.f3(new pi8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                t4b t4bVar = (t4b) obj4;
                t4bVar.b2.setLoading(false);
                cb6 cb6Var = new cb6(26, t4bVar.a, t4bVar.H0, t4bVar.getContext(), new zv0(t4bVar, (byte) 14));
                cb6Var.m1((ii1) obj);
                cb6Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                cb6Var.n1(j);
                TLRPC.Chat M0 = ((mj7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    cb6Var.H2 = new bo0(t4bVar, M0);
                }
                cb6Var.show();
                break;
            case 9:
                cgb cgbVar = (cgb) obj4;
                zmc zmcVar2 = (zmc) obj3;
                mj7 mj7Var2 = (mj7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    zmcVar2.a(Boolean.FALSE);
                    break;
                } else {
                    ji1 G0 = mj7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new zec((Object) cgbVar, (Object) zmcVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    zmcVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                cgb cgbVar2 = (cgb) obj4;
                zmc zmcVar3 = (zmc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                ii1 ii1Var = (ii1) obj;
                if (ii1Var == null) {
                    zmcVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    h0b h0bVar = cgbVar2.i(j) ? new h0b(cgbVar2, j, (byte) 3) : null;
                    int i4 = cb6.N2;
                    if (Q != null && Q.getContext() != null) {
                        cb6 cb6Var2 = new cb6(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                        cb6Var2.m1(ii1Var);
                        cb6Var2.l1(tL_premium_boostsStatus2, true);
                        cb6Var2.n1(j);
                        cb6Var2.H2 = h0bVar;
                        cb6Var2.show();
                    }
                    zmcVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ zec(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ zec(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ zec(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
