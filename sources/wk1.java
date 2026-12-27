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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kce kceVar;
        vn1 vn1Var;
        opd opdVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.Chat O0;
        lz1 lz1Var;
        byte b = this.a;
        byte b2 = 2;
        hh7 hh7Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((el1) obj2).l0((String) obj);
                break;
            case 1:
                im1 im1Var = (im1) obj2;
                goc gocVar = (goc) obj;
                im1Var.t0 = gocVar;
                if (gocVar != null) {
                    im1Var.u0 = gocVar.level;
                }
                qce qceVar = im1Var.a1;
                if (qceVar != null && (kceVar = qceVar.j3) != null) {
                    kceVar.O(true);
                    break;
                }
                break;
            case 2:
                ((im1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
            case 3:
                lm1 lm1Var = (lm1) obj2;
                km1 km1Var = (km1) obj;
                vf2 vf2Var = lm1Var.a;
                km1 km1Var2 = lm1Var.E;
                if (km1Var == km1Var2) {
                    km1Var2.n.c(false);
                    km1 km1Var3 = lm1Var.E;
                    if (!km1Var3.g) {
                        TLObject tLObject = km1Var3.o;
                        vf2 vf2Var2 = lm1Var.a;
                        if (vf2Var2.getDelegate() != null) {
                            vf2Var2.getDelegate().E1(vf2Var2, tLObject, true);
                        }
                    } else if (vf2Var.getDelegate() != null) {
                        vf2Var.getDelegate().k2();
                    }
                }
                lm1Var.E = null;
                lm1Var.F = null;
                lm1Var.A = false;
                lm1Var.z = false;
                lm1Var.x.c(false);
                VelocityTracker velocityTracker = lm1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    lm1Var.C = null;
                    break;
                }
                break;
            case 4:
                yn1 yn1Var = (yn1) obj2;
                if (yn1Var.g0 == ((hh7) obj) && (vn1Var = yn1Var.o0) != null) {
                    vn1Var.v0(yn1Var);
                    break;
                }
                break;
            case 5:
                qx1 qx1Var = (qx1) obj2;
                opd[] opdVarArr = (opd[]) obj;
                if (!qx1Var.sc && (opdVar = opdVarArr[0]) != null) {
                    opdVarArr[0] = null;
                    if (qx1Var.C0 == opdVar) {
                        qx1Var.C0 = null;
                    }
                    an.F2(opdVar);
                    break;
                }
                break;
            case 6:
                qx1 qx1Var2 = (qx1) obj2;
                vf2 vf2Var3 = (vf2) obj;
                vf2Var3.getLocationInWindow(new int[2]);
                qx1Var2.S1.setTranslationY(vf2Var3.getTimeY() + ((r0[1] - r1.getTop()) - an.M(120.0f)));
                qx1Var2.S1.q(0.0f, ((((-an.M(16.0f)) + r0[0]) + vf2Var3.X9) + vf2Var3.V9) - (vf2Var3.Y9 / 2.0f));
                qx1Var2.S1.y();
                break;
            case 7:
                ((qx1) obj2).B9((h2c) obj);
                break;
            case 8:
                ((yw0) obj2).a((TLRPC.User) obj);
                break;
            case 9:
                qx1 qx1Var3 = (qx1) obj2;
                qx1Var3.getClass();
                qx1Var3.presentFragment(ProfileActivity.m3(((TLRPC.User[]) obj)[0].id));
                break;
            case 10:
                ((qx1) obj2).Oa((w66) obj);
                break;
            case 11:
                qx1 qx1Var4 = (qx1) obj2;
                f31.r(qx1Var4.getParentActivity(), Uri.parse(((h0c) obj).url), qx1Var4.E8 == 0, false);
                break;
            case 12:
                ((qx1) obj2).G9((u9d) obj);
                break;
            case 13:
                qx1 qx1Var5 = (qx1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                qx1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    dl.t0(oo6.M0(2131744829, null), qx1Var5);
                    break;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    dl.t0(oo6.M0(2131753908, null), qx1Var5);
                    break;
                } else {
                    dl.t0(tL_error.text, qx1Var5);
                    break;
                }
            case 14:
                qx1 qx1Var6 = (qx1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    qx1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 15:
                ((qx1) obj2).G6((er1) obj);
                break;
            case 16:
                ((qx1) obj2).La((TLRPC.Chat) obj);
                break;
            case 17:
                dv6 dv6Var = (dv6) obj2;
                o oVar = (o) obj;
                if (dv6Var.m() == 1 && dv6Var.n(0) != null && ((ArrayList) dv6Var.n(0)).size() == 1) {
                    hh7Var = (hh7) ((ArrayList) dv6Var.n(0)).get(0);
                }
                if (hh7Var != null && (message = hh7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < hh7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = hh7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            an.h3(new wk1(oVar, hh7Var.k.media.webpage, (byte) 18));
                            break;
                        }
                    }
                }
                an.h3(new sq1(oVar, (byte) 4));
                break;
            case 18:
                ((o) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                break;
            case 19:
                qx1 qx1Var7 = (qx1) obj2;
                View view = (View) obj;
                if (qx1Var7.getParentActivity() != null) {
                    qx1Var7.d1.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                    qx1Var7.d1.l(qx1Var7.P, null);
                    qx1Var7.d1.s(16.0f);
                    qx1Var7.d1.r(true);
                    qx1Var7.d1.v(oo6.M0(2131753057, null));
                    qx1Var7.d1.p(0.0f, 96.0f);
                    qx1Var7.d1.setTranslationY(an.M(10.0f) + ((view.getTop() - qx1Var7.jb) - qx1Var7.q1.getHeight()));
                    qx1Var7.q1.addView(qx1Var7.d1, hyg.e(-1, 100, 87));
                    ls5 ls5Var = qx1Var7.d1;
                    ls5Var.u0 = new b10(qx1Var7, b2);
                    ls5Var.y();
                    ns5.x.b();
                    break;
                }
                break;
            case 20:
                ((qx1) obj2).q1.removeView((vu1) obj);
                break;
            case 21:
                hh7 hh7Var2 = (hh7) obj;
                qx1 qx1Var8 = ((ss1) obj2).s;
                SparseArray[] sparseArrayArr = qx1Var8.L6;
                hh7 hh7Var3 = (hh7) sparseArrayArr[0].get(hh7Var2.i1());
                if (hh7Var3 != null && hh7Var3 != hh7Var2) {
                    hh7 hh7Var4 = (hh7) sparseArrayArr[0].get(hh7Var2.i1());
                    hh7Var4.k.reactions = hh7Var2.k.reactions;
                    hh7Var2 = hh7Var4;
                }
                qx1Var8.rd(hh7Var2, true);
                gl9.f();
                break;
            case 22:
                yn1 yn1Var2 = (yn1) obj;
                qx1 qx1Var9 = ((sv1) ((pv1) obj2).f).a.U;
                int i2 = qx1.Yd;
                qx1Var9.sb();
                yn1Var2.getMessageObject().r = false;
                yn1Var2.invalidate();
                break;
            case 23:
                ls5 ls5Var2 = (ls5) obj;
                qx1 qx1Var10 = ((ax1) obj2).a;
                qx1Var10.q1.removeView(ls5Var2);
                if (ls5Var2 == qx1Var10.T1) {
                    qx1Var10.T1 = null;
                    break;
                }
                break;
            case 24:
                Long l = (Long) obj;
                qx1 qx1Var11 = ((uw1) obj2).U2.a;
                String str = (l.longValue() >= 0 || (O0 = qx1Var11.getMessagesController().O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                w50.w(TextUtils.isEmpty(str) ? oo6.M0(2131745744, null) : oo6.a0(null, null, 2131745745, str), w51.b0(qx1Var11), R.raw.contact_check, 36);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((ey1) obj).run();
                k5h.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (lz1Var = chatActivityEnterView2.i1) != null && lz1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.H1();
                    chatActivityEnterView2.C5 = false;
                    break;
                }
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                dl.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new xef(obj, (byte) 17), chatActivityEnterView3.N4);
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                w66 w66Var = (w66) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == w66Var) {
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
