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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                ((t58) obj2).setValue(i3);
                ((uf) obj).run();
                break;
            case 1:
                nm1 nm1Var = (nm1) obj2;
                mkb mkbVar = (mkb) obj;
                cm1 cm1Var = nm1Var.J0;
                if (view.isEnabled() && !cm1Var.U && !nm1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (nm1Var.E0 <= currentTime) {
                        if (nm1Var.Q0 >= cq7.w1(i3).r4.F2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            ul1 ul1Var = new ul1(nm1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = ul1Var;
                            cm1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new vl1(nm1Var, mkbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            b61.b0(mkbVar).M(nm1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), cn.R2(uo6.G((int) cq7.w1(i3).r4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new tl1(nm1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        nm1Var.S0 = b61.b0(mkbVar).Q(R.raw.timer_3, 36, cn.W2(uo6.a0(null, null, 2131752895, vv0.F0(nm1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                wx1 wx1Var = (wx1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (wx1Var.q1 != null && wx1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                wx1 wx1Var2 = (wx1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (wx1Var2.z5 != null && i3 < arrayList.size()) {
                    wx1Var2.bb(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((w65) obj2).c(new cf(obj, i3, (byte) 24));
                break;
            case 5:
                r72 r72Var = (r72) obj2;
                z6c z6cVar = (z6c) obj;
                d76 I = d76.I(r72Var, z6cVar, r72Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, uo6.M0(2131742580, null), new gs7((Object) r72Var, i3, (Object) z6cVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, uo6.M0(2131742649, null), new g72(r72Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -cn.M(48.0f));
                I.c0();
                break;
            case 6:
                zk3 zk3Var = (zk3) obj2;
                jtc jtcVar = (jtc) obj;
                if (!zk3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = zk3Var.q2;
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
                    zk3Var.Y0();
                    jtcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zk3Var.getContext());
                    String M0 = uo6.M0(2131743168, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131743167, null);
                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    efVar.show();
                    break;
                }
            case 7:
                ((eq3) obj2).d4(i3, (d76) obj);
                break;
            case 8:
                gu5 gu5Var = (gu5) obj2;
                gu5Var.n = i3;
                gu5Var.b.f(false, view.getLeft());
                gu5Var.c.f(false, view.getRight());
                ((js7) obj).a(i3);
                gu5Var.invalidate();
                break;
            case 9:
                ((pw6) obj2).w0(i3, (d76) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                dj9[] dj9VarArr = (dj9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    dj9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                ib8 ib8Var = (ib8) obj2;
                ib8Var.a(i3);
                ib8Var.b.w().i(i3 - 1, true);
                ib8Var.b.s((t31) obj);
                break;
            case 12:
                mn8 mn8Var = (mn8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = mn8Var.F1;
                e eVar = mn8Var.r1;
                int i5 = mn8Var.y1;
                if (i3 < i5 || i3 >= mn8Var.z1) {
                    int i6 = mn8Var.A1;
                    bnVar = (i3 < i6 || i3 >= mn8Var.B1) ? null : (bn) mn8Var.E1.get(i3 - i6);
                } else {
                    bnVar = (bn) arrayList2.get(i3 - i5);
                }
                if (bnVar != null) {
                    if (!mn8Var.C1) {
                        bnVar.d = !bnVar.d;
                        if (i3 >= mn8Var.y1 && i3 < mn8Var.z1) {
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
                            mn8Var.q1.setEnabled(z);
                            mn8Var.z0();
                        }
                        ((kn8) viewGroup).setChecked(bnVar.d);
                        break;
                    } else {
                        int i8 = bnVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{uo6.M0(2131751690, null)}, new jj((Object) mn8Var, (Object) bnVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = bnVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    k31.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                k31.u(eVar.getParentActivity(), "mailto:" + bnVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + bnVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                rk4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                dya dyaVar = (dya) obj2;
                e eVar2 = (e) obj;
                dl2 dl2Var = dyaVar.K;
                dl2Var.a(!dl2Var.a.q, true);
                boolean z3 = dl2Var.a.q;
                b61 b0 = b61.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750134;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750133;
                }
                b0.P(i, uo6.M0(i2, null)).j();
                dyaVar.d.h = Boolean.valueOf(z3);
                if (dyaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(dyaVar.M, true);
                    dyaVar.M = -1;
                }
                TLMethod_payments_toggleChatStarGiftNotifications tLMethod_payments_toggleChatStarGiftNotifications = new TLMethod_payments_toggleChatStarGiftNotifications();
                tLMethod_payments_toggleChatStarGiftNotifications.peer = cq7.w1(i3).n1(dyaVar.c);
                tLMethod_payments_toggleChatStarGiftNotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_toggleChatStarGiftNotifications, new ao7(dyaVar, eVar2, (byte) 18));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((iaa) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                b84 b84Var = (b84) obj;
                xia xiaVar = ((wha) obj2).c;
                if (!b84Var.e && !yuc.h(xiaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new a19(xiaVar.g1, xiaVar.getContext(), xiaVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        uha uhaVar = xiaVar.l0;
                        if (i9 >= uhaVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((uhaVar.getChildAt(i9) instanceof bia) && (U = RecyclerView.U((view2 = uhaVar.getChildAt(i9)))) >= 0 && xiaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        xiaVar.g(num.intValue(), view2);
                    }
                    m54.A0(null, b84Var.b, false, null, null);
                    xiaVar.F0.add(Long.valueOf(b84Var.b.id));
                    xiaVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                nza nzaVar = (nza) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                a1b a1bVar = nzaVar.f;
                e eVar3 = a1bVar.k1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                nzaVar.E(false);
                nzaVar.s(i3);
                if (nzaVar.d.isEmpty()) {
                    a1bVar.S1(true);
                    a1bVar.z();
                }
                eVar3.getNotificationCenter().k(v28.l3, Long.valueOf(-a1bVar.c1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new yka((Object) nzaVar, (Object) chat, (byte) 14), null);
                break;
            case 17:
                c4b c4bVar = (c4b) obj;
                v3b v3bVar = ((b4b) obj2).a;
                if (!c4bVar.t()) {
                    if (!c4bVar.G0) {
                        d6 d6Var = v3bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        v3bVar.setSearchItem(c4bVar);
                        v3bVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = v3bVar.n0;
                    if (d6Var2 == null || d6Var2.a()) {
                        c4bVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                k31.u((Context) obj2, "https://" + cq7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((yf5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                usc uscVar = (usc) obj2;
                uscVar.e.a(true, true);
                cq7.w1(i3).V1().f(false, (ArrayList) obj, new ht0(uscVar, i3, (byte) 5));
                break;
            case 21:
                ((p9d) obj).a(Integer.valueOf(i3));
                ((scd) obj2).setSelected(i3);
                break;
            case 22:
                ((shd) obj2).a(i3, ((rhd) obj).h);
                break;
            case 23:
                d81 d81Var = (d81) obj2;
                h01 h01Var = (h01) obj;
                if (!d81Var.U) {
                    pq2 pq2Var = cjd.d;
                    if (pq2Var != null && ((byte[]) pq2Var.f) != null) {
                        d81Var.setLoading(true);
                        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                        tLMethod_messages_requestUrlAuth.flags |= 4;
                        tLMethod_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc(r5), new hg5(d81Var, h01Var, i10, view, pq2Var));
                        break;
                    } else {
                        rk4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                xwa.k0 = i3;
                SharedPreferences.Editor edit = cq7.g1().edit();
                edit.putInt("searchEngineType", xwa.k0);
                edit.apply();
                ((w3c) ((View) obj2)).w(hda.a().a, true);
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
