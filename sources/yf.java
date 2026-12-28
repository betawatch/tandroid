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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yf(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mm mmVar;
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
                ((wy7) obj2).setValue(i3);
                ((wf) obj).run();
                break;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                z9b z9bVar = (z9b) obj;
                nk1 nk1Var = yk1Var.J0;
                if (view.isEnabled() && !nk1Var.U && !yk1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (yk1Var.E0 <= currentTime) {
                        if (yk1Var.Q0 >= gj7.w1(i3).r4.G2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            fk1 fk1Var = new fk1(yk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = fk1Var;
                            nk1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new gk1(yk1Var, z9bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            u41.b0(z9bVar).M(yk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), nm.S2(ki6.G((int) gj7.w1(i3).r4.G2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ek1(yk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        yk1Var.S0 = u41.b0(z9bVar).Q(R.raw.timer_3, 36, nm.X2(ki6.a0(null, null, 2131752895, ru0.F0(yk1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                yv1 yv1Var = (yv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (yv1Var.q1 != null && yv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                yv1 yv1Var2 = (yv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (yv1Var2.A5 != null && i3 < arrayList.size()) {
                    yv1Var2.eb(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((s25) obj2).c(new xe(obj, i3, (byte) 24));
                break;
            case 5:
                m52 m52Var = (m52) obj2;
                wie wieVar = (wie) obj;
                g16 I = g16.I(m52Var, wieVar, m52Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, ki6.M0(2131742580, null), new ll7((Object) m52Var, i3, (Object) wieVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, ki6.M0(2131742649, null), new f52(m52Var, b2), false);
                I.s = (short) 0;
                I.d0(0.0f, -nm.M(48.0f));
                I.c0();
                break;
            case 6:
                xh3 xh3Var = (xh3) obj2;
                o4f o4fVar = (o4f) obj;
                if (!xh3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = xh3Var.q2;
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
                    xh3Var.Y0();
                    o4fVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xh3Var.getContext());
                    String M0 = ki6.M0(2131743168, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131743167, null);
                    alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    zeVar.show();
                    break;
                }
            case 7:
                ((zm3) obj2).d4(i3, (g16) obj);
                break;
            case 8:
                mo5 mo5Var = (mo5) obj2;
                mo5Var.n = i3;
                mo5Var.b.f(false, view.getLeft());
                mo5Var.c.f(false, view.getRight());
                ((ql7) obj).a(i3);
                mo5Var.invalidate();
                break;
            case 9:
                ((dq6) obj2).w0(i3, (g16) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                xa9[] xa9VarArr = (xa9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    xa9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                j48 j48Var = (j48) obj2;
                j48Var.a(i3);
                j48Var.b.w().i(i3 - 1, true);
                j48Var.b.s((n21) obj);
                break;
            case 12:
                zf8 zf8Var = (zf8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = zf8Var.F1;
                e eVar = zf8Var.r1;
                int i5 = zf8Var.y1;
                if (i3 < i5 || i3 >= zf8Var.z1) {
                    int i6 = zf8Var.A1;
                    mmVar = (i3 < i6 || i3 >= zf8Var.B1) ? null : (mm) zf8Var.E1.get(i3 - i6);
                } else {
                    mmVar = (mm) arrayList2.get(i3 - i5);
                }
                if (mmVar != null) {
                    if (!zf8Var.C1) {
                        mmVar.d = !mmVar.d;
                        if (i3 >= zf8Var.y1 && i3 < zf8Var.z1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((mm) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            zf8Var.q1.setEnabled(z);
                            zf8Var.z0();
                        }
                        ((yf8) viewGroup).setChecked(mmVar.d);
                        break;
                    } else {
                        int i8 = mmVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{ki6.M0(2131751690, null)}, new zi((Object) zf8Var, (Object) mmVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = mmVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    e21.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                e21.u(eVar.getParentActivity(), "mailto:" + mmVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mmVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                tg4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                loa loaVar = (loa) obj2;
                e eVar2 = (e) obj;
                ji2 ji2Var = loaVar.K;
                ji2Var.a(!ji2Var.a.q, true);
                boolean z3 = ji2Var.a.q;
                u41 b0 = u41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750134;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750133;
                }
                b0.P(i, ki6.M0(i2, null)).j();
                loaVar.d.h = Boolean.valueOf(z3);
                if (loaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(loaVar.M, true);
                    loaVar.M = -1;
                }
                a7e a7eVar = new a7e();
                a7eVar.peer = gj7.w1(i3).n1(loaVar.c);
                a7eVar.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(a7eVar, new eh7(loaVar, eVar2, (byte) 18));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((k1a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                i44 i44Var = (i44) obj;
                v9a v9aVar = ((v8a) obj2).c;
                if (!i44Var.e && !b6f.h(v9aVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new lt8(v9aVar.g1, v9aVar.getContext(), v9aVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        t8a t8aVar = v9aVar.l0;
                        if (i9 >= t8aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((t8aVar.getChildAt(i9) instanceof a9a) && (U = RecyclerView.U((view2 = t8aVar.getChildAt(i9)))) >= 0 && v9aVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        v9aVar.g(num.intValue(), view2);
                    }
                    e24.A0(null, i44Var.b, false, null, null);
                    v9aVar.F0.add(Long.valueOf(i44Var.b.id));
                    v9aVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                ipa ipaVar = (ipa) obj2;
                tub tubVar = (tub) obj;
                uqa uqaVar = ipaVar.f;
                e eVar3 = uqaVar.k1;
                eVar3.finishPreviewFragment();
                tubVar.left = false;
                ipaVar.E(false);
                ipaVar.s(i3);
                if (ipaVar.d.isEmpty()) {
                    uqaVar.T1(true);
                    uqaVar.z();
                }
                eVar3.getNotificationCenter().k(yv7.l3, Long.valueOf(-uqaVar.c1));
                eVar3.getMessagesController().k(tubVar.id, eVar3.getUserConfig().f(), null, eVar3, false, new mda((Object) ipaVar, (Object) tubVar, (byte) 13), null);
                break;
            case 17:
                tta ttaVar = (tta) obj;
                mta mtaVar = ((sta) obj2).a;
                if (!ttaVar.t()) {
                    if (!ttaVar.G0) {
                        c6 c6Var = mtaVar.n0;
                        if (c6Var != null) {
                            c6Var.b(i3);
                            break;
                        }
                    } else {
                        mtaVar.setSearchItem(ttaVar);
                        mtaVar.V(true, true);
                        break;
                    }
                } else {
                    c6 c6Var2 = mtaVar.n0;
                    if (c6Var2 == null || c6Var2.a()) {
                        ttaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                e21.u((Context) obj2, "https://" + gj7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((qb5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                z3f z3fVar = (z3f) obj2;
                z3fVar.e.a(true, true);
                gj7.w1(i3).V1().f(false, (ArrayList) obj, new fs0((Object) z3fVar, i3, (byte) 5));
                break;
            case 21:
                ((tkf) obj).a(Integer.valueOf(i3));
                ((wnf) obj2).setSelected(i3);
                break;
            case 22:
                ((usf) obj2).a(i3, ((tsf) obj).h);
                break;
            case 23:
                v61 v61Var = (v61) obj2;
                dz0 dz0Var = (dz0) obj;
                if (!v61Var.U) {
                    un2 un2Var = cuf.d;
                    if (un2Var != null && ((byte[]) un2Var.f) != null) {
                        v61Var.setLoading(true);
                        h2e h2eVar = new h2e();
                        h2eVar.flags |= 4;
                        h2eVar.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(h2eVar, new lc(r5), new yb5(v61Var, dz0Var, i10, view, un2Var));
                        break;
                    } else {
                        tg4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                fna.k0 = i3;
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putInt("searchEngineType", fna.k0);
                edit.apply();
                ((tfe) ((View) obj2)).w(f4a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ yf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ yf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
