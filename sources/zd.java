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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                ((ou7) obj2).setValue(i3);
                ((wd) obj).run();
                break;
            case 1:
                wj1 wj1Var = (wj1) obj2;
                v6b v6bVar = (v6b) obj;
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
                            twoStepVerificationActivity.w0(new ej1(wj1Var, v6bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            p31.b0(v6bVar).M(wj1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), gl.O2(ve6.G((int) fg7.s1(i3).l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new cj1(wj1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        wj1Var.P0 = p31.b0(v6bVar).Q(R.raw.timer_3, 36, gl.T2(ve6.a0(null, null, 2131752925, mt0.w0(wj1Var.B0 - currentTime)))).j();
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
                    ov1Var2.Sa(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((oy4) obj2).c(new yd(obj, i3, (byte) 23));
                break;
            case 5:
                c52 c52Var = (c52) obj2;
                ysb ysbVar = (ysb) obj;
                ix5 I = ix5.I(c52Var, ysbVar, c52Var.O);
                I.b0 = true;
                I.b(R.drawable.msg_addbot, ve6.M0(2131742780, null), new mi7((Object) c52Var, i3, (Object) ysbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, ve6.M0(2131742848, null), new r42(c52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -gl.M(48.0f));
                I.c0();
                break;
            case 6:
                sf3 sf3Var = (sf3) obj2;
                oec oecVar = (oec) obj;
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
                    oecVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sf3Var.getContext());
                    String M0 = ve6.M0(2131743366, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ve6.M0(2131743365, null);
                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                    hdVar.show();
                    break;
                }
            case 7:
                ((yk3) obj2).U3(i3, (ix5) obj);
                break;
            case 8:
                al5 al5Var = (al5) obj2;
                al5Var.n = i3;
                al5Var.b.e(false, view.getLeft());
                al5Var.c.e(false, view.getRight());
                ((pi7) obj).a(i3);
                al5Var.invalidate();
                break;
            case 9:
                ((mm6) obj2).n0(i3, (ix5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                z69[] z69VarArr = (z69[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    z69VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                xz7 xz7Var = (xz7) obj2;
                xz7Var.a(i3);
                xz7Var.b.w().i(i3 - 1, true);
                xz7Var.b.s((h11) obj);
                break;
            case 12:
                ac8 ac8Var = (ac8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = ac8Var.C1;
                e eVar = ac8Var.o1;
                int i5 = ac8Var.v1;
                if (i3 < i5 || i3 >= ac8Var.w1) {
                    int i6 = ac8Var.x1;
                    flVar = (i3 < i6 || i3 >= ac8Var.y1) ? null : (fl) ac8Var.B1.get(i3 - i6);
                } else {
                    flVar = (fl) arrayList2.get(i3 - i5);
                }
                if (flVar != null) {
                    if (!ac8Var.z1) {
                        flVar.d = !flVar.d;
                        if (i3 >= ac8Var.v1 && i3 < ac8Var.w1) {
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
                            ac8Var.n1.setEnabled(z);
                            ac8Var.y0();
                        }
                        ((yb8) viewGroup).setChecked(flVar.d);
                        break;
                    } else {
                        int i8 = flVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{ve6.M0(2131751724, null)}, new nh((Object) ac8Var, (Object) flVar, (byte) 8));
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
                                ae4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                bla blaVar = (bla) obj2;
                e eVar2 = (e) obj;
                qh2 qh2Var = blaVar.G;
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
                b0.P(i, ve6.M0(i2, null)).j();
                blaVar.d.h = Boolean.valueOf(z3);
                if (blaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(blaVar.I, true);
                    blaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = fg7.s1(i3).j1(blaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new bp7(blaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((zx9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                l24 l24Var = (l24) obj;
                h6a h6aVar = ((g5a) obj2).c;
                if (!l24Var.e && !bgc.h(h6aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new np8(h6aVar.d1, h6aVar.getContext(), h6aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        e5a e5aVar = h6aVar.i0;
                        if (i9 >= e5aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((e5aVar.getChildAt(i9) instanceof l5a) && (S = RecyclerView.S((view2 = e5aVar.getChildAt(i9)))) >= 0 && h6aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        h6aVar.h(num.intValue(), view2);
                    }
                    uz3.z0(null, l24Var.b, false, null, null);
                    h6aVar.C0.add(Long.valueOf(l24Var.b.id));
                    h6aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                qma qmaVar = (qma) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                eoa eoaVar = qmaVar.f;
                e eVar3 = eoaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                qmaVar.E(false);
                qmaVar.s(i3);
                if (qmaVar.d.isEmpty()) {
                    eoaVar.N1(true);
                    eoaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-eoaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new bca((Object) qmaVar, (Object) chat, (byte) 10), null);
                break;
            case 17:
                rqa rqaVar = (rqa) obj;
                kqa kqaVar = ((qqa) obj2).a;
                if (!rqaVar.t()) {
                    if (!rqaVar.D0) {
                        d6 d6Var = kqaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        kqaVar.setSearchItem(rqaVar);
                        kqaVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = kqaVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        rqaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                y01.u((Context) obj2, "https://" + fg7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((v65) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                aec aecVar = (aec) obj2;
                aecVar.e.a(true, true);
                fg7.s1(i3).R1().f(false, (ArrayList) obj, new uq0(aecVar, i3, (byte) 5));
                break;
            case 21:
                ((km9) obj).a(Integer.valueOf(i3));
                ((xvc) obj2).setSelected(i3);
                break;
            case 22:
                ((u0d) obj2).a(i3, ((t0d) obj).h);
                break;
            case 23:
                o51 o51Var = (o51) obj2;
                yx0 yx0Var = (yx0) obj;
                if (!o51Var.R) {
                    dn2 dn2Var = b2d.d;
                    if (dn2Var != null && ((byte[]) dn2Var.f) != null) {
                        o51Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new hc(r5), new e75(o51Var, yx0Var, i10, view, dn2Var));
                        break;
                    } else {
                        ae4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                vja.m0 = i3;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putInt("searchEngineType", vja.m0);
                edit.apply();
                ((vpb) ((View) obj2)).w(u0a.a().a, true);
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
