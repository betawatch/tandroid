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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vf(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zm zmVar;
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
                ((c68) obj2).setValue(i3);
                ((tf) obj).run();
                break;
            case 1:
                jm1 jm1Var = (jm1) obj2;
                elb elbVar = (elb) obj;
                yl1 yl1Var = jm1Var.J0;
                if (view.isEnabled() && !yl1Var.U && !jm1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (jm1Var.E0 <= currentTime) {
                        if (jm1Var.Q0 >= kq7.w1(i3).r4.H2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            ql1 ql1Var = new ql1(jm1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = ql1Var;
                            yl1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new rl1(jm1Var, elbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            x51.b0(elbVar).M(jm1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), an.S2(qo6.G((int) kq7.w1(i3).r4.H2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new pl1(jm1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        jm1Var.S0 = x51.b0(elbVar).Q(R.raw.timer_3, 36, an.X2(qo6.a0(null, null, 2131752895, rv0.F0(jm1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                rx1 rx1Var = (rx1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (rx1Var.q1 != null && rx1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                rx1 rx1Var2 = (rx1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (rx1Var2.A5 != null && i3 < arrayList.size()) {
                    rx1Var2.eb(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((t65) obj2).c(new bf(obj, i3, (byte) 24));
                break;
            case 5:
                m72 m72Var = (m72) obj2;
                krd krdVar = (krd) obj;
                y66 I = y66.I(m72Var, krdVar, m72Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, qo6.M0(2131742580, null), new ps7((Object) m72Var, i3, (Object) krdVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, qo6.M0(2131742649, null), new b72(m72Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -an.M(48.0f));
                I.c0();
                break;
            case 6:
                tk3 tk3Var = (tk3) obj2;
                wde wdeVar = (wde) obj;
                if (!tk3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = tk3Var.q2;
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
                    tk3Var.Y0();
                    wdeVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tk3Var.getContext());
                    String M0 = qo6.M0(2131743168, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131743167, null);
                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                    dfVar.show();
                    break;
                }
            case 7:
                ((zp3) obj2).d4(i3, (y66) obj);
                break;
            case 8:
                bu5 bu5Var = (bu5) obj2;
                bu5Var.n = i3;
                bu5Var.b.f(false, view.getLeft());
                bu5Var.c.f(false, view.getRight());
                ((ts7) obj).a(i3);
                bu5Var.invalidate();
                break;
            case 9:
                ((lw6) obj2).w0(i3, (y66) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                yj9[] yj9VarArr = (yj9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    yj9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                dc8 dc8Var = (dc8) obj2;
                dc8Var.a(i3);
                dc8Var.b.w().i(i3 - 1, true);
                dc8Var.b.s((p31) obj);
                break;
            case 12:
                io8 io8Var = (io8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = io8Var.F1;
                e eVar = io8Var.r1;
                int i5 = io8Var.y1;
                if (i3 < i5 || i3 >= io8Var.z1) {
                    int i6 = io8Var.A1;
                    zmVar = (i3 < i6 || i3 >= io8Var.B1) ? null : (zm) io8Var.E1.get(i3 - i6);
                } else {
                    zmVar = (zm) arrayList2.get(i3 - i5);
                }
                if (zmVar != null) {
                    if (!io8Var.C1) {
                        zmVar.d = !zmVar.d;
                        if (i3 >= io8Var.y1 && i3 < io8Var.z1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((zm) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            io8Var.q1.setEnabled(z);
                            io8Var.z0();
                        }
                        ((go8) viewGroup).setChecked(zmVar.d);
                        break;
                    } else {
                        int i8 = zmVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{qo6.M0(2131751690, null)}, new ij((Object) io8Var, (Object) zmVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = zmVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    g31.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                g31.u(eVar.getParentActivity(), "mailto:" + zmVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + zmVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                mk4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                uya uyaVar = (uya) obj2;
                e eVar2 = (e) obj;
                wk2 wk2Var = uyaVar.K;
                wk2Var.a(!wk2Var.a.q, true);
                boolean z3 = wk2Var.a.q;
                x51 b0 = x51.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750134;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750133;
                }
                b0.P(i, qo6.M0(i2, null)).j();
                uyaVar.d.h = Boolean.valueOf(z3);
                if (uyaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(uyaVar.M, true);
                    uyaVar.M = -1;
                }
                cfd cfdVar = new cfd();
                cfdVar.peer = kq7.w1(i3).n1(uyaVar.c);
                cfdVar.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(cfdVar, new pk7(uyaVar, eVar2, (byte) 19));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((aba) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                x74 x74Var = (x74) obj;
                pja pjaVar = ((pia) obj2).c;
                if (!x74Var.e && !mfe.h(pjaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new w19(pjaVar.g1, pjaVar.getContext(), pjaVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        nia niaVar = pjaVar.l0;
                        if (i9 >= niaVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((niaVar.getChildAt(i9) instanceof uia) && (U = RecyclerView.U((view2 = niaVar.getChildAt(i9)))) >= 0 && pjaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        pjaVar.g(num.intValue(), view2);
                    }
                    i54.A0(null, x74Var.b, false, null, null);
                    pjaVar.F0.add(Long.valueOf(x74Var.b.id));
                    pjaVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                f0b f0bVar = (f0b) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                s1b s1bVar = f0bVar.f;
                e eVar3 = s1bVar.k1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                f0bVar.E(false);
                f0bVar.s(i3);
                if (f0bVar.d.isEmpty()) {
                    s1bVar.S1(true);
                    s1bVar.z();
                }
                eVar3.getNotificationCenter().k(e38.l3, Long.valueOf(-s1bVar.c1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new tja((Object) f0bVar, (Object) chat, (byte) 16), null);
                break;
            case 17:
                u4b u4bVar = (u4b) obj;
                n4b n4bVar = ((t4b) obj2).a;
                if (!u4bVar.t()) {
                    if (!u4bVar.G0) {
                        d6 d6Var = n4bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        n4bVar.setSearchItem(u4bVar);
                        n4bVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = n4bVar.n0;
                    if (d6Var2 == null || d6Var2.a()) {
                        u4bVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                g31.u((Context) obj2, "https://" + kq7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((vf5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                hde hdeVar = (hde) obj2;
                hdeVar.e.a(true, true);
                kq7.w1(i3).V1().f(false, (ArrayList) obj, new dt0(hdeVar, i3, (byte) 5));
                break;
            case 21:
                ((gue) obj).a(Integer.valueOf(i3));
                ((jxe) obj2).setSelected(i3);
                break;
            case 22:
                ((j2f) obj2).a(i3, ((i2f) obj).h);
                break;
            case 23:
                z71 z71Var = (z71) obj2;
                d01 d01Var = (d01) obj;
                if (!z71Var.U) {
                    jq2 jq2Var = s3f.d;
                    if (jq2Var != null && ((byte[]) jq2Var.f) != null) {
                        z71Var.setLoading(true);
                        jad jadVar = new jad();
                        jadVar.flags |= 4;
                        jadVar.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(jadVar, new oc(r5), new dg5(z71Var, d01Var, i10, view, jq2Var));
                        break;
                    } else {
                        mk4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                pxa.k0 = i3;
                SharedPreferences.Editor edit = kq7.g1().edit();
                edit.putInt("searchEngineType", pxa.k0);
                edit.apply();
                ((hod) ((View) obj2)).w(zda.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ vf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ vf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
