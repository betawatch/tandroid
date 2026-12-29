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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                ((c08) obj2).setValue(i3);
                ((wf) obj).run();
                break;
            case 1:
                zk1 zk1Var = (zk1) obj2;
                sbb sbbVar = (sbb) obj;
                ok1 ok1Var = zk1Var.J0;
                if (view.isEnabled() && !ok1Var.U && !zk1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (zk1Var.E0 <= currentTime) {
                        if (zk1Var.Q0 >= mk7.w1(i3).r4.I2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            gk1 gk1Var = new gk1(zk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = gk1Var;
                            ok1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new hk1(zk1Var, sbbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            v41.b0(sbbVar).M(zk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), nm.S2(fj6.G((int) mk7.w1(i3).r4.I2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new fk1(zk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        zk1Var.S0 = v41.b0(sbbVar).Q(R.raw.timer_3, 36, nm.X2(fj6.a0(null, null, 2131752895, ru0.F0(zk1Var.E0 - currentTime)))).j();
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
                ((t25) obj2).c(new xe(obj, i3, (byte) 24));
                break;
            case 5:
                n52 n52Var = (n52) obj2;
                ule uleVar = (ule) obj;
                h16 I = h16.I(n52Var, uleVar, n52Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, fj6.M0(2131742545, null), new qm7((Object) n52Var, i3, (Object) uleVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, fj6.M0(2131742614, null), new g52(n52Var, b2), false);
                I.s = (short) 0;
                I.d0(0.0f, -nm.M(48.0f));
                I.c0();
                break;
            case 6:
                yh3 yh3Var = (yh3) obj2;
                f8f f8fVar = (f8f) obj;
                if (!yh3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = yh3Var.q2;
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
                    yh3Var.Y0();
                    f8fVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh3Var.getContext());
                    String M0 = fj6.M0(2131743134, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131743133, null);
                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    zeVar.show();
                    break;
                }
            case 7:
                ((an3) obj2).d4(i3, (h16) obj);
                break;
            case 8:
                oo5 oo5Var = (oo5) obj2;
                oo5Var.n = i3;
                oo5Var.b.f(false, view.getLeft());
                oo5Var.c.f(false, view.getRight());
                ((vm7) obj).a(i3);
                oo5Var.invalidate();
                break;
            case 9:
                ((yq6) obj2).w0(i3, (h16) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                qc9[] qc9VarArr = (qc9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    qc9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                c68 c68Var = (c68) obj2;
                c68Var.a(i3);
                c68Var.b.w().i(i3 - 1, true);
                c68Var.b.s((o21) obj);
                break;
            case 12:
                rh8 rh8Var = (rh8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = rh8Var.F1;
                e eVar = rh8Var.r1;
                int i5 = rh8Var.y1;
                if (i3 < i5 || i3 >= rh8Var.z1) {
                    int i6 = rh8Var.A1;
                    mmVar = (i3 < i6 || i3 >= rh8Var.B1) ? null : (mm) rh8Var.E1.get(i3 - i6);
                } else {
                    mmVar = (mm) arrayList2.get(i3 - i5);
                }
                if (mmVar != null) {
                    if (!rh8Var.C1) {
                        mmVar.d = !mmVar.d;
                        if (i3 >= rh8Var.y1 && i3 < rh8Var.z1) {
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
                            rh8Var.q1.setEnabled(z);
                            rh8Var.z0();
                        }
                        ((qh8) viewGroup).setChecked(mmVar.d);
                        break;
                    } else {
                        int i8 = mmVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{fj6.M0(2131751690, null)}, new zi((Object) rh8Var, (Object) mmVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = mmVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    f21.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                f21.u(eVar.getParentActivity(), "mailto:" + mmVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mmVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                ug4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                eqa eqaVar = (eqa) obj2;
                e eVar2 = (e) obj;
                ki2 ki2Var = eqaVar.K;
                ki2Var.a(!ki2Var.a.q, true);
                boolean z3 = ki2Var.a.q;
                v41 b0 = v41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750134;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750133;
                }
                b0.P(i, fj6.M0(i2, null)).j();
                eqaVar.d.h = Boolean.valueOf(z3);
                if (eqaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(eqaVar.M, true);
                    eqaVar.M = -1;
                }
                x9e x9eVar = new x9e();
                x9eVar.peer = mk7.w1(i3).n1(eqaVar.c);
                x9eVar.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(x9eVar, new se7(eqaVar, eVar2, (byte) 19));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((d3a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                j44 j44Var = (j44) obj;
                qba qbaVar = ((qaa) obj2).c;
                if (!j44Var.e && !t9f.h(qbaVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new dv8(qbaVar.g1, qbaVar.getContext(), qbaVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        oaa oaaVar = qbaVar.l0;
                        if (i9 >= oaaVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((oaaVar.getChildAt(i9) instanceof vaa) && (U = RecyclerView.U((view2 = oaaVar.getChildAt(i9)))) >= 0 && qbaVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        qbaVar.g(num.intValue(), view2);
                    }
                    f24.A0(null, j44Var.b, false, null, null);
                    qbaVar.F0.add(Long.valueOf(j44Var.b.id));
                    qbaVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                bra braVar = (bra) obj2;
                bxb bxbVar = (bxb) obj;
                nsa nsaVar = braVar.f;
                e eVar3 = nsaVar.k1;
                eVar3.finishPreviewFragment();
                bxbVar.left = false;
                braVar.E(false);
                braVar.s(i3);
                if (braVar.d.isEmpty()) {
                    nsaVar.T1(true);
                    nsaVar.z();
                }
                eVar3.getNotificationCenter().k(ex7.l3, Long.valueOf(-nsaVar.c1));
                eVar3.getMessagesController().k(bxbVar.id, eVar3.getUserConfig().f(), null, eVar3, false, new t8a((Object) braVar, (Object) bxbVar, (byte) 18), null);
                break;
            case 17:
                nva nvaVar = (nva) obj;
                gva gvaVar = ((mva) obj2).a;
                if (!nvaVar.t()) {
                    if (!nvaVar.G0) {
                        c6 c6Var = gvaVar.n0;
                        if (c6Var != null) {
                            c6Var.b(i3);
                            break;
                        }
                    } else {
                        gvaVar.setSearchItem(nvaVar);
                        gvaVar.W(true, true);
                        break;
                    }
                } else {
                    c6 c6Var2 = gvaVar.n0;
                    if (c6Var2 == null || c6Var2.a()) {
                        nvaVar.V(null, null);
                        break;
                    }
                }
                break;
            case 18:
                f21.u((Context) obj2, "https://" + mk7.w1(i3).S2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((sb5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                q7f q7fVar = (q7f) obj2;
                q7fVar.e.a(true, true);
                mk7.w1(i3).V1().f(false, (ArrayList) obj, new fs0((Object) q7fVar, i3, (byte) 5));
                break;
            case 21:
                ((nof) obj).a(Integer.valueOf(i3));
                ((qrf) obj2).setSelected(i3);
                break;
            case 22:
                ((owf) obj2).a(i3, ((nwf) obj).h);
                break;
            case 23:
                w61 w61Var = (w61) obj2;
                dz0 dz0Var = (dz0) obj;
                if (!w61Var.U) {
                    vn2 vn2Var = zxf.d;
                    if (vn2Var != null && ((byte[]) vn2Var.f) != null) {
                        w61Var.setLoading(true);
                        e5e e5eVar = new e5e();
                        e5eVar.flags |= 4;
                        e5eVar.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(e5eVar, new lc(r5), new ac5(w61Var, dz0Var, i10, view, vn2Var));
                        break;
                    } else {
                        ug4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                apa.k0 = i3;
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putInt("searchEngineType", apa.k0);
                edit.apply();
                ((pie) ((View) obj2)).w(a6a.a().a, true);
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
