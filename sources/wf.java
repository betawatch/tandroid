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
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_payments_toggleChatStarGiftNotifications;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wf(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bn bnVar;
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
                ((h68) obj2).setValue(i3);
                ((uf) obj).run();
                break;
            case 1:
                pm1 pm1Var = (pm1) obj2;
                llb llbVar = (llb) obj;
                em1 em1Var = pm1Var.J0;
                if (view.isEnabled() && !em1Var.U && !pm1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (pm1Var.E0 <= currentTime) {
                        if (pm1Var.Q0 >= pq7.v1(i3).r4.F2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            wl1 wl1Var = new wl1(pm1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = wl1Var;
                            em1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new xl1(pm1Var, llbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            d61.b0(llbVar).M(pm1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), cn.R2(xo6.G((int) pq7.v1(i3).r4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new vl1(pm1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        pm1Var.S0 = d61.b0(llbVar).Q(R.raw.timer_3, 36, cn.W2(xo6.a0(null, null, 2131752895, wv0.F0(pm1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                yx1 yx1Var = (yx1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (yx1Var.q1 != null && yx1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                yx1 yx1Var2 = (yx1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (yx1Var2.z5 != null && i3 < arrayList.size()) {
                    yx1Var2.ab(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((z65) obj2).c(new cf(obj, i3, (byte) 24));
                break;
            case 5:
                t72 t72Var = (t72) obj2;
                h8c h8cVar = (h8c) obj;
                g76 I = g76.I(t72Var, h8cVar, t72Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, xo6.M0(2131742577, null), new us7((Object) t72Var, i3, (Object) h8cVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, xo6.M0(2131742646, null), new i72(t72Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -cn.M(48.0f));
                I.c0();
                break;
            case 6:
                bl3 bl3Var = (bl3) obj2;
                suc sucVar = (suc) obj;
                if (!bl3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = bl3Var.q2;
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
                    bl3Var.Y0();
                    sucVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getContext());
                    String M0 = xo6.M0(2131743165, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131743164, null);
                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                    efVar.show();
                    break;
                }
            case 7:
                ((gq3) obj2).d4(i3, (g76) obj);
                break;
            case 8:
                ku5 ku5Var = (ku5) obj2;
                ku5Var.n = i3;
                ku5Var.b.f(false, view.getLeft());
                ku5Var.c.f(false, view.getRight());
                ((xs7) obj).a(i3);
                ku5Var.invalidate();
                break;
            case 9:
                ((sw6) obj2).w0(i3, (g76) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                dk9[] dk9VarArr = (dk9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    dk9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                hc8 hc8Var = (hc8) obj2;
                hc8Var.a(i3);
                hc8Var.b.w().i(i3 - 1, true);
                hc8Var.b.s((v31) obj);
                break;
            case 12:
                mo8 mo8Var = (mo8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = mo8Var.F1;
                e eVar = mo8Var.r1;
                int i5 = mo8Var.y1;
                if (i3 < i5 || i3 >= mo8Var.z1) {
                    int i6 = mo8Var.A1;
                    bnVar = (i3 < i6 || i3 >= mo8Var.B1) ? null : (bn) mo8Var.E1.get(i3 - i6);
                } else {
                    bnVar = (bn) arrayList2.get(i3 - i5);
                }
                if (bnVar != null) {
                    if (!mo8Var.C1) {
                        bnVar.d = !bnVar.d;
                        if (i3 >= mo8Var.y1 && i3 < mo8Var.z1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((bn) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            mo8Var.q1.setEnabled(z);
                            mo8Var.z0();
                        }
                        ((ko8) viewGroup).setChecked(bnVar.d);
                        break;
                    } else {
                        int i8 = bnVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{xo6.M0(2131751690, null)}, new jj((Object) mo8Var, (Object) bnVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = bnVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    m31.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                m31.u(eVar.getParentActivity(), "mailto:" + bnVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + bnVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                tk4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                dza dzaVar = (dza) obj2;
                e eVar2 = (e) obj;
                fl2 fl2Var = dzaVar.K;
                fl2Var.a(!fl2Var.a.q, true);
                boolean z3 = fl2Var.a.q;
                d61 b0 = d61.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750135;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750134;
                }
                b0.P(i, xo6.M0(i2, null)).j();
                dzaVar.d.h = Boolean.valueOf(z3);
                if (dzaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(dzaVar.M, true);
                    dzaVar.M = -1;
                }
                TLMethod_payments_toggleChatStarGiftNotifications tLMethod_payments_toggleChatStarGiftNotifications = new TLMethod_payments_toggleChatStarGiftNotifications();
                tLMethod_payments_toggleChatStarGiftNotifications.peer = pq7.v1(i3).m1(dzaVar.c);
                tLMethod_payments_toggleChatStarGiftNotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_toggleChatStarGiftNotifications, new al7(dzaVar, eVar2, (byte) 19));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((iba) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                d84 d84Var = (d84) obj;
                xja xjaVar = ((xia) obj2).c;
                if (!d84Var.e && !hwc.h(xjaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new z19(xjaVar.g1, xjaVar.getContext(), xjaVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        via viaVar = xjaVar.l0;
                        if (i9 >= viaVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((viaVar.getChildAt(i9) instanceof cja) && (U = RecyclerView.U((view2 = viaVar.getChildAt(i9)))) >= 0 && xjaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        xjaVar.g(num.intValue(), view2);
                    }
                    o54.A0(null, d84Var.b, false, null, null);
                    xjaVar.F0.add(Long.valueOf(d84Var.b.id));
                    xjaVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                n0b n0bVar = (n0b) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                a2b a2bVar = n0bVar.f;
                e eVar3 = a2bVar.k1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                n0bVar.E(false);
                n0bVar.s(i3);
                if (n0bVar.d.isEmpty()) {
                    a2bVar.S1(true);
                    a2bVar.z();
                }
                eVar3.getNotificationCenter().k(j38.l3, Long.valueOf(-a2bVar.c1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new aha((Object) n0bVar, (Object) chat, (byte) 18), null);
                break;
            case 17:
                c5b c5bVar = (c5b) obj;
                v4b v4bVar = ((b5b) obj2).a;
                if (!c5bVar.t()) {
                    if (!c5bVar.G0) {
                        d6 d6Var = v4bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        v4bVar.setSearchItem(c5bVar);
                        v4bVar.U(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = v4bVar.n0;
                    if (d6Var2 == null || d6Var2.a()) {
                        c5bVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                m31.u((Context) obj2, "https://" + pq7.v1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((cg5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                duc ducVar = (duc) obj2;
                ducVar.e.a(true, true);
                pq7.v1(i3).U1().f(false, (ArrayList) obj, new it0(ducVar, i3, (byte) 5));
                break;
            case 21:
                ((x8d) obj).a(Integer.valueOf(i3));
                ((ded) obj2).setSelected(i3);
                break;
            case 22:
                ((cjd) obj2).a(i3, ((bjd) obj).h);
                break;
            case 23:
                f81 f81Var = (f81) obj2;
                i01 i01Var = (i01) obj;
                if (!f81Var.U) {
                    rq2 rq2Var = lkd.d;
                    if (rq2Var != null && ((byte[]) rq2Var.f) != null) {
                        f81Var.setLoading(true);
                        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                        tLMethod_messages_requestUrlAuth.flags |= 4;
                        tLMethod_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc(r5), new lg5(f81Var, i01Var, i10, view, rq2Var));
                        break;
                    } else {
                        tk4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                yxa.k0 = i3;
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putInt("searchEngineType", yxa.k0);
                edit.apply();
                ((c5c) ((View) obj2)).w(hea.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ wf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
