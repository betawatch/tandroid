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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yi(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, wie wieVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = wieVar;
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
        tub O0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        qzc b2;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                pk pkVar = (pk) this.c;
                yie yieVar = (yie) this.d;
                zie zieVar = (zie) this.e;
                ze zeVar = (ze) this.f;
                if (eVar.getParentActivity() != null) {
                    if (pkVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        nm.E3(pkVar);
                        break;
                    } else {
                        if (eVar instanceof ple) {
                            aje.o();
                            eVar.finishFragment();
                        }
                        if (yieVar != null) {
                            zieVar.u(yieVar.a);
                            aje.s1(false, false);
                            Utilities.g.b(new jg(pkVar, zeVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            qk.b0(pkVar, zeVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                df0 df0Var = (df0) this.d;
                jr5 jr5Var = (jr5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (df0Var.b >= 0) {
                    if (jr5Var.getFragmentStack() != null && df0Var.b < jr5Var.getFragmentStack().size()) {
                        e eVar3 = (e) jr5Var.getFragmentStack().get(df0Var.b);
                        if (eVar3 instanceof yv1) {
                            yv1 yv1Var = (yv1) eVar3;
                            l2 = Long.valueOf(yv1Var.a());
                            l = Long.valueOf(yv1Var.b());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != df0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = jr5Var.getFragmentStack().size() - 2; size > df0Var.b; size--) {
                                ((ActionBarLayout) jr5Var).a0(size);
                            }
                        } else if (jr5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(jr5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = df0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < jr5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) jr5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (jr5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = df0Var.a;
                if (cls == yv1.class) {
                    Bundle bundle = new Bundle();
                    tub tubVar = df0Var.c;
                    if (tubVar != null) {
                        bundle.putLong("chat_id", tubVar.id);
                    } else {
                        qzc qzcVar = df0Var.d;
                        if (qzcVar != null) {
                            bundle.putLong("user_id", qzcVar.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", df0Var.g);
                    bundle.putInt("dialog_filter_id", df0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = df0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(kt4.g(eVar2, df0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new yv1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", df0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (df0Var.a == uue.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", df0Var.c.id);
                    eVar2.presentFragment(new uue(bundle3), true);
                }
                if (df0Var.a == zm3.class) {
                    eVar2.presentFragment(new zm3(null), true);
                    break;
                }
                break;
            case 2:
                a91 a91Var = (a91) this.b;
                i91 i91Var = (i91) this.c;
                b91 b91Var = (b91) this.d;
                kf9 kf9Var = (kf9) this.e;
                a91Var.f.c(i91Var, (k91) b91Var, kf9Var);
                m8 m8Var = a91Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new sa1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (wie) this.e, (dz0) this.f).show();
                break;
            case 4:
                yv1 yv1Var2 = (yv1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                as0 as0Var = (as0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(yv1Var2.getParentActivity(), null);
                Drawable mutate = yv1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                cke.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, aje.A8, yv1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(yv1Var2.getParentActivity(), true, true);
                a8Var.k(ki6.M0(2131743405, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new yi(yv1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new vp1(m8Var2, (byte) 0)};
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                m8Var2.setClippingEnabled(true);
                m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var2.setFocusable(true);
                m8Var2.showAsDropDown(as0Var, (as0Var.getWidth() / 2) - nm.M(90.0f), nm.M(-16.0f), 83);
                break;
            case 5:
                yv1 yv1Var3 = (yv1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                yye.N0(yv1Var3.getParentActivity(), yv1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                v61 v61Var = (v61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                d8f d8fVar = (d8f) this.d;
                String[] strArr = (String[]) this.e;
                dz0 dz0Var = (dz0) this.f;
                if (v61Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        d8fVar.a(strArr[0]);
                    }
                    dz0Var.dismiss();
                    break;
                }
                break;
            case 7:
                jy2 jy2Var = (jy2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                qje qjeVar = (qje) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                my2 my2Var = jy2Var.a;
                if (my2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = my2Var.T;
                        if (tL_messages_stickerSet == null) {
                            qjeVar.requestLayout();
                            linearLayout.requestLayout();
                            qjeVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            ky2 ky2Var = my2Var.l;
                            if (ky2Var != null) {
                                ky2Var.j0(tL_messages_stickerSet.set, TextUtils.join("", my2Var.o));
                            }
                            my2Var.d();
                            break;
                        }
                    } else {
                        if (my2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                my2Var.l.c2(TextUtils.join("", my2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean A0 = my2Var.l.A0();
                                ky2 ky2Var2 = my2Var.l;
                                ArrayList arrayList3 = my2Var.o;
                                if (A0) {
                                    ky2Var2.B(TextUtils.join("", arrayList3));
                                } else {
                                    ky2Var2.u0(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        my2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ni2 ni2Var = (ni2) this.b;
                ni2 ni2Var2 = (ni2) this.c;
                ni2 ni2Var3 = (ni2) this.d;
                mq0 mq0Var = (mq0) this.e;
                dz0 dz0Var2 = (dz0) this.f;
                mq0Var.a(Boolean.valueOf(ni2Var.b()), Boolean.valueOf(ni2Var2.b()), Boolean.valueOf(ni2Var3.b()));
                dz0Var2.dismiss();
                break;
            case 9:
                zn6 zn6Var = (zn6) this.b;
                ix8 ix8Var = (ix8) this.c;
                n8c n8cVar = (n8c) this.d;
                String str5 = (String) this.e;
                r4e r4eVar = (r4e) this.f;
                v61 v61Var2 = zn6Var.b;
                if (!v61Var2.U) {
                    v61Var2.setLoading(true);
                    en3 en3Var = new en3(zn6Var, (byte) 26);
                    tg4.b("LoginBilling, querying done purchases...");
                    ck0.h().p("inapp", new qi(zn6Var, str5, n8cVar, r4eVar, new ke5((Object) zn6Var, (Object) ix8Var, (Object) en3Var, (Object) n8cVar, (byte) 19)));
                    break;
                }
                break;
            case 10:
                dz0 dz0Var3 = (dz0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                fz7 fz7Var = (fz7) this.f;
                g16 I = g16.I(dz0Var3.c, dz0Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (b6f.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new sk7(fz7Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-nm.M(8.0f), -nm.M(8.0f));
                I.c0();
                break;
            case 11:
                bf8 bf8Var = (bf8) this.b;
                x73 x73Var = (x73) this.c;
                qkb qkbVar = (qkb) this.d;
                Context context = (Context) this.e;
                ze8 ze8Var = (ze8) this.f;
                af8 af8Var = bf8Var.s1;
                ((hkb) bf8Var.u1).g(true);
                bf8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (bf8Var.g1) {
                    deb S1 = gj7.w1(bf8Var.g2).S1();
                    j = 0;
                    if (S1.Q == 0) {
                        S1.R();
                    }
                    gj7.w1(bf8Var.g2).S1().T();
                    pu3 pu3Var = gj7.w1(bf8Var.g2).S1().w;
                    if (!pu3Var.c && !pu3Var.d) {
                        pu3Var.d = true;
                        lu3 lu3Var = new lu3(pu3Var, b);
                        xl7 b0 = xl7.b0(pu3Var.a);
                        b0.a.b(new eg7((Object) b0, z3, (Object) lu3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!bf8Var.g1) {
                    deb S12 = gj7.w1(bf8Var.g2).S1();
                    TL_stories.StoryItem storyItem = af8Var.a;
                    int i3 = S12.a;
                    if (storyItem == null || storyItem.dialogId == b6f.h(i3).e() || ((storyItem.dialogId <= j || (b2 = gj7.w1(i3).b2(Long.valueOf(storyItem.dialogId))) == null || !b2.bot || !b2.bot_can_edit) && (storyItem.dialogId >= j || (O0 = gj7.w1(i3).O0(Long.valueOf(-storyItem.dialogId))) == null || (!O0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = O0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        we8 we8Var = new we8(bf8Var, bf8Var.getContext(), x73Var, x73Var, qkbVar, af8Var.e, !bf8Var.g1 || ((bf8Var.h1 || bf8Var.u0()) && z), z, context, ze8Var, zArr2);
                        bf8Var.X0 = we8Var;
                        ImageView imageView = bf8Var.a0;
                        int M = nm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        we8Var.a = true;
                        ((m8) we8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                we8 we8Var2 = new we8(bf8Var, bf8Var.getContext(), x73Var, x73Var, qkbVar, af8Var.e, !bf8Var.g1 || ((bf8Var.h1 || bf8Var.u0()) && z), z, context, ze8Var, zArr2);
                bf8Var.X0 = we8Var2;
                ImageView imageView2 = bf8Var.a0;
                int M2 = nm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                we8Var2.a = true;
                ((m8) we8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                we8 we8Var3 = (we8) this.b;
                x73 x73Var2 = (x73) this.c;
                Context context2 = (Context) this.d;
                qkb qkbVar2 = (qkb) this.e;
                ze8 ze8Var2 = (ze8) this.f;
                bf8 bf8Var2 = we8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -bf8Var2.V0;
                    bf8Var2.V0 = i4;
                    nm.F3(i4, view, null);
                    emb.w(null, 2131744123, new u41(bf8Var2.G0, x73Var2), null);
                    break;
                } else {
                    Activity X = nm.X(context2);
                    if (X != null) {
                        we8Var3.c = true;
                        we8 we8Var4 = bf8Var2.X0;
                        if (we8Var4 != null) {
                            we8Var4.a();
                        }
                        t47 t47Var = new t47(we8Var3, X, qkbVar2, ze8Var2, (byte) 18);
                        qkb qkbVar3 = ((hkb) bf8Var2.u1).d;
                        pkb pkbVar = qkbVar3.D0;
                        if (pkbVar != null) {
                            z3 = pkbVar.release(t47Var);
                            qkbVar3.D0 = null;
                        }
                        if (!z3) {
                            t47Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                we8 we8Var5 = (we8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                qkb qkbVar4 = (qkb) this.e;
                ze8 ze8Var3 = (ze8) this.f;
                bf8 bf8Var3 = we8Var5.x;
                File f = bf8Var3.s1.f();
                if (f == null || !f.exists()) {
                    bf8Var3.P0();
                    break;
                } else {
                    Activity X2 = nm.X(context3);
                    if (X2 != null) {
                        we8Var5.c = true;
                        we8 we8Var6 = bf8Var3.X0;
                        if (we8Var6 != null) {
                            we8Var6.a();
                        }
                        ml7 ml7Var = new ml7(we8Var5, X2, storyItem2, qkbVar4, ze8Var3, (byte) 8);
                        qkb qkbVar5 = ((hkb) bf8Var3.u1).d;
                        pkb pkbVar2 = qkbVar5.D0;
                        if (pkbVar2 != null) {
                            z4 = pkbVar2.release(ml7Var);
                            qkbVar5.D0 = null;
                        }
                        if (!z4) {
                            ml7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                m8 m8Var3 = (m8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.e;
                e eVar4 = (e) this.b;
                wie wieVar = (wie) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    xcb.a(tL_messages_stickerSet2, eVar4, wieVar);
                    break;
                } else {
                    ((yv1) eVar4).ya();
                    my2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                ct1 ct1Var = (ct1) this.b;
                String str6 = (String) this.c;
                i0f i0fVar = (i0f) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    hi6 hi6Var = ki6.D0().B;
                    HashSet k0 = gm9.k0();
                    k0.add(lowerCase);
                    if (k0.size() == 1 && k0.contains(hi6Var.f)) {
                        gm9.n0(null, Boolean.FALSE);
                    } else {
                        gm9.n0(k0, Boolean.FALSE);
                    }
                    i0f.U = null;
                }
                i0fVar.g();
                i0fVar.L(ct1Var.b, true, false);
                u41.b0(ct1Var.c).K(R.raw.msg_translate, yye.A0(nm.X2(ct1Var.r[0] ? ki6.a0(null, null, 2131754349, str7) : ki6.a0(null, null, 2131754348, str7))), ki6.M0(2131745051, null), new dwe(ct1Var, (byte) 4)).j();
                m8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ yi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ yi(AtomicReference atomicReference, df0 df0Var, jr5 jr5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = df0Var;
        this.e = jr5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
