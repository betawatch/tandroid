// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x036c A[ADDED_TO_REGION, LOOP:6: B:156:0x036c->B:157:0x036e, LOOP_START, PHI: r10
      0x036c: PHI (r10v3 int) = (r10v9 int), (r10v4 int) binds: [B:153:0x0366, B:157:0x036e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        int i = -1;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((g11) obj2).b((f11) obj);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                vsg.c.addAll(0, arrayList);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    vsg.d.put(longSparseArray.keyAt(i2), (f21) longSparseArray.valueAt(i2));
                }
                vsg.b = true;
                vsg.a = false;
                ArrayList arrayList2 = vsg.e;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (b2 < size) {
                        ((d8f) arrayList2.get(b2)).a(arrayList);
                        b2++;
                    }
                    vsg.e = null;
                    break;
                }
                break;
            case 2:
                n41 n41Var = (n41) obj2;
                CharSequence charSequence = (CharSequence) obj;
                n41Var.o = true;
                s31 s31Var = n41Var.e;
                if (s31Var instanceof t31) {
                    t31 t31Var = (t31) s31Var;
                    t31Var.b.setText(charSequence);
                    nm.U3(t31Var.d, false, false);
                    nm.U3(t31Var.b, true, false);
                }
                n41Var.i(true);
                break;
            case 3:
                boolean[] zArr = (boolean[]) obj2;
                ng2 ng2Var = (ng2) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ng2Var.run();
                    break;
                }
                break;
            case 4:
                p51 p51Var = (p51) obj2;
                TLObject tLObject = (TLObject) obj;
                p51Var.e = false;
                e3d e3dVar = tLObject instanceof e3d ? (e3d) tLObject : null;
                p51Var.c = e3dVar;
                if (e3dVar != null) {
                    gj7.w1(p51Var.a).q4(p51Var.c.users, false);
                }
                p51Var.b = System.currentTimeMillis();
                p51Var.f = true;
                p51Var.d();
                break;
            case 5:
                v61 v61Var = (v61) obj2;
                qy0 qy0Var = (qy0) obj;
                int i3 = v61Var.M - 1;
                v61Var.M = i3;
                v61Var.c(i3, true);
                if (v61Var.M > 0) {
                    nm.i3(v61Var.N, 1000L);
                    break;
                } else {
                    v61Var.setClickable(true);
                    qy0Var.run();
                    break;
                }
            case 6:
                v71 v71Var = (v71) obj2;
                n71 n71Var = (n71) obj;
                ArrayList arrayList3 = v71Var.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList3.size()) {
                        i4 = 0;
                    } else if (((u71) arrayList3.get(i4)).c == null || ((u71) arrayList3.get(i4)).c.a != n71Var.a) {
                        i4++;
                    }
                }
                kg9 N = v71Var.b.N(i4);
                if (N != null) {
                    View view = N.a;
                    k46 k46Var = new k46(v71Var, v71Var.getParentActivity());
                    k46Var.h(true);
                    k46Var.setParentWindow(qk.N(v71Var, k46Var, view, view.getMeasuredWidth() / 2.0f, view.getMeasuredHeight() / 2.0f));
                    k46Var.setCallback(new t71(v71Var, n71Var, b2));
                    break;
                }
                break;
            case 7:
                ((s81) obj2).x0((ze) obj);
                break;
            case 8:
                z69 z69Var = new z69((Context) obj2, ki6.M0(2131748812, null), ((String[]) obj)[0], ki6.M0(2131746073, null), false);
                z69Var.z0();
                z69Var.show();
                break;
            case 9:
                ((qa1) obj2).b.l0(((TLRPC.Message) h50.g(1, ((wa1) obj).c)).id, 100);
                break;
            case 10:
                ((CameraController) obj2).lambda$initCamera$2((Runnable) obj);
                break;
            case 11:
                CameraController.lambda$stopVideoRecording$16((Camera) obj2, (CameraSession) obj);
                break;
            case 12:
                bc1 bc1Var = (bc1) obj2;
                w37 w37Var = (w37) obj;
                RectF rectF = (RectF) w37Var.c;
                PointF[] pointFArr = (PointF[]) w37Var.d;
                RectF rectF2 = bc1Var.O;
                PointF[] pointFArr2 = bc1Var.K;
                RectF rectF3 = bc1Var.P;
                PointF[] pointFArr3 = bc1Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = bc1Var.Q;
                if (j == 0) {
                    bc1Var.Q = elapsedRealtime - 75;
                    rectF3.set(rectF);
                    rectF2.set(rectF);
                    if (pointFArr == null) {
                        bc1.q0(rectF, pointFArr2);
                        bc1.q0(rectF, pointFArr3);
                    } else {
                        for (int i5 = 0; i5 < 4; i5++) {
                            PointF pointF = pointFArr2[i5];
                            PointF pointF2 = pointFArr[i5];
                            pointF.set(pointF2.x, pointF2.y);
                            PointF pointF3 = pointFArr3[i5];
                            PointF pointF4 = pointFArr[i5];
                            pointF3.set(pointF4.x, pointF4.y);
                        }
                    }
                } else {
                    if (rectF2 != null) {
                        long j2 = elapsedRealtime - j;
                        if (j2 < 75) {
                            float min = Math.min(1.0f, Math.max(0.0f, j2 / 75.0f));
                            nm.Z1(min, rectF2, rectF3, rectF2);
                            for (int i6 = 0; i6 < 4; i6++) {
                                PointF pointF5 = pointFArr2[i6];
                                pointF5.set(nm.V1(pointF5.x, pointFArr3[i6].x, min), nm.V1(pointFArr2[i6].y, pointFArr3[i6].y, min));
                            }
                            rectF3.set(rectF);
                            if (pointFArr != null) {
                                bc1.q0(rectF3, pointFArr3);
                            } else {
                                for (int i7 = 0; i7 < 4; i7++) {
                                    PointF pointF6 = pointFArr3[i7];
                                    PointF pointF7 = pointFArr[i7];
                                    pointF6.set(pointF7.x, pointF7.y);
                                }
                            }
                            bc1Var.Q = elapsedRealtime;
                        }
                    }
                    rectF2.set(rectF3);
                    for (int i8 = 0; i8 < 4; i8++) {
                        PointF pointF8 = pointFArr2[i8];
                        PointF pointF9 = pointFArr3[i8];
                        pointF8.set(pointF9.x, pointF9.y);
                    }
                    rectF3.set(rectF);
                    if (pointFArr != null) {
                    }
                    bc1Var.Q = elapsedRealtime;
                }
                bc1Var.fragmentView.invalidate();
                break;
            case 13:
                bc1 bc1Var2 = (bc1) obj2;
                String str = (String) obj;
                ac1 ac1Var = bc1Var2.R;
                if (ac1Var != null) {
                    ac1Var.D(str);
                }
                if (bc1Var2.b0 != 3) {
                    bc1Var2.finishFragment();
                    break;
                }
                break;
            case 14:
                bc1 bc1Var3 = (bc1) obj2;
                to7 to7Var = (to7) obj;
                bc1Var3.h.setText(to7Var.p);
                bc1Var3.h.animate().setDuration(200L).alpha(1.0f).setInterpolator(h63.f).start();
                ac1 ac1Var2 = bc1Var3.R;
                if (ac1Var2 != null) {
                    ac1Var2.N0(to7Var);
                }
                nm.i3(new tb1(bc1Var3, (byte) 4), 1200L);
                break;
            case 15:
                ((CameraView) obj2).lambda$createCamera$8((CameraView.CameraGLThread) obj);
                break;
            case 16:
                ((CameraView) obj2).lambda$enableDualInternal$1((Handler) obj);
                break;
            case 17:
                ((id1) obj2).removeView((ym5) obj);
                break;
            case 18:
                vd1 vd1Var = (vd1) obj2;
                ae1 ae1Var = (ae1) obj;
                vd1Var.b.u();
                if (ae1Var.getParent() != null) {
                    vd1Var.a.M0(ae1Var);
                    break;
                }
                break;
            case 19:
                CarResultStub.lambda$notifyResults$1((Map.Entry) obj2, obj);
                break;
            case 20:
                ((mg1) obj2).o0((String) obj);
                break;
            case 21:
                jh1 jh1Var = (jh1) obj2;
                jh1Var.getClass();
                u41.b0(jh1Var).Q(R.raw.ic_ban, 36, nm.X2(ki6.a0(null, null, 2131745618, n6f.k((qzc) obj, true)))).k(false);
                jh1Var.h1();
                break;
            case 22:
                jh1 jh1Var2 = (jh1) obj2;
                TLObject tLObject2 = (TLObject) obj;
                jh1Var2.getClass();
                if (emb.d(hqb.b, tLObject2)) {
                    du2.v(null, 2131752403, u41.b0(jh1Var2), R.raw.msg_antispam, 36);
                    break;
                } else {
                    du2.v(null, 2131743328, emb.d(hqb.a, tLObject2) ? u41.b0(jh1Var2) : u41.b0(jh1Var2), R.raw.error, 36);
                    break;
                }
            case 23:
                ((ai1) obj2).presentFragment(yv1.ra(((qxb) obj).bot_id));
                break;
            case 24:
                ai1 ai1Var = (ai1) obj2;
                ai1Var.getMessagesController().N3(null, (qzc) obj, null, ai1Var.getClassGuid(), null, false, false);
                break;
            case 25:
                gi1 gi1Var = (gi1) obj2;
                gi1Var.d = (ahd) obj;
                gi1Var.L.animate().cancel();
                gi1Var.L.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new sz0(gi1Var, (byte) 6));
                gi1Var.d(true);
                gi1Var.c(null);
                break;
            case 26:
                jj1 jj1Var = (jj1) obj2;
                jj1Var.getClass();
                jj1Var.presentFragment(z9b.m0((tub) obj, true));
                break;
            case 27:
                List list = (List) obj;
                hj1 hj1Var = ((gj1) obj2).b;
                int i9 = hj1Var.a;
                qje qjeVar = hj1Var.d;
                ArrayList arrayList4 = hj1Var.c;
                if (list != null && !list.isEmpty()) {
                    hj1Var.n = true;
                    arrayList4.clear();
                    arrayList4.add(0, new gg2((x24) list.get(0)));
                    if (hj1Var.w != null && hj1Var.f) {
                        arrayList4.add(0, new gg2(x24.a(i9)));
                    }
                    wie wieVar = hj1Var.b;
                    int a = wieVar != null ? wieVar.a() : aje.I.o();
                    for (int i10 = 1; i10 < list.size(); i10++) {
                        x24 x24Var = (x24) list.get(i10);
                        gg2 gg2Var = new gg2(x24Var);
                        x24Var.n(i9);
                        gg2Var.c = a;
                        arrayList4.add(gg2Var);
                    }
                    for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                        gg2 gg2Var2 = (gg2) arrayList4.get(i11);
                        boolean z = TextUtils.equals(hj1Var.s, gg2Var2.a()) || (TextUtils.isEmpty(hj1Var.s) && gg2Var2.a.a);
                        gg2Var2.d = z;
                        if (z) {
                            i = i11;
                        }
                    }
                    fj1 fj1Var = hj1Var.h;
                    if (fj1Var != null) {
                        fj1Var.f();
                    }
                    qjeVar.animate().alpha(1.0f).setDuration(150L).start();
                    boolean z2 = hj1Var.n;
                    kp4 kp4Var = hj1Var.e;
                    if (z2) {
                        nm.Y3(kp4Var, false, 1.0f, true, true);
                    } else {
                        nm.Y3(kp4Var, true, 1.0f, true, true);
                    }
                    if (i >= 0 && (qjeVar.getLayoutManager() instanceof tb6)) {
                        ((tb6) qjeVar.getLayoutManager()).g1(i, (nm.q.x - nm.M(83.0f)) / 2);
                        break;
                    }
                }
                break;
            case 28:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((uj1) obj2).n0 = tL_error == null || !tL_error.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                break;
            default:
                uj1 uj1Var = (uj1) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList5 = uj1Var.j0;
                uj1Var.h0 = false;
                if (tLObject3 != null && uj1Var.getParentActivity() != null) {
                    for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                        uj1Var.P.removeView((View) arrayList5.get(i12));
                    }
                    arrayList5.clear();
                    vad vadVar = (vad) tLObject3;
                    int i13 = 0;
                    while (i13 < vadVar.chats.size()) {
                        lb lbVar = new lb(uj1Var.getParentActivity(), new oj1(uj1Var, b2), false, 0);
                        lbVar.a(vadVar.chats.get(i13), i13 == vadVar.chats.size() - 1);
                        arrayList5.add(lbVar);
                        uj1Var.P.addView(lbVar, nqh.o(-1, 72));
                        i13++;
                    }
                    uj1Var.u0();
                    break;
                }
                break;
        }
    }
}
