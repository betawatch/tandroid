// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.hardware.common.CarResultStub;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0384 A[ADDED_TO_REGION, LOOP:6: B:169:0x0384->B:170:0x0386, LOOP_START, PHI: r10
      0x0384: PHI (r10v1 byte) = (r10v0 byte), (r10v9 byte) binds: [B:166:0x037e, B:170:0x0386] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ncc nccVar;
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                v31 v31Var = (v31) obj2;
                CharSequence charSequence = (CharSequence) obj;
                v31Var.o = true;
                z21 z21Var = v31Var.e;
                if (z21Var instanceof a31) {
                    a31 a31Var = (a31) z21Var;
                    a31Var.b.setText(charSequence);
                    hm.P3(a31Var.d, false, false);
                    hm.P3(a31Var.b, true, false);
                }
                v31Var.i(true);
                break;
            case 1:
                boolean[] zArr = (boolean[]) obj2;
                ag2 ag2Var = (ag2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ag2Var.run();
                    break;
                }
                break;
            case 2:
                y41 y41Var = (y41) obj2;
                TLObject tLObject = (TLObject) obj;
                y41Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                y41Var.c = connectedbots;
                if (connectedbots != null) {
                    ye7.t1(y41Var.a).k4(y41Var.c.users, false);
                }
                y41Var.b = System.currentTimeMillis();
                y41Var.f = true;
                y41Var.d();
                break;
            case 3:
                c61 c61Var = (c61) obj2;
                zx0 zx0Var = (zx0) obj;
                int i2 = c61Var.J - 1;
                c61Var.J = i2;
                c61Var.c(i2, true);
                if (c61Var.J > 0) {
                    hm.d3(c61Var.K, 1000L);
                    break;
                } else {
                    c61Var.setClickable(true);
                    zx0Var.run();
                    break;
                }
            case 4:
                d71 d71Var = (d71) obj2;
                u61 u61Var = (u61) obj;
                ArrayList arrayList = d71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((c71) arrayList.get(i3)).c == null || ((c71) arrayList.get(i3)).c.a != u61Var.a) {
                        i3++;
                    }
                }
                xa9 L = d71Var.b.L(i3);
                if (L != null) {
                    View view = L.a;
                    kz5 kz5Var = new kz5(d71Var, d71Var.getParentActivity());
                    kz5Var.h(true);
                    kz5Var.setParentWindow(jk.N(d71Var, kz5Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    kz5Var.setCallback(new a71(d71Var, u61Var, b2));
                    break;
                }
                break;
            case 5:
                ((z71) obj2).p0((ie) obj);
                break;
            case 6:
                z09 z09Var = new z09((Context) obj2, nd6.M0(2131748892, null), ((String[]) obj)[0], nd6.M0(2131746204, null), false);
                z09Var.E0();
                z09Var.show();
                break;
            case 7:
                ((z91) obj2).b.d0(((TLRPC.Message) b10.g(1, ((ha1) obj).c)).id, 100);
                break;
            case 8:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 9:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 10:
                nb1 nb1Var = (nb1) obj2;
                oz6 oz6Var = (oz6) obj;
                RectF rectF = (RectF) oz6Var.c;
                PointF[] pointFArr = (PointF[]) oz6Var.d;
                RectF rectF2 = nb1Var.L;
                PointF[] pointFArr2 = nb1Var.H;
                RectF rectF3 = nb1Var.M;
                PointF[] pointFArr3 = nb1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = nb1Var.N;
                if (j == 0) {
                    nb1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        nb1.i0(rectF, pointFArr2);
                        nb1.i0(rectF, pointFArr3);
                    } else {
                        for (int i4 = 0; i4 < 4; i4++) {
                            PointF pointF = pointFArr2[i4];
                            PointF pointF2 = pointFArr[i4];
                            pointF.set(pointF2.x, pointF2.y);
                            PointF pointF3 = pointFArr3[i4];
                            PointF pointF4 = pointFArr[i4];
                            pointF3.set(pointF4.x, pointF4.y);
                        }
                    }
                } else {
                    if (rectF2 != null) {
                        long j2 = elapsedRealtime - j;
                        if (j2 < 75) {
                            float min = Math.min(1.0f, Math.max(0.0f, j2 / 75.0f));
                            hm.X1(rectF2, rectF3, min, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(hm.R1(pointF5.x, pointFArr3[i5].x, min), hm.R1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                nb1.i0(rectF3, pointFArr3);
                            } else {
                                while (b2 < 4) {
                                    PointF pointF6 = pointFArr3[b2];
                                    PointF pointF7 = pointFArr[b2];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b2++;
                                }
                            }
                            nb1Var.N = elapsedRealtime;
                        }
                    }
                    rectF2.set(rectF3);
                    for (int i6 = 0; i6 < 4; i6++) {
                        PointF pointF8 = pointFArr2[i6];
                        PointF pointF9 = pointFArr3[i6];
                        pointF8.set(pointF9.x, pointF9.y);
                    }
                    rectF3.set(rectF);
                    if (pointFArr != null) {
                    }
                    nb1Var.N = elapsedRealtime;
                }
                nb1Var.fragmentView.invalidate();
                break;
            case 11:
                nb1 nb1Var2 = (nb1) obj2;
                String str = (String) obj;
                mb1 mb1Var = nb1Var2.O;
                if (mb1Var != null) {
                    mb1Var.s(str);
                }
                if (nb1Var2.Y != 3) {
                    nb1Var2.finishFragment();
                    break;
                }
                break;
            case 12:
                nb1 nb1Var3 = (nb1) obj2;
                jk7 jk7Var = (jk7) obj;
                nb1Var3.h.setText(jk7Var.p);
                nb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(r53.f).start();
                mb1 mb1Var2 = nb1Var3.O;
                if (mb1Var2 != null) {
                    mb1Var2.L0(jk7Var);
                }
                hm.d3(new fb1(nb1Var3, (byte) 4), 1200L);
                break;
            case 13:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 14:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 15:
                ((vc1) obj2).removeView((ei5) obj);
                break;
            case 16:
                id1 id1Var = (id1) obj2;
                md1 md1Var = (md1) obj;
                id1Var.b.i();
                if (md1Var.getParent() != null) {
                    id1Var.a.M(md1Var);
                    break;
                }
                break;
            case 17:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 18:
                ((vf1) obj2).g0((String) obj);
                break;
            case 19:
                wg1 wg1Var = (wg1) obj2;
                wg1Var.getClass();
                d41.b0(wg1Var).Q(R.raw.ic_ban, 36, hm.S2(nd6.a0(null, null, 2131745752, nec.k((TLRPC.User) obj, true)))).k(false);
                wg1Var.Z0();
                break;
            case 20:
                wg1 wg1Var2 = (wg1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                wg1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    ht2.v(null, 2131752409, d41.b0(wg1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    ht2.v(null, 2131743502, tLObject2 instanceof TLRPC.TL_boolFalse ? d41.b0(wg1Var2) : d41.b0(wg1Var2), R.raw.error, 36);
                    break;
                }
            case 21:
                nh1 nh1Var = (nh1) obj2;
                nh1Var.getMessagesController().H3(null, (TLRPC.User) obj, null, nh1Var.getClassGuid(), null, false, false);
                break;
            case 22:
                ((nh1) obj2).presentFragment(zv1.ha(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 23:
                th1 th1Var = (th1) obj2;
                th1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                th1Var.I.animate().cancel();
                th1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new c91((Object) th1Var, (byte) 5));
                th1Var.d(true);
                th1Var.c(null);
                break;
            case 24:
                wi1 wi1Var = (wi1) obj2;
                wi1Var.getClass();
                wi1Var.presentFragment(q4b.e0((TLRPC.Chat) obj, true));
                break;
            case 25:
                List list = (List) obj;
                ui1 ui1Var = ((ti1) obj2).b;
                int i7 = ui1Var.a;
                srb srbVar = ui1Var.d;
                ArrayList arrayList2 = ui1Var.c;
                if (list != null && !list.isEmpty()) {
                    ui1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new tf2((j04) list.get(0)));
                    if (ui1Var.w != null && ui1Var.f) {
                        arrayList2.add(0, new tf2(j04.a(i7)));
                    }
                    wqb wqbVar = ui1Var.b;
                    int a = wqbVar != null ? wqbVar.a() : brb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        j04 j04Var = (j04) list.get(i8);
                        tf2 tf2Var = new tf2(j04Var);
                        j04Var.m(i7);
                        tf2Var.c = a;
                        arrayList2.add(tf2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        tf2 tf2Var2 = (tf2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(ui1Var.s, tf2Var2.a()) || (TextUtils.isEmpty(ui1Var.s) && tf2Var2.a.a);
                        tf2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    si1 si1Var = ui1Var.h;
                    if (si1Var != null) {
                        si1Var.f();
                    }
                    srbVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = ui1Var.n;
                    xl4 xl4Var = ui1Var.e;
                    if (z2) {
                        hm.T3(xl4Var, false, 1.0f, true, true);
                    } else {
                        hm.T3(xl4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (srbVar.getLayoutManager() instanceof v66)) {
                        ((v66) srbVar.getLayoutManager()).g1(i, (hm.q.x - hm.L(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 26:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((gj1) obj2).l0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 27:
                gj1 gj1Var = (gj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = gj1Var.h0;
                gj1Var.f0 = false;
                if (tLObject3 != null && gj1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        gj1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        kb kbVar = new kb(gj1Var.getParentActivity(), new aj1(gj1Var, b2), false, 0);
                        kbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(kbVar);
                        gj1Var.N.addView(kbVar, dve.o(-1, 72));
                        i11++;
                    }
                    gj1Var.n0();
                    break;
                }
                break;
            case 28:
                ((gj1) obj2).f0((String) obj);
                break;
            default:
                jk1 jk1Var = (jk1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                jk1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    jk1Var.r0 = tL_premium_boostsStatus.level;
                }
                scc sccVar = jk1Var.X0;
                if (sccVar != null && (nccVar = sccVar.g3) != null) {
                    nccVar.O(true);
                    break;
                }
                break;
        }
    }
}
