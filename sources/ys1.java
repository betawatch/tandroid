// default package

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ys1 implements ml1 {
    public final /* synthetic */ et1 a;

    public ys1(et1 et1Var) {
        this.a = et1Var;
    }

    @Override // ml1
    public final e B() {
        return this.a.U;
    }

    @Override // ml1
    public final void K(pl1 pl1Var, int i) {
        ce7 ce7Var = new ce7((Object) this, (Object) pl1Var, i, (byte) 13);
        ku1 ku1Var = this.a.U;
        if (!ku1Var.H0.R) {
            ce7Var.run();
        } else {
            ku1Var.Xb(false, true, true);
            pm.i3(ce7Var, 80L);
        }
    }

    @Override // ml1
    public final void M(long j) {
        ku1 ku1Var = this.a.U;
        int i = ku1.Yd;
        ku1Var.Pa(j);
    }

    @Override // ml1
    public final void R(pl1 pl1Var) {
        ku1 ku1Var = this.a.U;
        n57 messageObject = pl1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !pl1Var.getMessageObject().c4() && pl1Var.getMessageObject().m5() && pl1Var.getMessageObject().g3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var.getResourceProvider(), ku1Var.getParentActivity());
            String M0 = md6.M0(2131745815, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131745816, null);
            alertDialog$Builder.j(md6.M0(2131745852, null), new rc1((Object) this, (byte) 13));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            ku1Var.showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, ku1Var.getResourceProvider());
            }
        }
    }

    @Override // ml1
    public final void W(pl1 pl1Var) {
        ku1 ku1Var = this.a.U;
        if (ku1Var.E0 == null || ku1Var.H0 == null) {
            return;
        }
        ViewParent parent = pl1Var.getParent();
        cr1 cr1Var = ku1Var.E0;
        if (parent == cr1Var) {
            cr1Var.getClass();
            int U = RecyclerView.U(pl1Var);
            if (U != -1) {
                ku1Var.H0.g(U);
            }
        }
    }

    @Override // ml1
    public final void X(pl1 pl1Var) {
        ku1 ku1Var = this.a.U;
        n57 messageObject = pl1Var.getMessageObject();
        if (messageObject == null || ku1Var.k2 == null) {
            return;
        }
        if (lc2.p0(ku1Var.e)) {
            ku1Var.k2.k(n57.z1(messageObject.k), true);
        } else {
            ku1Var.k2.k(messageObject.g2(), true);
        }
    }

    @Override // ml1
    public final long a() {
        return 0L;
    }

    @Override // ml1
    public final long b() {
        return this.a.U.b();
    }

    public final void c(pl1 pl1Var) {
        ku1 ku1Var = this.a.U;
        o11 o11Var = ku1Var.Kc;
        if (o11Var != null) {
            o11Var.a(true);
        }
        ku1Var.Kc = pl1Var.getMessageObject() == null ? null : new tt1(this, pl1Var, (byte) 7);
    }

    @Override // ml1
    public final void f0(pl1 pl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        ku1 ku1Var = this.a.U;
        if (str != null) {
            c(pl1Var);
            o11 o11Var = ku1Var.Kc;
            do8 do8Var = do8.M2;
            fx4.V0(LaunchActivity.R(), str, o11Var);
            return;
        }
        i = ((e) ku1Var).currentAccount;
        sn8 sn8Var = new sn8(ku1Var, i, ku1Var.l(), new cz4(tL_premiumGiftOption), null, ku1Var.Na);
        sn8Var.D2 = false;
        sn8Var.W1 = pl1Var.getMessageObject().b4();
        ku1Var.showDialog(sn8Var);
    }

    @Override // ml1, gb2
    public final boolean l() {
        return false;
    }

    @Override // ml1
    public final boolean m0(pl1 pl1Var, float f, float f2) {
        boolean z;
        ku1 ku1Var = this.a.U;
        z = ((e) ku1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return ku1Var.f6(pl1Var, false, false, f, f2, true, true, false);
    }

    @Override // ml1
    public final void n(n92 n92Var, dsb dsbVar, hbd hbdVar) {
        xr1 xr1Var = this.a.U.gb;
        FrameLayout frameLayout = xr1Var.K;
        HashMap hashMap = xr1Var.f;
        Random random = xr1Var.h;
        ArrayList arrayList = xr1Var.J;
        if (arrayList.size() > 12 || !n92Var.getPhotoImage().D()) {
            return;
        }
        float f = n92Var.getPhotoImage().R0;
        float f2 = n92Var.getPhotoImage().Q0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((ow3) arrayList.get(i3)).p == n92Var.getMessageObject().j1()) {
                i++;
                if (((ow3) arrayList.get(i3)).r.x() == null || ((ow3) arrayList.get(i3)).r.x().u()) {
                    return;
                }
            }
            if (((ow3) arrayList.get(i3)).q != null && dsbVar != null && ((ow3) arrayList.get(i3)).q.id == dsbVar.id) {
                i2++;
            }
        }
        if (i < 4) {
            ow3 ow3Var = new ow3();
            ow3Var.h = true;
            if (!ow3Var.i) {
                ow3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                ow3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            ow3Var.p = n92Var.getMessageObject().j1();
            ow3Var.m = true;
            ImageReceiver imageReceiver = ow3Var.r;
            imageReceiver.x0 = true;
            int f3 = pw3.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(dsbVar.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(dsbVar.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.y1 = dja.k(sb, ow3Var.p, "_");
            }
            ow3Var.q = dsbVar;
            ow3Var.r.b0(vo5.d(hbdVar, dsbVar), vd4.p(f3, f3, "_"), null, "tgs", xr1Var.c, 1);
            imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.L(0);
            if (imageReceiver.x() != null) {
                if (ow3Var.h) {
                    imageReceiver.x().J(0, false, true);
                }
                imageReceiver.x().start();
            }
            arrayList.add(ow3Var);
            if (xr1Var.n) {
                imageReceiver.H();
                imageReceiver.n0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // ml1
    public final void o(pl1 pl1Var) {
        fr1 fr1Var;
        ku1 ku1Var = this.a.U;
        n57 messageObject = pl1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        cr1 cr1Var = ku1Var.E0;
        if (cr1Var != null && (fr1Var = ku1Var.G0) != null && fr1Var.y < 0) {
            int childCount = cr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = ku1Var.E0.getChildAt(childCount);
                ku1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && kmh.d(childAt)) {
                    ku1Var.r7(childAt);
                    break;
                }
                childCount--;
            }
        }
        ku1Var.ud(messageObject, false);
    }

    @Override // ml1
    public final void r(pl1 pl1Var, String str) {
        c(pl1Var);
        ku1 ku1Var = this.a.U;
        fx4.V0(ku1Var, str, ku1Var.Kc);
    }

    @Override // ml1
    public final void t(pl1 pl1Var, int i, int i2) {
        kq1 kq1Var = new kq1((Object) this, (Object) pl1Var, i, i2, (byte) 1);
        ku1 ku1Var = this.a.U;
        if (!ku1Var.H0.R) {
            kq1Var.run();
        } else {
            ku1Var.Xb(false, true, true);
            pm.i3(kq1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ml1
    public final void u(pl1 pl1Var) {
        hbd hbdVar;
        hbd hbdVar2;
        File L;
        int i;
        mbd mbdVar;
        String str;
        n57 messageObject = pl1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        ku1 ku1Var = this.a.U;
        s0.U1(null, ku1Var, ku1Var.Na);
        qnc y = sc4.y(messageObject.p0, 640, false, null, false);
        if (pl1Var.getMessageObject().D == 24) {
            v9b orCreateStoryViewer = ku1Var.getOrCreateStoryViewer();
            cr1 cr1Var = ku1Var.E0;
            orCreateStoryViewer.getClass();
            n57 messageObject2 = pl1Var.getMessageObject();
            if (ku1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            fec fecVar = messageObject2.k.media;
            i0d i0dVar = fecVar.storyItem;
            i0dVar.dialogId = pth.n(fecVar.peer);
            i0dVar.messageId = messageObject2.j1();
            orCreateStoryViewer.J(ku1Var.getParentActivity(), messageObject2.k.media.storyItem, w3b.a(cr1Var));
            return;
        }
        if (pl1Var.getMessageObject().D == 22) {
            i = ((e) ku1Var).currentAccount;
            rd7 w1 = rd7.w1(i);
            if (pl1Var.g0() && messageObject.j1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                zue zueVar = w1.P2;
                if (zueVar != null) {
                    if (zueVar.s != null) {
                        for (int i2 = 0; i2 < w1.P2.s.size(); i2++) {
                            ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i2)).intValue(), true);
                        }
                    }
                    sc4.I(w1.currentAccount).b(w1.O2, false);
                    long j = w1.P2.n;
                    if (j != 0) {
                        if (j >= 0) {
                            x8d c2 = w1.c2(j);
                            if (c2 != null) {
                                c2.wallpaper = w1.P2.t;
                                jq7.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                            }
                        } else {
                            nlb P0 = w1.P0(-j);
                            if (P0 != null) {
                                P0.wallpaper = w1.P2.t;
                                jq7 f = jq7.f(w1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, P0, 0, bool, bool);
                            }
                        }
                    }
                    w1.P2 = null;
                    w1.O2 = null;
                }
                ku1Var.mb(messageObject);
                return;
            }
            if (!pl1Var.Q()) {
                ku1Var.qc();
                return;
            }
            b9c b9cVar = messageObject.k.action;
            if (b9cVar instanceof xbc) {
                mbd mbdVar2 = ((xbc) b9cVar).wallpaper;
                if (mbdVar2.pattern || mbdVar2.document == null) {
                    String str2 = mbdVar2.slug;
                    nbd nbdVar = mbdVar2.settings;
                    b5g b5gVar = new b5g(str2, nbdVar.background_color, nbdVar.second_background_color, nbdVar.third_background_color, nbdVar.fourth_background_color, pm.u1(nbdVar.rotation, false), r2.intensity / 100.0f, mbdVar2.settings.motion);
                    mbdVar = b5gVar;
                    if (mbdVar2 instanceof qbd) {
                        b5gVar.g = (qbd) mbdVar2;
                        mbdVar = b5gVar;
                    }
                } else {
                    mbdVar = mbdVar2;
                }
                boolean o = eve.I.o();
                fxe fxeVar = new fxe(mbdVar, ku1Var, o);
                nbd nbdVar2 = mbdVar2.settings;
                if (nbdVar2 != null) {
                    fxeVar.q1(nbdVar2.blur, nbdVar2.motion, nbdVar2.intensity / 100.0f);
                }
                fxeVar.v0 = messageObject;
                fxeVar.p1(n57.E0(messageObject.k));
                fxeVar.a.a = ku1Var.Na;
                fxeVar.u1 = new n41(ku1Var, o);
                ku1Var.presentFragment(fxeVar);
                return;
            }
            return;
        }
        ArrayList<hbd> arrayList = messageObject.k.action.photo.video_sizes;
        if (arrayList == null || arrayList.isEmpty()) {
            hbdVar = null;
            hbdVar2 = null;
        } else {
            hbdVar = sc4.z(1000, messageObject.k.action.photo.video_sizes);
            ArrayList<hbd> arrayList2 = messageObject.k.action.photo.video_sizes;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if ((arrayList2.get(i3) instanceof jbd) || (arrayList2.get(i3) instanceof kbd)) {
                    hbdVar2 = arrayList2.get(i3);
                    break;
                }
            }
            hbdVar2 = null;
        }
        if (pl1Var.getMessageObject().D != 21 || messageObject.c4()) {
            if (hbdVar != null) {
                PhotoViewer.s0().l1(hbdVar.location, vo5.i(hbdVar, messageObject.k.action.photo), ku1Var.pb);
                if (pl1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(md6.M0(2131743723, null));
                    return;
                }
                return;
            }
            if (y == null) {
                PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, ku1Var.pb);
                return;
            }
            PhotoViewer.s0().l1(y.location, vo5.h(y, messageObject.k.action.photo), ku1Var.pb);
            if (pl1Var.getMessageObject().D == 21) {
                PhotoViewer.s0().Y1(md6.M0(2131743726, null));
                return;
            }
            return;
        }
        if (messageObject.q) {
            return;
        }
        if (hbdVar2 != null) {
            jp5 jp5Var = new jp5(0, true, true);
            jp5Var.a = ku1Var;
            jp5Var.d();
            jp5Var.c.s1.Q0(null, hbdVar2, 0L);
            jp5Var.b = new un1((Object) ku1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], ku1Var.getUserConfig().e(), (byte) 6);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        vo5.i(hbdVar, messageObject.k.action.photo);
        sc4 fileLoader = ku1Var.getFileLoader();
        if (hbdVar == null) {
            TLRPC.Photo photo = messageObject.k.action.photo;
            fileLoader.getClass();
            L = sc4.L(photo);
        } else {
            fileLoader.getClass();
            L = sc4.L(hbdVar);
        }
        File file = new File(sc4.B(4), L.getName());
        if (!L.exists()) {
            if (!file.exists()) {
                return;
            } else {
                L = file;
            }
        }
        vp6 vp6Var = new vp6(0, L.getAbsolutePath(), 0, false, 0, 0);
        vp6Var.a = ku1Var.e0.getFieldText();
        vp6Var.b = hbdVar != null;
        arrayList3.add(vp6Var);
        PhotoViewer.s0().p1(arrayList3, 0, 1, false, new xs1(this, messageObject, vp6Var), null);
        if (vp6Var.b) {
            PhotoViewer.s0().Y1(md6.M0(2131743723, null));
        } else {
            PhotoViewer.s0().Y1(md6.M0(2131743726, null));
        }
        hp5 hp5Var = new hp5(1, ku1Var.getUserConfig().f());
        hp5Var.e = hbdVar != null;
        hp5Var.b = ku1Var.getMessagesController().b2(Long.valueOf(ku1Var.q6));
        PhotoViewer.s0().H1(hp5Var);
    }

    @Override // ml1
    public final void v(pl1 pl1Var, aqc aqcVar, boolean z, float f, float f2) {
        this.a.U.v6(pl1Var, aqcVar, z, f, f2);
    }

    @Override // ml1
    public final void O(cvb cvbVar) {
    }
}
