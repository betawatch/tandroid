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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zd(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fl flVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int S;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        byte b3 = 1;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pu7) obj2).setValue(i3);
                ((wd) obj).run();
                break;
            case 1:
                wj1 wj1Var = (wj1) obj2;
                w6b w6bVar = (w6b) obj;
                lj1 lj1Var = wj1Var.G0;
                if (view.isEnabled() && !lj1Var.R && !wj1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (wj1Var.B0 <= currentTime) {
                        if (wj1Var.N0 >= fg7.s1(i3).l4.z2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            dj1 dj1Var = new dj1(wj1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.a0 = (byte) 1;
                            twoStepVerificationActivity.c0 = dj1Var;
                            lj1Var.setLoading(true);
                            twoStepVerificationActivity.x0(new ej1(wj1Var, w6bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            p31.b0(w6bVar).M(wj1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), gl.O2(ue6.G((int) fg7.s1(i3).l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new cj1(wj1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        wj1Var.P0 = p31.b0(w6bVar).Q(R.raw.timer_3, 36, gl.T2(ue6.a0(null, null, 2131752925, mt0.x0(wj1Var.B0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                ov1 ov1Var = (ov1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (ov1Var.m1 != null && ov1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                ov1 ov1Var2 = (ov1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (ov1Var2.v5 != null && i3 < arrayList.size()) {
                    ov1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((ny4) obj2).c(new yd(obj, i3, (byte) 23));
                break;
            case 5:
                c52 c52Var = (c52) obj2;
                atb atbVar = (atb) obj;
                hx5 I = hx5.I(c52Var, atbVar, c52Var.O);
                I.b0 = true;
                I.b(R.drawable.msg_addbot, ue6.M0(2131742778, null), new li7((Object) c52Var, i3, (Object) atbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, ue6.M0(2131742846, null), new r42(c52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -gl.M(48.0f));
                I.c0();
                break;
            case 6:
                sf3 sf3Var = (sf3) obj2;
                qec qecVar = (qec) obj;
                if (!sf3Var.T0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = sf3Var.n2;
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
                    sf3Var.X0();
                    qecVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sf3Var.getContext());
                    String M0 = ue6.M0(2131743364, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131743363, null);
                    alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                    hdVar.show();
                    break;
                }
            case 7:
                ((yk3) obj2).V3(i3, (hx5) obj);
                break;
            case 8:
                zk5 zk5Var = (zk5) obj2;
                zk5Var.n = i3;
                zk5Var.b.e(false, view.getLeft());
                zk5Var.c.e(false, view.getRight());
                ((oi7) obj).a(i3);
                zk5Var.invalidate();
                break;
            case 9:
                ((lm6) obj2).o0(i3, (hx5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                b79[] b79VarArr = (b79[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    b79VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                yz7 yz7Var = (yz7) obj2;
                yz7Var.a(i3);
                yz7Var.b.w().i(i3 - 1, true);
                yz7Var.b.s((h11) obj);
                break;
            case 12:
                bc8 bc8Var = (bc8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = bc8Var.C1;
                e eVar = bc8Var.o1;
                int i5 = bc8Var.v1;
                if (i3 < i5 || i3 >= bc8Var.w1) {
                    int i6 = bc8Var.x1;
                    flVar = (i3 < i6 || i3 >= bc8Var.y1) ? null : (fl) bc8Var.B1.get(i3 - i6);
                } else {
                    flVar = (fl) arrayList2.get(i3 - i5);
                }
                if (flVar != null) {
                    if (!bc8Var.z1) {
                        flVar.d = !flVar.d;
                        if (i3 >= bc8Var.v1 && i3 < bc8Var.w1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((fl) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            bc8Var.n1.setEnabled(z);
                            bc8Var.y0();
                        }
                        ((zb8) viewGroup).setChecked(flVar.d);
                        break;
                    } else {
                        int i8 = flVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{ue6.M0(2131751724, null)}, new nh((Object) bc8Var, (Object) flVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = flVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    y01.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                y01.u(eVar.getParentActivity(), "mailto:" + flVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + flVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                zd4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                cla claVar = (cla) obj2;
                e eVar2 = (e) obj;
                qh2 qh2Var = claVar.G;
                qh2Var.a(!qh2Var.a.q, true);
                boolean z3 = qh2Var.a.q;
                p31 b0 = p31.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750207;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750206;
                }
                b0.P(i, ue6.M0(i2, null)).j();
                claVar.d.h = Boolean.valueOf(z3);
                if (claVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(claVar.I, true);
                    claVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = fg7.s1(i3).j1(claVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new bp7(claVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((ay9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                k24 k24Var = (k24) obj;
                i6a i6aVar = ((h5a) obj2).c;
                if (!k24Var.e && !dgc.h(i6aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new op8(i6aVar.d1, i6aVar.getContext(), i6aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        f5a f5aVar = i6aVar.i0;
                        if (i9 >= f5aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((f5aVar.getChildAt(i9) instanceof m5a) && (S = RecyclerView.S((view2 = f5aVar.getChildAt(i9)))) >= 0 && i6aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        i6aVar.h(num.intValue(), view2);
                    }
                    tz3.z0(null, k24Var.b, false, null, null);
                    i6aVar.C0.add(Long.valueOf(k24Var.b.id));
                    i6aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                qma qmaVar = (qma) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                foa foaVar = qmaVar.f;
                e eVar3 = foaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                qmaVar.E(false);
                qmaVar.s(i3);
                if (qmaVar.d.isEmpty()) {
                    foaVar.N1(true);
                    foaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-foaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new vba((Object) qmaVar, (Object) chat, (byte) 11), null);
                break;
            case 17:
                sqa sqaVar = (sqa) obj;
                lqa lqaVar = ((rqa) obj2).a;
                if (!sqaVar.t()) {
                    if (!sqaVar.D0) {
                        d6 d6Var = lqaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        lqaVar.setSearchItem(sqaVar);
                        lqaVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = lqaVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        sqaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                y01.u((Context) obj2, "https://" + fg7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((u65) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                cec cecVar = (cec) obj2;
                cecVar.e.a(true, true);
                fg7.s1(i3).R1().f(false, (ArrayList) obj, new uq0(cecVar, i3, (byte) 5));
                break;
            case 21:
                ((lm9) obj).a(Integer.valueOf(i3));
                ((yvc) obj2).setSelected(i3);
                break;
            case 22:
                ((v0d) obj2).a(i3, ((u0d) obj).h);
                break;
            case 23:
                o51 o51Var = (o51) obj2;
                yx0 yx0Var = (yx0) obj;
                if (!o51Var.R) {
                    dn2 dn2Var = c2d.d;
                    if (dn2Var != null && ((byte[]) dn2Var.f) != null) {
                        o51Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new hc(r5), new d75(o51Var, yx0Var, i10, view, dn2Var));
                        break;
                    } else {
                        zd4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                wja.m0 = i3;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putInt("searchEngineType", wja.m0);
                edit.apply();
                ((xpb) ((View) obj2)).w(w0a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ zd(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ zd(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
