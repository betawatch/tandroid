// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iqb iqbVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.Chat N0;
        sx1 sx1Var;
        byte b = this.a;
        byte b2 = 18;
        s67 s67Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((jk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
            case 1:
                mk1 mk1Var = (mk1) obj2;
                lk1 lk1Var = (lk1) obj;
                bd2 bd2Var = mk1Var.a;
                lk1 lk1Var2 = mk1Var.E;
                if (lk1Var == lk1Var2) {
                    lk1Var2.n.c(false);
                    lk1 lk1Var3 = mk1Var.E;
                    if (!lk1Var3.g) {
                        TLObject tLObject = lk1Var3.o;
                        bd2 bd2Var2 = mk1Var.a;
                        if (bd2Var2.getDelegate() != null) {
                            bd2Var2.getDelegate().F1(bd2Var2, tLObject, true);
                        }
                    } else if (bd2Var.getDelegate() != null) {
                        bd2Var.getDelegate().k2();
                    }
                }
                mk1Var.E = null;
                mk1Var.F = null;
                mk1Var.A = false;
                mk1Var.z = false;
                mk1Var.x.c(false);
                VelocityTracker velocityTracker = mk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    mk1Var.C = null;
                    break;
                }
                break;
            case 2:
                dm1 dm1Var = (dm1) obj2;
                dm1Var.g1.l(dm1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                break;
            case 3:
                dm1 dm1Var2 = (dm1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = dm1Var2.getMessageObject().e1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(dm1Var2.I).sendRequestTyped(tL_resolveStarGiftOffer, new wf2((Object) dm1Var2, obj, (byte) 6));
                break;
            case 4:
                d41.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                break;
            case 5:
                zv1 zv1Var = (zv1) obj2;
                iqb[] iqbVarArr = (iqb[]) obj;
                if (!zv1Var.ac && (iqbVar = iqbVarArr[0]) != null) {
                    iqbVarArr[0] = null;
                    if (zv1Var.y0 == iqbVar) {
                        zv1Var.y0 = null;
                    }
                    hm.B2(iqbVar);
                    break;
                }
                break;
            case 6:
                zv1 zv1Var2 = (zv1) obj2;
                bd2 bd2Var3 = (bd2) obj;
                bd2Var3.getLocationInWindow(new int[2]);
                zv1Var2.O1.setTranslationY(bd2Var3.getTimeY() + ((r0[1] - r3.getTop()) - hm.L(120.0f)));
                zv1Var2.O1.p(0.0f, ((((-hm.L(16.0f)) + r0[0]) + bd2Var3.P9) + bd2Var3.N9) - (bd2Var3.Q9 / 2.0f));
                zv1Var2.O1.w();
                break;
            case 7:
                zv1 zv1Var3 = (zv1) obj2;
                zv1Var3.getClass();
                zv1Var3.presentFragment(ProfileActivity.S2(((TLRPC.User[]) obj)[0].id));
                break;
            case 8:
                ((zv1) obj2).r9((TLRPC.TL_inlineBotWebView) obj);
                break;
            case 9:
                ((hv0) obj2).a((TLRPC.User) obj);
                break;
            case 10:
                zv1 zv1Var4 = (zv1) obj2;
                m11.r(zv1Var4.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) obj).url), zv1Var4.x8 == 0, false);
                break;
            case 11:
                ((zv1) obj2).Ea((bw5) obj);
                break;
            case 12:
                ((zv1) obj2).w9((TLRPC.TL_messages_sendScheduledMessages) obj);
                break;
            case 13:
                zv1 zv1Var5 = (zv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                zv1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    jk.t0(nd6.M0(2131744998, null), zv1Var5);
                    break;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    jk.t0(nd6.M0(2131753916, null), zv1Var5);
                    break;
                } else {
                    jk.t0(tL_error.text, zv1Var5);
                    break;
                }
            case 14:
                ((zv1) obj2).z6((ip1) obj);
                break;
            case 15:
                zv1 zv1Var6 = (zv1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    zv1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 16:
                ((zv1) obj2).Ba((TLRPC.Chat) obj);
                break;
            case 17:
                zj6 zj6Var = (zj6) obj2;
                p pVar = (p) obj;
                if (zj6Var.m() == 1 && zj6Var.n(0) != null && ((ArrayList) zj6Var.n(0)).size() == 1) {
                    s67Var = (s67) ((ArrayList) zj6Var.n(0)).get(0);
                }
                if (s67Var != null && (message = s67Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < s67Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = s67Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            hm.c3(new vj1(pVar, s67Var.k.media.webpage, b2));
                            break;
                        }
                    }
                }
                hm.c3(new zo1(pVar, (byte) 3));
                break;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                break;
            case 19:
                zv1 zv1Var7 = (zv1) obj2;
                View view = (View) obj;
                if (zv1Var7.getParentActivity() != null) {
                    zv1Var7.Z0.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
                    zv1Var7.Z0.l(zv1Var7.L);
                    zv1Var7.Z0.r(16.0f);
                    zv1Var7.Z0.q(true);
                    zv1Var7.Z0.u(nd6.M0(2131753063, null));
                    zv1Var7.Z0.o(0.0f, 96.0f);
                    zv1Var7.Z0.setTranslationY(hm.L(10.0f) + ((view.getTop() - zv1Var7.Ya) - zv1Var7.m1.getHeight()));
                    zv1Var7.m1.addView(zv1Var7.Z0, dve.e(-1, 100, 87));
                    ei5 ei5Var = zv1Var7.Z0;
                    ei5Var.r0 = new mz(zv1Var7, (byte) 28);
                    ei5Var.w();
                    gi5.x.b();
                    break;
                }
                break;
            case 20:
                ((zv1) obj2).m1.removeView((gt1) obj);
                break;
            case 21:
                s67 s67Var2 = (s67) obj;
                zv1 zv1Var8 = ((yq1) obj2).s;
                SparseArray[] sparseArrayArr = zv1Var8.G6;
                s67 s67Var3 = (s67) sparseArrayArr[0].get(s67Var2.e1());
                if (s67Var3 != null && s67Var3 != s67Var2) {
                    s67 s67Var4 = (s67) sparseArrayArr[0].get(s67Var2.e1());
                    s67Var4.k.reactions = s67Var2.k.reactions;
                    s67Var2 = s67Var4;
                }
                zv1Var8.Zc(s67Var2, true);
                h79.f();
                break;
            case 22:
                dm1 dm1Var3 = (dm1) obj;
                zv1 zv1Var9 = ((du1) ((cv1) obj2).f).a.R;
                int i2 = zv1.Dd;
                zv1Var9.hb();
                dm1Var3.getMessageObject().r = false;
                dm1Var3.invalidate();
                break;
            case 23:
                ei5 ei5Var2 = (ei5) obj;
                zv1 zv1Var10 = ((jv1) obj2).a;
                zv1Var10.m1.removeView(ei5Var2);
                if (ei5Var2 == zv1Var10.P1) {
                    zv1Var10.P1 = null;
                    break;
                }
                break;
            case 24:
                Long l = (Long) obj;
                zv1 zv1Var11 = ((dv1) obj2).V2.a;
                String str = (l.longValue() >= 0 || (N0 = zv1Var11.getMessagesController().N0(Long.valueOf(-l.longValue()))) == null) ? "" : N0.title;
                b10.v(TextUtils.isEmpty(str) ? nd6.M0(2131745877, null) : nd6.a0(null, null, 2131745878, str), d41.b0(zv1Var11), R.raw.contact_check, 36);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.f8;
                ((ow1) obj).run();
                f2f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.f8;
                if (chatActivityEnterView2.Q3 == tL_document && (sx1Var = chatActivityEnterView2.f1) != null && sx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.D1();
                    chatActivityEnterView2.z5 = false;
                    break;
                }
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.f8;
                jk.J(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new jcd((ex1) obj, b2), chatActivityEnterView3.K4);
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                bw5 bw5Var = (bw5) obj;
                int i6 = ChatActivityEnterView.f8;
                if (chatActivityEnterView4.F7 == bw5Var) {
                    chatActivityEnterView4.F7 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.f8;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                break;
        }
    }
}
