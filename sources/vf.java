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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                ((o58) obj2).setValue(i3);
                ((tf) obj).run();
                break;
            case 1:
                im1 im1Var = (im1) obj2;
                fkb fkbVar = (fkb) obj;
                xl1 xl1Var = im1Var.J0;
                if (view.isEnabled() && !xl1Var.U && !im1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (im1Var.E0 <= currentTime) {
                        if (im1Var.Q0 >= wp7.w1(i3).r4.G2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            pl1 pl1Var = new pl1(im1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = pl1Var;
                            xl1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new ql1(im1Var, fkbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            w51.b0(fkbVar).M(im1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), an.S2(oo6.G((int) wp7.w1(i3).r4.G2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ol1(im1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        im1Var.S0 = w51.b0(fkbVar).Q(R.raw.timer_3, 36, an.X2(oo6.a0(null, null, 2131752895, rv0.F0(im1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                qx1 qx1Var = (qx1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (qx1Var.q1 != null && qx1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                qx1 qx1Var2 = (qx1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (qx1Var2.A5 != null && i3 < arrayList.size()) {
                    qx1Var2.eb(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((s65) obj2).c(new bf(obj, i3, (byte) 24));
                break;
            case 5:
                l72 l72Var = (l72) obj2;
                bqd bqdVar = (bqd) obj;
                w66 I = w66.I(l72Var, bqdVar, l72Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, oo6.M0(2131742580, null), new bs7((Object) l72Var, i3, (Object) bqdVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, oo6.M0(2131742649, null), new a72(l72Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -an.M(48.0f));
                I.c0();
                break;
            case 6:
                sk3 sk3Var = (sk3) obj2;
                kce kceVar = (kce) obj;
                if (!sk3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = sk3Var.q2;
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
                    sk3Var.Y0();
                    kceVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sk3Var.getContext());
                    String M0 = oo6.M0(2131743168, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131743167, null);
                    alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                    dfVar.show();
                    break;
                }
            case 7:
                ((yp3) obj2).d4(i3, (w66) obj);
                break;
            case 8:
                zt5 zt5Var = (zt5) obj2;
                zt5Var.n = i3;
                zt5Var.b.f(false, view.getLeft());
                zt5Var.c.f(false, view.getRight());
                ((fs7) obj).a(i3);
                zt5Var.invalidate();
                break;
            case 9:
                ((jw6) obj2).w0(i3, (w66) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                yi9[] yi9VarArr = (yi9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    yi9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                db8 db8Var = (db8) obj2;
                db8Var.a(i3);
                db8Var.b.w().i(i3 - 1, true);
                db8Var.b.s((o31) obj);
                break;
            case 12:
                in8 in8Var = (in8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = in8Var.F1;
                e eVar = in8Var.r1;
                int i5 = in8Var.y1;
                if (i3 < i5 || i3 >= in8Var.z1) {
                    int i6 = in8Var.A1;
                    zmVar = (i3 < i6 || i3 >= in8Var.B1) ? null : (zm) in8Var.E1.get(i3 - i6);
                } else {
                    zmVar = (zm) arrayList2.get(i3 - i5);
                }
                if (zmVar != null) {
                    if (!in8Var.C1) {
                        zmVar.d = !zmVar.d;
                        if (i3 >= in8Var.y1 && i3 < in8Var.z1) {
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
                            in8Var.q1.setEnabled(z);
                            in8Var.z0();
                        }
                        ((gn8) viewGroup).setChecked(zmVar.d);
                        break;
                    } else {
                        int i8 = zmVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{oo6.M0(2131751690, null)}, new ij((Object) in8Var, (Object) zmVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = zmVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    f31.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                f31.u(eVar.getParentActivity(), "mailto:" + zmVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + zmVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                lk4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                vxa vxaVar = (vxa) obj2;
                e eVar2 = (e) obj;
                vk2 vk2Var = vxaVar.K;
                vk2Var.a(!vk2Var.a.q, true);
                boolean z3 = vk2Var.a.q;
                w51 b0 = w51.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750134;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750133;
                }
                b0.P(i, oo6.M0(i2, null)).j();
                vxaVar.d.h = Boolean.valueOf(z3);
                if (vxaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(vxaVar.M, true);
                    vxaVar.M = -1;
                }
                sdd sddVar = new sdd();
                sddVar.peer = wp7.w1(i3).n1(vxaVar.c);
                sddVar.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(sddVar, new tn7(vxaVar, eVar2, (byte) 18));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((baa) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                w74 w74Var = (w74) obj;
                pia piaVar = ((pha) obj2).c;
                if (!w74Var.e && !aee.h(piaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new w09(piaVar.g1, piaVar.getContext(), piaVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        nha nhaVar = piaVar.l0;
                        if (i9 >= nhaVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((nhaVar.getChildAt(i9) instanceof uha) && (U = RecyclerView.U((view2 = nhaVar.getChildAt(i9)))) >= 0 && piaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        piaVar.g(num.intValue(), view2);
                    }
                    h54.A0(null, w74Var.b, false, null, null);
                    piaVar.F0.add(Long.valueOf(w74Var.b.id));
                    piaVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                gza gzaVar = (gza) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                t0b t0bVar = gzaVar.f;
                e eVar3 = t0bVar.k1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                gzaVar.E(false);
                gzaVar.s(i3);
                if (gzaVar.d.isEmpty()) {
                    t0bVar.S1(true);
                    t0bVar.z();
                }
                eVar3.getNotificationCenter().k(q28.l3, Long.valueOf(-t0bVar.c1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new oma((Object) gzaVar, (Object) chat, (byte) 13), null);
                break;
            case 17:
                v3b v3bVar = (v3b) obj;
                o3b o3bVar = ((u3b) obj2).a;
                if (!v3bVar.t()) {
                    if (!v3bVar.G0) {
                        d6 d6Var = o3bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        o3bVar.setSearchItem(v3bVar);
                        o3bVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = o3bVar.n0;
                    if (d6Var2 == null || d6Var2.a()) {
                        v3bVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                f31.u((Context) obj2, "https://" + wp7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((tf5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                vbe vbeVar = (vbe) obj2;
                vbeVar.e.a(true, true);
                wp7.w1(i3).V1().f(false, (ArrayList) obj, new dt0(vbeVar, i3, (byte) 5));
                break;
            case 21:
                ((sse) obj).a(Integer.valueOf(i3));
                ((vve) obj2).setSelected(i3);
                break;
            case 22:
                ((u0f) obj2).a(i3, ((t0f) obj).h);
                break;
            case 23:
                y71 y71Var = (y71) obj2;
                d01 d01Var = (d01) obj;
                if (!y71Var.U) {
                    iq2 iq2Var = d2f.d;
                    if (iq2Var != null && ((byte[]) iq2Var.f) != null) {
                        y71Var.setLoading(true);
                        z8d z8dVar = new z8d();
                        z8dVar.flags |= 4;
                        z8dVar.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(z8dVar, new oc(r5), new bg5(y71Var, d01Var, i10, view, iq2Var));
                        break;
                    } else {
                        lk4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                pwa.k0 = i3;
                SharedPreferences.Editor edit = wp7.g1().edit();
                edit.putInt("searchEngineType", pwa.k0);
                edit.apply();
                ((ymd) ((View) obj2)).w(ada.a().a, true);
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
