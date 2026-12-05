// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vh(n8 n8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, hvb hvbVar) {
        this.a = (byte) 14;
        this.c = n8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = hvbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0632  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        TLRPC.Chat M0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User X1;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                qj qjVar = (qj) this.c;
                jvb jvbVar = (jvb) this.d;
                kvb kvbVar = (kvb) this.e;
                qd qdVar = (qd) this.f;
                if (eVar.getParentActivity() != null) {
                    if (qjVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pl.B3(qjVar);
                        break;
                    } else {
                        if (eVar instanceof cyb) {
                            lvb.o();
                            eVar.finishFragment();
                        }
                        if (jvbVar != null) {
                            kvbVar.u(jvbVar.a);
                            lvb.r1(false, false);
                            Utilities.g.b(new ze(qjVar, qdVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            rj.b0(qjVar, qdVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                ce0 ce0Var = (ce0) this.d;
                zo5 zo5Var = (zo5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((n8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ce0Var.b >= 0) {
                    if (zo5Var.getFragmentStack() != null && ce0Var.b < zo5Var.getFragmentStack().size()) {
                        e eVar3 = (e) zo5Var.getFragmentStack().get(ce0Var.b);
                        if (eVar3 instanceof bw1) {
                            bw1 bw1Var = (bw1) eVar3;
                            l2 = Long.valueOf(bw1Var.a());
                            l = Long.valueOf(bw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != ce0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = zo5Var.getFragmentStack().size() - 2; size > ce0Var.b; size--) {
                                ((ActionBarLayout) zo5Var).a0(size);
                            }
                        } else if (zo5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(zo5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ce0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < zo5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) zo5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (zo5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ce0Var.a;
                if (cls == bw1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = ce0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = ce0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", ce0Var.g);
                    bundle.putInt("dialog_filter_id", ce0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = ce0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(tr4.h(eVar2, ce0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new bw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ce0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ce0Var.a == f7c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ce0Var.c.id);
                    eVar2.presentFragment(new f7c(bundle3), true);
                }
                if (ce0Var.a == rl3.class) {
                    eVar2.presentFragment(new rl3(null), true);
                    break;
                }
                break;
            case 2:
                g81 g81Var = (g81) this.b;
                o81 o81Var = (o81) this.c;
                h81 h81Var = (h81) this.d;
                td9 td9Var = (td9) this.e;
                g81Var.f.c(o81Var, (q81) h81Var, td9Var);
                n8 n8Var = g81Var.a;
                if (n8Var != null) {
                    n8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ca1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (hvb) this.e, (ly0) this.f).show();
                break;
            case 4:
                bw1 bw1Var2 = (bw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                cr0 cr0Var = (cr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(bw1Var2.getParentActivity(), null);
                Drawable mutate = bw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                jwb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, lvb.G8, bw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                b8 b8Var = new b8(bw1Var2.getParentActivity(), true, true);
                b8Var.j(ag6.M0(2131743552, null), R.drawable.msg_translate, null);
                b8Var.setOnClickListener(new vh(bw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                n8 n8Var2 = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new mp1(n8Var2, (byte) 0)};
                n8Var2.e = true;
                n8Var2.c = (short) 220;
                n8Var2.setOutsideTouchable(true);
                n8Var2.setClippingEnabled(true);
                n8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                n8Var2.setFocusable(true);
                n8Var2.showAsDropDown(cr0Var, (cr0Var.getWidth() / 2) - pl.M(90.0f), pl.M(-16.0f), 83);
                break;
            case 5:
                bw1 bw1Var3 = (bw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                dbc.M0(bw1Var3.getParentActivity(), bw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                b61 b61Var = (b61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                fkc fkcVar = (fkc) this.d;
                String[] strArr = (String[]) this.e;
                ly0 ly0Var = (ly0) this.f;
                if (b61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        fkcVar.a(strArr[0]);
                    }
                    ly0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ky2 ky2Var = (ky2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                bwb bwbVar = (bwb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                oy2 oy2Var = ky2Var.a;
                if (oy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = oy2Var.T;
                        if (tL_messages_stickerSet == null) {
                            bwbVar.requestLayout();
                            linearLayout.requestLayout();
                            bwbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            my2 my2Var = oy2Var.l;
                            if (my2Var != null) {
                                my2Var.s(tL_messages_stickerSet.set, TextUtils.join("", oy2Var.o));
                            }
                            oy2Var.d();
                            break;
                        }
                    } else {
                        if (oy2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                oy2Var.l.S(TextUtils.join("", oy2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = oy2Var.l.y();
                                my2 my2Var2 = oy2Var.l;
                                ArrayList arrayList3 = oy2Var.o;
                                if (y) {
                                    my2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    my2Var2.w(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        oy2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ii2 ii2Var = (ii2) this.b;
                ii2 ii2Var2 = (ii2) this.c;
                ii2 ii2Var3 = (ii2) this.d;
                op0 op0Var = (op0) this.e;
                ly0 ly0Var2 = (ly0) this.f;
                op0Var.a(Boolean.valueOf(ii2Var.b()), Boolean.valueOf(ii2Var2.b()), Boolean.valueOf(ii2Var3.b()));
                ly0Var2.dismiss();
                break;
            case 9:
                ml6 ml6Var = (ml6) this.b;
                nv8 nv8Var = (nv8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                b61 b61Var2 = ml6Var.b;
                if (!b61Var2.R) {
                    b61Var2.setLoading(true);
                    wl3 wl3Var = new wl3(ml6Var, (byte) 24);
                    ef4.b("LoginBilling, querying done purchases...");
                    bj0.h().p("inapp", new fh(ml6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new ia5(ml6Var, nv8Var, wl3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                ly0 ly0Var3 = (ly0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                yw7 yw7Var = (yw7) this.f;
                ny5 I = ny5.I(ly0Var3.c, ly0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (nic.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new yi7(yw7Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.p0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-pl.M(8.0f), -pl.M(8.0f));
                I.c0();
                break;
            case 11:
                wc8 wc8Var = (wc8) this.b;
                w73 w73Var = (w73) this.c;
                ujb ujbVar = (ujb) this.d;
                Context context = (Context) this.e;
                uc8 uc8Var = (uc8) this.f;
                vc8 vc8Var = wc8Var.I1;
                ((ljb) wc8Var.K1).g(true);
                wc8Var.m1 = null;
                boolean[] zArr2 = {false};
                if (wc8Var.w1) {
                    mdb O1 = kh7.s1(wc8Var.w2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    kh7.s1(wc8Var.w2).O1().T();
                    dt3 dt3Var = kh7.s1(wc8Var.w2).O1().w;
                    if (!dt3Var.c && !dt3Var.d) {
                        dt3Var.d = true;
                        zs3 zs3Var = new zs3(dt3Var, b);
                        ak7 a0 = ak7.a0(dt3Var.a);
                        a0.a.b(new re7((Object) a0, z3, (Object) zs3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!wc8Var.w1) {
                    mdb O12 = kh7.s1(wc8Var.w2).O1();
                    TL_stories.StoryItem storyItem = vc8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == nic.h(i3).e() || ((storyItem.dialogId <= j || (X1 = kh7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = kh7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        rc8 rc8Var = new rc8(wc8Var, wc8Var.getContext(), w73Var, w73Var, ujbVar, vc8Var.e, !wc8Var.w1 || ((wc8Var.x1 || wc8Var.C0()) && z), z, context, uc8Var, zArr2);
                        wc8Var.n1 = rc8Var;
                        ImageView imageView = wc8Var.q0;
                        int M = pl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        rc8Var.a = true;
                        ((n8) rc8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                rc8 rc8Var2 = new rc8(wc8Var, wc8Var.getContext(), w73Var, w73Var, ujbVar, vc8Var.e, !wc8Var.w1 || ((wc8Var.x1 || wc8Var.C0()) && z), z, context, uc8Var, zArr2);
                wc8Var.n1 = rc8Var2;
                ImageView imageView2 = wc8Var.q0;
                int M2 = pl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                rc8Var2.a = true;
                ((n8) rc8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                rc8 rc8Var3 = (rc8) this.b;
                w73 w73Var2 = (w73) this.c;
                Context context2 = (Context) this.d;
                ujb ujbVar2 = (ujb) this.e;
                uc8 uc8Var2 = (uc8) this.f;
                wc8 wc8Var2 = rc8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -wc8Var2.l1;
                    wc8Var2.l1 = i4;
                    pl.C3(i4, view, null);
                    wub.y(null, 2131744268, new c41(wc8Var2.W0, w73Var2), null);
                    break;
                } else {
                    Activity X = pl.X(context2);
                    if (X != null) {
                        rc8Var3.c = true;
                        rc8 rc8Var4 = wc8Var2.n1;
                        if (rc8Var4 != null) {
                            rc8Var4.a();
                        }
                        w27 w27Var = new w27(rc8Var3, X, ujbVar2, uc8Var2, (byte) 18);
                        ujb ujbVar3 = ((ljb) wc8Var2.K1).d;
                        tjb tjbVar = ujbVar3.A0;
                        if (tjbVar != null) {
                            z3 = tjbVar.release(w27Var);
                            ujbVar3.A0 = null;
                        }
                        if (!z3) {
                            w27Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                rc8 rc8Var5 = (rc8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ujb ujbVar4 = (ujb) this.e;
                uc8 uc8Var3 = (uc8) this.f;
                wc8 wc8Var3 = rc8Var5.x;
                File f = wc8Var3.I1.f();
                if (f == null || !f.exists()) {
                    wc8Var3.X0();
                    break;
                } else {
                    Activity X2 = pl.X(context3);
                    if (X2 != null) {
                        rc8Var5.c = true;
                        rc8 rc8Var6 = wc8Var3.n1;
                        if (rc8Var6 != null) {
                            rc8Var6.a();
                        }
                        kv7 kv7Var = new kv7(rc8Var5, X2, storyItem2, ujbVar4, uc8Var3, (byte) 6);
                        ujb ujbVar5 = ((ljb) wc8Var3.K1).d;
                        tjb tjbVar2 = ujbVar5.A0;
                        if (tjbVar2 != null) {
                            z4 = tjbVar2.release(kv7Var);
                            ujbVar5.A0 = null;
                        }
                        if (!z4) {
                            kv7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                n8 n8Var3 = (n8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.e;
                e eVar4 = (e) this.b;
                hvb hvbVar = (hvb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                n8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    ecb.a(tL_messages_stickerSet2, eVar4, hvbVar);
                    break;
                } else {
                    ((bw1) eVar4).na();
                    oy2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                at1 at1Var = (at1) this.b;
                String str6 = (String) this.c;
                ncc nccVar = (ncc) this.d;
                String str7 = (String) this.e;
                n8 n8Var4 = (n8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    xf6 xf6Var = ag6.D0().B;
                    HashSet c0 = vk9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(xf6Var.f)) {
                        vk9.f0(null, Boolean.FALSE);
                    } else {
                        vk9.f0(c0, Boolean.FALSE);
                    }
                    ncc.Q = null;
                }
                nccVar.g();
                nccVar.K(at1Var.b, true, false);
                c41.b0(at1Var.c).K(R.raw.msg_translate, dbc.z0(pl.U2(at1Var.r[0] ? ag6.a0(null, null, 2131754349, str7) : ag6.a0(null, null, 2131754348, str7))), ag6.M0(2131745167, null), new pub(at1Var, (byte) 14)).j();
                n8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ vh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ vh(AtomicReference atomicReference, ce0 ce0Var, zo5 zo5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ce0Var;
        this.e = zo5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
