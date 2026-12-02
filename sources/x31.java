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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x038c A[ADDED_TO_REGION, LOOP:6: B:171:0x038c->B:172:0x038e, LOOP_START, PHI: r10
      0x038c: PHI (r10v1 byte) = (r10v0 byte), (r10v9 byte) binds: [B:168:0x0386, B:172:0x038e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lfc lfcVar;
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                kg2 kg2Var = (kg2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    kg2Var.run();
                    break;
                }
                break;
            case 1:
                w41 w41Var = (w41) obj2;
                TLObject tLObject = (TLObject) obj;
                w41Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                w41Var.c = connectedbots;
                if (connectedbots != null) {
                    zg7.s1(w41Var.a).i4(w41Var.c.users, false);
                }
                w41Var.b = System.currentTimeMillis();
                w41Var.f = true;
                w41Var.d();
                break;
            case 2:
                a61 a61Var = (a61) obj2;
                xx0 xx0Var = (xx0) obj;
                int i2 = a61Var.J - 1;
                a61Var.J = i2;
                a61Var.c(i2, true);
                if (a61Var.J > 0) {
                    ol.e3(a61Var.K, 1000L);
                    break;
                } else {
                    a61Var.setClickable(true);
                    xx0Var.run();
                    break;
                }
            case 3:
                b71 b71Var = (b71) obj2;
                s61 s61Var = (s61) obj;
                ArrayList arrayList = b71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((a71) arrayList.get(i3)).c == null || ((a71) arrayList.get(i3)).c.a != s61Var.a) {
                        i3++;
                    }
                }
                pd9 L = b71Var.b.L(i3);
                if (L != null) {
                    View view = L.a;
                    k16 k16Var = new k16(b71Var, b71Var.getParentActivity());
                    k16Var.h(true);
                    k16Var.setParentWindow(qj.N(b71Var, k16Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    k16Var.setCallback(new y61(b71Var, s61Var, b2));
                    break;
                }
                break;
            case 4:
                ((x71) obj2).p0((pd) obj);
                break;
            case 5:
                u39 u39Var = new u39((Context) obj2, pf6.M0(2131748916, null), ((String[]) obj)[0], pf6.M0(2131746223, null), false);
                u39Var.y0();
                u39Var.show();
                break;
            case 6:
                ((x91) obj2).b.d0(((TLRPC.Message) z00.g(1, ((fa1) obj).c)).id, 100);
                break;
            case 7:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 8:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 9:
                lb1 lb1Var = (lb1) obj2;
                o17 o17Var = (o17) obj;
                RectF rectF = (RectF) o17Var.c;
                PointF[] pointFArr = (PointF[]) o17Var.d;
                RectF rectF2 = lb1Var.L;
                PointF[] pointFArr2 = lb1Var.H;
                RectF rectF3 = lb1Var.M;
                PointF[] pointFArr3 = lb1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = lb1Var.N;
                if (j == 0) {
                    lb1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        lb1.i0(rectF, pointFArr2);
                        lb1.i0(rectF, pointFArr3);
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
                            ol.W1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(ol.S1(pointF5.x, pointFArr3[i5].x, min), ol.S1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                lb1.i0(rectF3, pointFArr3);
                            } else {
                                while (b2 < 4) {
                                    PointF pointF6 = pointFArr3[b2];
                                    PointF pointF7 = pointFArr[b2];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b2++;
                                }
                            }
                            lb1Var.N = elapsedRealtime;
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
                    lb1Var.N = elapsedRealtime;
                }
                lb1Var.fragmentView.invalidate();
                break;
            case 10:
                lb1 lb1Var2 = (lb1) obj2;
                String str = (String) obj;
                kb1 kb1Var = lb1Var2.O;
                if (kb1Var != null) {
                    kb1Var.w(str);
                }
                if (lb1Var2.Y != 3) {
                    lb1Var2.finishFragment();
                    break;
                }
                break;
            case 11:
                lb1 lb1Var3 = (lb1) obj2;
                hm7 hm7Var = (hm7) obj;
                lb1Var3.h.setText(hm7Var.p);
                lb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(j63.f).start();
                kb1 kb1Var2 = lb1Var3.O;
                if (kb1Var2 != null) {
                    kb1Var2.v0(hm7Var);
                }
                ol.e3(new db1(lb1Var3, (byte) 4), 1200L);
                break;
            case 12:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 13:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 14:
                ((tc1) obj2).removeView((fk5) obj);
                break;
            case 15:
                fd1 fd1Var = (fd1) obj2;
                kd1 kd1Var = (kd1) obj;
                fd1Var.b.i();
                if (kd1Var.getParent() != null) {
                    fd1Var.a.N(kd1Var);
                    break;
                }
                break;
            case 16:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 17:
                ((wf1) obj2).g0((String) obj);
                break;
            case 18:
                xg1 xg1Var = (xg1) obj2;
                xg1Var.getClass();
                b41.b0(xg1Var).Q(R.raw.ic_ban, 36, ol.T2(pf6.a0(null, null, 2131745771, mhc.k((TLRPC.User) obj, true)))).k(false);
                xg1Var.Z0();
                break;
            case 19:
                xg1 xg1Var2 = (xg1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                xg1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    wt2.v(null, 2131752433, b41.b0(xg1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    wt2.v(null, 2131743520, tLObject2 instanceof TLRPC.TL_boolFalse ? b41.b0(xg1Var2) : b41.b0(xg1Var2), R.raw.error, 36);
                    break;
                }
            case 20:
                oh1 oh1Var = (oh1) obj2;
                oh1Var.getMessagesController().F3(null, (TLRPC.User) obj, null, oh1Var.getClassGuid(), null, false, false);
                break;
            case 21:
                ((oh1) obj2).presentFragment(bw1.ga(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 22:
                uh1 uh1Var = (uh1) obj2;
                uh1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                uh1Var.I.animate().cancel();
                uh1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new z81((Object) uh1Var, (byte) 5));
                uh1Var.d(true);
                uh1Var.c(null);
                break;
            case 23:
                xi1 xi1Var = (xi1) obj2;
                xi1Var.getClass();
                xi1Var.presentFragment(p7b.e0((TLRPC.Chat) obj, true));
                break;
            case 24:
                List list = (List) obj;
                vi1 vi1Var = ((ui1) obj2).b;
                int i7 = vi1Var.a;
                nub nubVar = vi1Var.d;
                ArrayList arrayList2 = vi1Var.c;
                if (list != null && !list.isEmpty()) {
                    vi1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new dg2((h14) list.get(0)));
                    if (vi1Var.w != null && vi1Var.f) {
                        arrayList2.add(0, new dg2(h14.a(i7)));
                    }
                    stb stbVar = vi1Var.b;
                    int b3 = stbVar != null ? stbVar.b() : xtb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        h14 h14Var = (h14) list.get(i8);
                        dg2 dg2Var = new dg2(h14Var);
                        h14Var.m(i7);
                        dg2Var.c = b3;
                        arrayList2.add(dg2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        dg2 dg2Var2 = (dg2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(vi1Var.s, dg2Var2.a()) || (TextUtils.isEmpty(vi1Var.s) && dg2Var2.a.a);
                        dg2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    ti1 ti1Var = vi1Var.h;
                    if (ti1Var != null) {
                        ti1Var.f();
                    }
                    nubVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = vi1Var.n;
                    ln4 ln4Var = vi1Var.e;
                    if (z2) {
                        ol.U3(ln4Var, false, 1.0f, true, true);
                    } else {
                        ol.U3(ln4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (nubVar.getLayoutManager() instanceof v86)) {
                        ((v86) nubVar.getLayoutManager()).g1(i, (ol.q.x - ol.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 25:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((hj1) obj2).l0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 26:
                hj1 hj1Var = (hj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = hj1Var.h0;
                hj1Var.f0 = false;
                if (tLObject3 != null && hj1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        hj1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        kb kbVar = new kb(hj1Var.getParentActivity(), new bj1(hj1Var, b2), false, 0);
                        kbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(kbVar);
                        hj1Var.N.addView(kbVar, tye.o(-1, 72));
                        i11++;
                    }
                    hj1Var.n0();
                    break;
                }
                break;
            case 27:
                ((hj1) obj2).f0((String) obj);
                break;
            case 28:
                jk1 jk1Var = (jk1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                jk1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    jk1Var.r0 = tL_premium_boostsStatus.level;
                }
                qfc qfcVar = jk1Var.X0;
                if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
                    lfcVar.O(true);
                    break;
                }
                break;
            default:
                ((jk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
        }
    }
}
