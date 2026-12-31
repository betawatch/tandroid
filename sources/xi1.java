// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xi1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        kgf kgfVar;
        tl1 tl1Var;
        jue jueVar;
        fac facVar;
        mfc mfcVar;
        tcd tcdVar;
        iqb O0;
        rw1 rw1Var;
        byte b = this.a;
        byte b2 = 2;
        z77 z77Var = null;
        Object[] objArr = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ej1 ej1Var = (ej1) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = ej1Var.j0;
                ej1Var.h0 = false;
                if (tLObject != null && ej1Var.getParentActivity() != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ej1Var.P.removeView((View) arrayList.get(i));
                    }
                    arrayList.clear();
                    wld wldVar = (wld) tLObject;
                    int i2 = 0;
                    while (i2 < wldVar.chats.size()) {
                        nb nbVar = new nb(ej1Var.getParentActivity(), new yi1(ej1Var, objArr == true ? 1 : 0), false, 0);
                        nbVar.a(i2 == wldVar.chats.size() - 1, wldVar.chats.get(i2));
                        arrayList.add(nbVar);
                        ej1Var.P.addView(nbVar, g2i.o(-1, 72));
                        i2++;
                    }
                    ej1Var.t0();
                    break;
                }
                break;
            case 1:
                gk1 gk1Var = (gk1) obj2;
                osd osdVar = (osd) obj;
                gk1Var.t0 = osdVar;
                if (osdVar != null) {
                    gk1Var.u0 = osdVar.level;
                }
                pgf pgfVar = gk1Var.a1;
                if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                    kgfVar.O(true);
                    break;
                }
                break;
            case 2:
                ((gk1) obj2).E((rrd) obj);
                break;
            case 3:
                jk1 jk1Var = (jk1) obj2;
                ik1 ik1Var = (ik1) obj;
                hc2 hc2Var = jk1Var.a;
                ik1 ik1Var2 = jk1Var.E;
                if (ik1Var == ik1Var2) {
                    ik1Var2.n.c(false);
                    ik1 ik1Var3 = jk1Var.E;
                    if (!ik1Var3.g) {
                        TLObject tLObject2 = ik1Var3.o;
                        hc2 hc2Var2 = jk1Var.a;
                        if (hc2Var2.getDelegate() != null) {
                            hc2Var2.getDelegate().I1(hc2Var2, tLObject2, true);
                        }
                    } else if (hc2Var.getDelegate() != null) {
                        hc2Var.getDelegate().i2();
                    }
                }
                jk1Var.E = null;
                jk1Var.F = null;
                jk1Var.A = false;
                jk1Var.z = false;
                jk1Var.x.c(false);
                VelocityTracker velocityTracker = jk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    jk1Var.C = null;
                    break;
                }
                break;
            case 4:
                wl1 wl1Var = (wl1) obj2;
                if (wl1Var.g0 == ((z77) obj) && (tl1Var = wl1Var.o0) != null) {
                    tl1Var.z0(wl1Var);
                    break;
                }
                break;
            case 5:
                wu1 wu1Var = (wu1) obj2;
                jue[] jueVarArr = (jue[]) obj;
                if (!wu1Var.sc && (jueVar = jueVarArr[0]) != null) {
                    jueVarArr[0] = null;
                    if (wu1Var.C0 == jueVar) {
                        wu1Var.C0 = null;
                    }
                    pm.F2(jueVar);
                    break;
                }
                break;
            case 6:
                wu1 wu1Var2 = (wu1) obj2;
                hc2 hc2Var3 = (hc2) obj;
                hc2Var3.getLocationInWindow(new int[2]);
                wu1Var2.S1.setTranslationY(hc2Var3.getTimeY() + ((r0[1] - r1.getTop()) - pm.M(120.0f)));
                wu1Var2.S1.q(0.0f, ((((-pm.M(16.0f)) + r0[0]) + hc2Var3.ka) + hc2Var3.ia) - (hc2Var3.la / 2.0f));
                wu1Var2.S1.y();
                break;
            case 7:
                wu1 wu1Var3 = (wu1) obj2;
                wu1Var3.getClass();
                wu1Var3.presentFragment(ProfileActivity.m3(((s8d[]) obj)[0].id));
                break;
            case 8:
                ((wu1) obj2).B9((izb) obj);
                break;
            case 9:
                ((nv0) obj2).a((s8d) obj);
                break;
            case 10:
                wu1 wu1Var4 = (wu1) obj2;
                j4h.r(wu1Var4.getParentActivity(), Uri.parse(((clb) obj).url), wu1Var4.E8 == 0, false);
                break;
            case 11:
                ((wu1) obj2).G9((afe) obj);
                break;
            case 12:
                wu1 wu1Var5 = (wu1) obj2;
                jxb jxbVar = (jxb) obj;
                wu1Var5.getClass();
                if (jxbVar.text.startsWith("SLOWMODE_WAIT_")) {
                    sk.t0(rf6.M0(2131744794, null), wu1Var5);
                    break;
                } else if (jxbVar.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    sk.t0(rf6.M0(2131753908, null), wu1Var5);
                    break;
                } else {
                    sk.t0(jxbVar.text, wu1Var5);
                    break;
                }
            case 13:
                ((wu1) obj2).Oa((wx5) obj);
                break;
            case 14:
                ((wu1) obj2).G6((yo1) obj);
                break;
            case 15:
                wu1 wu1Var6 = (wu1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    wu1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 16:
                ((wu1) obj2).La((iqb) obj);
                break;
            case 17:
                bm6 bm6Var = (bm6) obj2;
                p pVar = (p) obj;
                if (bm6Var.m() == 1 && bm6Var.n(0) != null && ((ArrayList) bm6Var.n(0)).size() == 1) {
                    z77Var = (z77) ((ArrayList) bm6Var.n(0)).get(0);
                }
                if (z77Var != null && (facVar = z77Var.k) != null && (mfcVar = facVar.media) != null && (tcdVar = mfcVar.webpage) != null && tcdVar.attributes != null) {
                    for (int i3 = 0; i3 < z77Var.k.media.webpage.attributes.size(); i3++) {
                        ucd ucdVar = z77Var.k.media.webpage.attributes.get(i3);
                        if ((ucdVar instanceof zcd) && ((zcd) ucdVar).storyItem != null) {
                            pm.h3(new xi1(pVar, z77Var.k.media.webpage, (byte) 18));
                            break;
                        }
                    }
                }
                pm.h3(new ro1(pVar, (byte) 4));
                break;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (tcd) obj);
                break;
            case 19:
                wu1 wu1Var7 = (wu1) obj2;
                View view = (View) obj;
                if (wu1Var7.getParentActivity() != null) {
                    wu1Var7.d1.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                    wu1Var7.d1.l(wu1Var7.P, null);
                    wu1Var7.d1.s(16.0f);
                    wu1Var7.d1.r(true);
                    wu1Var7.d1.v(rf6.M0(2131753057, null));
                    wu1Var7.d1.p(0.0f, 96.0f);
                    wu1Var7.d1.setTranslationY(pm.M(10.0f) + ((view.getTop() - wu1Var7.jb) - wu1Var7.q1.getHeight()));
                    wu1Var7.q1.addView(wu1Var7.d1, g2i.e(-1, 100, 87));
                    wj5 wj5Var = wu1Var7.d1;
                    wj5Var.u0 = new i00(wu1Var7, b2);
                    wj5Var.y();
                    yj5.x.b();
                    break;
                }
                break;
            case 20:
                ((wu1) obj2).q1.removeView((ms1) obj);
                break;
            case 21:
                z77 z77Var2 = (z77) obj;
                wu1 wu1Var8 = ((qq1) obj2).s;
                SparseArray[] sparseArrayArr = wu1Var8.L6;
                z77 z77Var3 = (z77) sparseArrayArr[0].get(z77Var2.j1());
                if (z77Var3 != null && z77Var3 != z77Var2) {
                    z77 z77Var4 = (z77) sparseArrayArr[0].get(z77Var2.j1());
                    z77Var4.k.reactions = z77Var2.k.reactions;
                    z77Var2 = z77Var4;
                }
                wu1Var8.td(z77Var2, true);
                l99.f();
                break;
            case 22:
                wl1 wl1Var2 = (wl1) obj;
                wu1 wu1Var9 = ((ht1) ((eu1) obj2).f).a.U;
                int i4 = wu1.Yd;
                wu1Var9.sb();
                wl1Var2.getMessageObject().r = false;
                wl1Var2.invalidate();
                break;
            case 23:
                wj5 wj5Var2 = (wj5) obj;
                wu1 wu1Var10 = ((iu1) obj2).a;
                wu1Var10.q1.removeView(wj5Var2);
                if (wj5Var2 == wu1Var10.T1) {
                    wu1Var10.T1 = null;
                    break;
                }
                break;
            case 24:
                Long l = (Long) obj;
                wu1 wu1Var11 = ((iu1) ((fu1) obj2).V2).a;
                String str = (l.longValue() >= 0 || (O0 = wu1Var11.getMessagesController().O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                c50.w(TextUtils.isEmpty(str) ? rf6.M0(2131745711, null) : rf6.a0(null, null, 2131745712, str), j41.b0(wu1Var11), R.raw.contact_check, 36);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((jv1) obj).run();
                i9i.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (rw1Var = chatActivityEnterView2.i1) != null && rw1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.I1();
                    chatActivityEnterView2.C5 = false;
                    break;
                }
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                sk.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new jt2(obj, (byte) 19), chatActivityEnterView3.N4);
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                wx5 wx5Var = (wx5) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == wx5Var) {
                    chatActivityEnterView4.Q8 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                float f5 = ChatActivityEnterView.s9;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.d0 = null;
                break;
        }
    }
}
