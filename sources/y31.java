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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y31(Object obj, Object obj2, byte b) {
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
                lg2 lg2Var = (lg2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    lg2Var.run();
                    break;
                }
                break;
            case 1:
                x41 x41Var = (x41) obj2;
                TLObject tLObject = (TLObject) obj;
                x41Var.e = false;
                TL_account.connectedBots connectedbots = tLObject instanceof TL_account.connectedBots ? (TL_account.connectedBots) tLObject : null;
                x41Var.c = connectedbots;
                if (connectedbots != null) {
                    ah7.s1(x41Var.a).k4(x41Var.c.users, false);
                }
                x41Var.b = System.currentTimeMillis();
                x41Var.f = true;
                x41Var.d();
                break;
            case 2:
                b61 b61Var = (b61) obj2;
                yx0 yx0Var = (yx0) obj;
                int i2 = b61Var.J - 1;
                b61Var.J = i2;
                b61Var.c(i2, true);
                if (b61Var.J > 0) {
                    pl.f3(b61Var.K, 1000L);
                    break;
                } else {
                    b61Var.setClickable(true);
                    yx0Var.run();
                    break;
                }
            case 3:
                c71 c71Var = (c71) obj2;
                t61 t61Var = (t61) obj;
                ArrayList arrayList = c71Var.c;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = 0;
                    } else if (((b71) arrayList.get(i3)).c == null || ((b71) arrayList.get(i3)).c.a != t61Var.a) {
                        i3++;
                    }
                }
                pd9 L = c71Var.b.L(i3);
                if (L != null) {
                    View view = L.a;
                    l16 l16Var = new l16(c71Var, c71Var.getParentActivity());
                    l16Var.h(true);
                    l16Var.setParentWindow(rj.N(c71Var, l16Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    l16Var.setCallback(new z61(c71Var, t61Var, b2));
                    break;
                }
                break;
            case 4:
                ((y71) obj2).p0((qd) obj);
                break;
            case 5:
                u39 u39Var = new u39((Context) obj2, qf6.M0(2131748916, null), ((String[]) obj)[0], qf6.M0(2131746223, null), false);
                u39Var.y0();
                u39Var.show();
                break;
            case 6:
                ((y91) obj2).b.d0(((TLRPC.Message) a10.g(1, ((ga1) obj).c)).id, 100);
                break;
            case 7:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 8:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 9:
                mb1 mb1Var = (mb1) obj2;
                p17 p17Var = (p17) obj;
                RectF rectF = (RectF) p17Var.c;
                PointF[] pointFArr = (PointF[]) p17Var.d;
                RectF rectF2 = mb1Var.L;
                PointF[] pointFArr2 = mb1Var.H;
                RectF rectF3 = mb1Var.M;
                PointF[] pointFArr3 = mb1Var.I;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = mb1Var.N;
                if (j == 0) {
                    mb1Var.N = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        mb1.i0(rectF, pointFArr2);
                        mb1.i0(rectF, pointFArr3);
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
                            pl.X1(min, rectF2, rectF3, rectF2);
                            for (int i5 = 0; i5 < 4; i5++) {
                                PointF pointF5 = pointFArr2[i5];
                                pointF5.set(pl.T1(pointF5.x, pointFArr3[i5].x, min), pl.T1(pointFArr2[i5].y, pointFArr3[i5].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                mb1.i0(rectF3, pointFArr3);
                            } else {
                                while (b2 < 4) {
                                    PointF pointF6 = pointFArr3[b2];
                                    PointF pointF7 = pointFArr[b2];
                                    pointF6.set(pointF7.x, pointF7.y);
                                    b2++;
                                }
                            }
                            mb1Var.N = elapsedRealtime;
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
                    mb1Var.N = elapsedRealtime;
                }
                mb1Var.fragmentView.invalidate();
                break;
            case 10:
                mb1 mb1Var2 = (mb1) obj2;
                String str = (String) obj;
                lb1 lb1Var = mb1Var2.O;
                if (lb1Var != null) {
                    lb1Var.w(str);
                }
                if (mb1Var2.Y != 3) {
                    mb1Var2.finishFragment();
                    break;
                }
                break;
            case 11:
                mb1 mb1Var3 = (mb1) obj2;
                hm7 hm7Var = (hm7) obj;
                mb1Var3.h.setText(hm7Var.p);
                mb1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(k63.f).start();
                lb1 lb1Var2 = mb1Var3.O;
                if (lb1Var2 != null) {
                    lb1Var2.v0(hm7Var);
                }
                pl.f3(new eb1(mb1Var3, (byte) 4), 1200L);
                break;
            case 12:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 13:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 14:
                ((uc1) obj2).removeView((gk5) obj);
                break;
            case 15:
                gd1 gd1Var = (gd1) obj2;
                ld1 ld1Var = (ld1) obj;
                gd1Var.b.i();
                if (ld1Var.getParent() != null) {
                    gd1Var.a.N(ld1Var);
                    break;
                }
                break;
            case 16:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 17:
                ((xf1) obj2).g0((String) obj);
                break;
            case 18:
                yg1 yg1Var = (yg1) obj2;
                yg1Var.getClass();
                c41.b0(yg1Var).Q(R.raw.ic_ban, 36, pl.U2(qf6.a0(null, null, 2131745768, mhc.k((TLRPC.User) obj, true)))).k(false);
                yg1Var.Z0();
                break;
            case 19:
                yg1 yg1Var2 = (yg1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                yg1Var2.getClass();
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    zt2.v(null, 2131752433, c41.b0(yg1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    zt2.v(null, 2131743517, tLObject2 instanceof TLRPC.TL_boolFalse ? c41.b0(yg1Var2) : c41.b0(yg1Var2), R.raw.error, 36);
                    break;
                }
            case 20:
                ph1 ph1Var = (ph1) obj2;
                ph1Var.getMessagesController().H3(null, (TLRPC.User) obj, null, ph1Var.getClassGuid(), null, false, false);
                break;
            case 21:
                ((ph1) obj2).presentFragment(cw1.ga(((TL_payments.connectedBotStarRef) obj).bot_id));
                break;
            case 22:
                vh1 vh1Var = (vh1) obj2;
                vh1Var.d = (TL_stories.TL_premium_boostsStatus) obj;
                vh1Var.I.animate().cancel();
                vh1Var.I.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new a91((Object) vh1Var, (byte) 5));
                vh1Var.d(true);
                vh1Var.c(null);
                break;
            case 23:
                yi1 yi1Var = (yi1) obj2;
                yi1Var.getClass();
                yi1Var.presentFragment(p7b.e0((TLRPC.Chat) obj, true));
                break;
            case 24:
                List list = (List) obj;
                wi1 wi1Var = ((vi1) obj2).b;
                int i7 = wi1Var.a;
                mub mubVar = wi1Var.d;
                ArrayList arrayList2 = wi1Var.c;
                if (list != null && !list.isEmpty()) {
                    wi1Var.n = true;
                    arrayList2.clear();
                    arrayList2.add(0, new eg2((i14) list.get(0)));
                    if (wi1Var.w != null && wi1Var.f) {
                        arrayList2.add(0, new eg2(i14.a(i7)));
                    }
                    stb stbVar = wi1Var.b;
                    int b3 = stbVar != null ? stbVar.b() : wtb.I.o();
                    for (int i8 = 1; i8 < list.size(); i8++) {
                        i14 i14Var = (i14) list.get(i8);
                        eg2 eg2Var = new eg2(i14Var);
                        i14Var.m(i7);
                        eg2Var.c = b3;
                        arrayList2.add(eg2Var);
                    }
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        eg2 eg2Var2 = (eg2) arrayList2.get(i9);
                        boolean z = TextUtils.equals(wi1Var.s, eg2Var2.a()) || (TextUtils.isEmpty(wi1Var.s) && eg2Var2.a.a);
                        eg2Var2.d = z;
                        if (z) {
                            i = i9;
                        }
                    }
                    ui1 ui1Var = wi1Var.h;
                    if (ui1Var != null) {
                        ui1Var.f();
                    }
                    mubVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = wi1Var.n;
                    mn4 mn4Var = wi1Var.e;
                    if (z2) {
                        pl.V3(mn4Var, false, 1.0f, true, true);
                    } else {
                        pl.V3(mn4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (mubVar.getLayoutManager() instanceof w86)) {
                        ((w86) mubVar.getLayoutManager()).g1(i, (pl.q.x - pl.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 25:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ij1) obj2).l0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            case 26:
                ij1 ij1Var = (ij1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList3 = ij1Var.h0;
                ij1Var.f0 = false;
                if (tLObject3 != null && ij1Var.getParentActivity() != null) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        ij1Var.M.removeView((View) arrayList3.get(i10));
                    }
                    arrayList3.clear();
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject3;
                    int i11 = 0;
                    while (i11 < tL_messages_chats.chats.size()) {
                        kb kbVar = new kb(ij1Var.getParentActivity(), new cj1(ij1Var, b2), false, 0);
                        kbVar.a(tL_messages_chats.chats.get(i11), i11 == tL_messages_chats.chats.size() - 1);
                        arrayList3.add(kbVar);
                        ij1Var.N.addView(kbVar, sye.o(-1, 72));
                        i11++;
                    }
                    ij1Var.n0();
                    break;
                }
                break;
            case 27:
                ((ij1) obj2).f0((String) obj);
                break;
            case 28:
                kk1 kk1Var = (kk1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                kk1Var.q0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    kk1Var.r0 = tL_premium_boostsStatus.level;
                }
                qfc qfcVar = kk1Var.X0;
                if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
                    lfcVar.O(true);
                    break;
                }
                break;
            default:
                ((kk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
        }
    }
}
