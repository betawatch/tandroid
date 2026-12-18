// default package

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ve(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bm bmVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int U;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        byte b3 = 1;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((s48) obj2).setValue(i3);
                ((te) obj).run();
                break;
            case 1:
                rl1 rl1Var = (rl1) obj2;
                njb njbVar = (njb) obj;
                gl1 gl1Var = rl1Var.J0;
                if (view.isEnabled() && !gl1Var.U && !rl1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (rl1Var.E0 <= currentTime) {
                        if (rl1Var.Q0 >= ep7.s1(i3).q4.A2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            xk1 xk1Var = new xk1(rl1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = xk1Var;
                            gl1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new yk1(rl1Var, njbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            d51.b0(njbVar).M(rl1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), cm.Q2(on6.G((int) ep7.s1(i3).q4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new wk1(rl1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        rl1Var.S0 = d51.b0(njbVar).Q(R.raw.timer_3, 36, cm.V2(on6.a0(null, null, 2131752927, xu0.F0(rl1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                zw1 zw1Var = (zw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (zw1Var.p1 != null && zw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                zw1 zw1Var2 = (zw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zw1Var2.y5 != null && i3 < arrayList.size()) {
                    zw1Var2.Xa(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((s55) obj2).c(new ce(obj, i3, (byte) 24));
                break;
            case 5:
                w62 w62Var = (w62) obj2;
                f6c f6cVar = (f6c) obj;
                y56 I = y56.I(w62Var, f6cVar, w62Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, on6.M0(2131742653, null), new ir7((Object) w62Var, i3, (Object) f6cVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, on6.M0(2131742722, null), new l62(w62Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -cm.M(48.0f));
                I.c0();
                break;
            case 6:
                wj3 wj3Var = (wj3) obj2;
                ksc kscVar = (ksc) obj;
                if (!wj3Var.T0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = wj3Var.q2;
                    boolean z2 = r5 ^ 1;
                    tL_chatBannedRights.send_media = z2;
                    tL_chatBannedRights.send_photos = z2;
                    tL_chatBannedRights.send_videos = z2;
                    tL_chatBannedRights.send_stickers = z2;
                    tL_chatBannedRights.send_gifs = z2;
                    tL_chatBannedRights.send_inline = z2;
                    tL_chatBannedRights.send_games = z2;
                    tL_chatBannedRights.send_audios = z2;
                    tL_chatBannedRights.send_docs = z2;
                    tL_chatBannedRights.send_voices = z2;
                    tL_chatBannedRights.send_roundvideos = z2;
                    tL_chatBannedRights.embed_links = z2;
                    tL_chatBannedRights.send_polls = z2;
                    tL_chatBannedRights.send_reactions = z2;
                    wj3Var.X0();
                    kscVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wj3Var.getContext());
                    String M0 = on6.M0(2131743241, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131743240, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                    eeVar.show();
                    break;
                }
            case 7:
                ((bp3) obj2).d4(i3, (y56) obj);
                break;
            case 8:
                dt5 dt5Var = (dt5) obj2;
                dt5Var.n = i3;
                dt5Var.b.e(false, view.getLeft());
                dt5Var.c.e(false, view.getRight());
                ((lr7) obj).a(i3);
                dt5Var.invalidate();
                break;
            case 9:
                ((iv6) obj2).v0(i3, (y56) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                ji9[] ji9VarArr = (ji9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    ji9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                ta8 ta8Var = (ta8) obj2;
                ta8Var.a(i3);
                ta8Var.b.w().i(i3 - 1, true);
                ta8Var.b.s((v21) obj);
                break;
            case 12:
                an8 an8Var = (an8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = an8Var.F1;
                e eVar = an8Var.r1;
                int i5 = an8Var.y1;
                if (i3 < i5 || i3 >= an8Var.z1) {
                    int i6 = an8Var.A1;
                    bmVar = (i3 < i6 || i3 >= an8Var.B1) ? null : (bm) an8Var.E1.get(i3 - i6);
                } else {
                    bmVar = (bm) arrayList2.get(i3 - i5);
                }
                if (bmVar != null) {
                    if (!an8Var.C1) {
                        bmVar.d = !bmVar.d;
                        if (i3 >= an8Var.y1 && i3 < an8Var.z1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((bm) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            an8Var.q1.setEnabled(z);
                            an8Var.x0();
                        }
                        ((ym8) viewGroup).setChecked(bmVar.d);
                        break;
                    } else {
                        int i8 = bmVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{on6.M0(2131751726, null)}, new ji((Object) an8Var, (Object) bmVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = bmVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    l21.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                l21.u(eVar.getParentActivity(), "mailto:" + bmVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + bmVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                pj4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                mxa mxaVar = (mxa) obj2;
                e eVar2 = (e) obj;
                ck2 ck2Var = mxaVar.K;
                ck2Var.a(!ck2Var.a.q, true);
                boolean z3 = ck2Var.a.q;
                d51 b0 = d51.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750181;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750180;
                }
                b0.P(i, on6.M0(i2, null)).j();
                mxaVar.d.h = Boolean.valueOf(z3);
                if (mxaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(mxaVar.M, true);
                    mxaVar.M = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ep7.s1(i3).j1(mxaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new ym7(mxaVar, eVar2, (byte) 17));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((u9a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                w64 w64Var = (w64) obj;
                iia iiaVar = ((hha) obj2).c;
                if (!w64Var.e && !ztc.h(iiaVar.c0).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new m09(iiaVar.g1, iiaVar.getContext(), iiaVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        fha fhaVar = iiaVar.l0;
                        if (i9 >= fhaVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((fhaVar.getChildAt(i9) instanceof mha) && (U = RecyclerView.U((view2 = fhaVar.getChildAt(i9)))) >= 0 && iiaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        iiaVar.g(num.intValue(), view2);
                    }
                    h44.y0(null, w64Var.b, false, null, null);
                    iiaVar.F0.add(Long.valueOf(w64Var.b.id));
                    iiaVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                xya xyaVar = (xya) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                m0b m0bVar = xyaVar.f;
                e eVar3 = m0bVar.i1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                xyaVar.E(false);
                xyaVar.s(i3);
                if (xyaVar.d.isEmpty()) {
                    m0bVar.R1(true);
                    m0bVar.z();
                }
                eVar3.getNotificationCenter().k(v18.i3, Long.valueOf(-m0bVar.a1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new gka((Object) xyaVar, (Object) chat, (byte) 14), null);
                break;
            case 17:
                g3b g3bVar = (g3b) obj;
                z2b z2bVar = ((f3b) obj2).a;
                if (!g3bVar.t()) {
                    if (!g3bVar.G0) {
                        d6 d6Var = z2bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        z2bVar.setSearchItem(g3bVar);
                        z2bVar.T(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = z2bVar.n0;
                    if (d6Var2 == null || d6Var2.a()) {
                        g3bVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                l21.u((Context) obj2, "https://" + ep7.s1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((se5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                vrc vrcVar = (vrc) obj2;
                vrcVar.e.a(true, true);
                ep7.s1(i3).R1().f(false, (ArrayList) obj, new is0(vrcVar, i3, (byte) 6));
                break;
            case 21:
                ((pdd) obj).a(Integer.valueOf(i3));
                ((qbd) obj2).setSelected(i3);
                break;
            case 22:
                ((ngd) obj2).a(i3, ((mgd) obj).h);
                break;
            case 23:
                f71 f71Var = (f71) obj2;
                jz0 jz0Var = (jz0) obj;
                if (!f71Var.U) {
                    pp2 pp2Var = xhd.d;
                    if (pp2Var != null && ((byte[]) pp2Var.f) != null) {
                        f71Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new tc(r5), new bf5(f71Var, jz0Var, i10, view, pp2Var));
                        break;
                    } else {
                        pj4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                hwa.l0 = i3;
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putInt("searchEngineType", hwa.l0);
                edit.apply();
                ((b3c) ((View) obj2)).w(sca.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ ve(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ve(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
