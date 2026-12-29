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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yi(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ule uleVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = uleVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0633  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        bxb O0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        k2d b2;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                pk pkVar = (pk) this.c;
                wle wleVar = (wle) this.d;
                xle xleVar = (xle) this.e;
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
                        if (eVar instanceof ooe) {
                            yle.o();
                            eVar.finishFragment();
                        }
                        if (wleVar != null) {
                            xleVar.u(wleVar.a);
                            yle.s1(false, false);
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
                lr5 lr5Var = (lr5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (df0Var.b >= 0) {
                    if (lr5Var.getFragmentStack() != null && df0Var.b < lr5Var.getFragmentStack().size()) {
                        e eVar3 = (e) lr5Var.getFragmentStack().get(df0Var.b);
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
                            for (int size = lr5Var.getFragmentStack().size() - 2; size > df0Var.b; size--) {
                                ((ActionBarLayout) lr5Var).a0(size);
                            }
                        } else if (lr5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(lr5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = df0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < lr5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) lr5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (lr5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = df0Var.a;
                if (cls == yv1.class) {
                    Bundle bundle = new Bundle();
                    bxb bxbVar = df0Var.c;
                    if (bxbVar != null) {
                        bundle.putLong("chat_id", bxbVar.id);
                    } else {
                        k2d k2dVar = df0Var.d;
                        if (k2dVar != null) {
                            bundle.putLong("user_id", k2dVar.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", df0Var.g);
                    bundle.putInt("dialog_filter_id", df0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = df0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(lt4.g(eVar2, df0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new yv1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", df0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (df0Var.a == xxe.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", df0Var.c.id);
                    eVar2.presentFragment(new xxe(bundle3), true);
                }
                if (df0Var.a == an3.class) {
                    eVar2.presentFragment(new an3(null), true);
                    break;
                }
                break;
            case 2:
                b91 b91Var = (b91) this.b;
                j91 j91Var = (j91) this.c;
                c91 c91Var = (c91) this.d;
                ch9 ch9Var = (ch9) this.e;
                b91Var.f.c(j91Var, (l91) c91Var, ch9Var);
                m8 m8Var = b91Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ta1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (ule) this.e, (dz0) this.f).show();
                break;
            case 4:
                yv1 yv1Var2 = (yv1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                as0 as0Var = (as0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(yv1Var2.getParentActivity(), null);
                Drawable mutate = yv1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                ane.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, yle.A8, yv1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(yv1Var2.getParentActivity(), true, true);
                a8Var.k(fj6.M0(2131743371, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new yi(yv1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new bq1(m8Var2, (byte) 0)};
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
                h2f.R0(yv1Var3.getParentActivity(), yv1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                w61 w61Var = (w61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ubf ubfVar = (ubf) this.d;
                String[] strArr = (String[]) this.e;
                dz0 dz0Var = (dz0) this.f;
                if (w61Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        ubfVar.a(strArr[0]);
                    }
                    dz0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ly2 ly2Var = (ly2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ome omeVar = (ome) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                oy2 oy2Var = ly2Var.a;
                if (oy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = oy2Var.T;
                        if (tL_messages_stickerSet == null) {
                            omeVar.requestLayout();
                            linearLayout.requestLayout();
                            omeVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            my2 my2Var = oy2Var.l;
                            if (my2Var != null) {
                                my2Var.i0(tL_messages_stickerSet.set, TextUtils.join("", oy2Var.o));
                            }
                            oy2Var.d();
                            break;
                        }
                    } else {
                        if (oy2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                oy2Var.l.c2(TextUtils.join("", oy2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean A0 = oy2Var.l.A0();
                                my2 my2Var2 = oy2Var.l;
                                ArrayList arrayList3 = oy2Var.o;
                                if (A0) {
                                    my2Var2.B(TextUtils.join("", arrayList3));
                                } else {
                                    my2Var2.t0(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        oy2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                oi2 oi2Var = (oi2) this.b;
                oi2 oi2Var2 = (oi2) this.c;
                oi2 oi2Var3 = (oi2) this.d;
                mq0 mq0Var = (mq0) this.e;
                dz0 dz0Var2 = (dz0) this.f;
                mq0Var.a(Boolean.valueOf(oi2Var.b()), Boolean.valueOf(oi2Var2.b()), Boolean.valueOf(oi2Var3.b()));
                dz0Var2.dismiss();
                break;
            case 9:
                uo6 uo6Var = (uo6) this.b;
                zy8 zy8Var = (zy8) this.c;
                ebc ebcVar = (ebc) this.d;
                String str5 = (String) this.e;
                o7e o7eVar = (o7e) this.f;
                w61 w61Var2 = uo6Var.b;
                if (!w61Var2.U) {
                    w61Var2.setLoading(true);
                    fn3 fn3Var = new fn3(uo6Var, (byte) 26);
                    ug4.b("LoginBilling, querying done purchases...");
                    ck0.h().p("inapp", new qi(uo6Var, str5, ebcVar, o7eVar, new me5((Object) uo6Var, (Object) zy8Var, (Object) fn3Var, (Object) ebcVar, (byte) 20)));
                    break;
                }
                break;
            case 10:
                dz0 dz0Var3 = (dz0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                l08 l08Var = (l08) this.f;
                h16 I = h16.I(dz0Var3.c, dz0Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (t9f.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new yl7(l08Var, intValue2, (byte) 6));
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
                tg8 tg8Var = (tg8) this.b;
                y73 y73Var = (y73) this.c;
                lmb lmbVar = (lmb) this.d;
                Context context = (Context) this.e;
                rg8 rg8Var = (rg8) this.f;
                sg8 sg8Var = tg8Var.s1;
                ((cmb) tg8Var.u1).g(true);
                tg8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (tg8Var.g1) {
                    xfb S1 = mk7.w1(tg8Var.g2).S1();
                    j = 0;
                    if (S1.Q == 0) {
                        S1.R();
                    }
                    mk7.w1(tg8Var.g2).S1().T();
                    qu3 qu3Var = mk7.w1(tg8Var.g2).S1().w;
                    if (!qu3Var.c && !qu3Var.d) {
                        qu3Var.d = true;
                        mu3 mu3Var = new mu3(qu3Var, b);
                        cn7 c0 = cn7.c0(qu3Var.a);
                        c0.a.b(new lh7((Object) c0, z3, (Object) mu3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!tg8Var.g1) {
                    xfb S12 = mk7.w1(tg8Var.g2).S1();
                    TL_stories.StoryItem storyItem = sg8Var.a;
                    int i3 = S12.a;
                    if (storyItem == null || storyItem.dialogId == t9f.h(i3).e() || ((storyItem.dialogId <= j || (b2 = mk7.w1(i3).b2(Long.valueOf(storyItem.dialogId))) == null || !b2.bot || !b2.bot_can_edit) && (storyItem.dialogId >= j || (O0 = mk7.w1(i3).O0(Long.valueOf(-storyItem.dialogId))) == null || (!O0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = O0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        og8 og8Var = new og8(tg8Var, tg8Var.getContext(), y73Var, y73Var, lmbVar, sg8Var.e, !tg8Var.g1 || ((tg8Var.h1 || tg8Var.u0()) && z), z, context, rg8Var, zArr2);
                        tg8Var.X0 = og8Var;
                        ImageView imageView = tg8Var.a0;
                        int M = nm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        og8Var.a = true;
                        ((m8) og8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                og8 og8Var2 = new og8(tg8Var, tg8Var.getContext(), y73Var, y73Var, lmbVar, sg8Var.e, !tg8Var.g1 || ((tg8Var.h1 || tg8Var.u0()) && z), z, context, rg8Var, zArr2);
                tg8Var.X0 = og8Var2;
                ImageView imageView2 = tg8Var.a0;
                int M2 = nm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                og8Var2.a = true;
                ((m8) og8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                og8 og8Var3 = (og8) this.b;
                y73 y73Var2 = (y73) this.c;
                Context context2 = (Context) this.d;
                lmb lmbVar2 = (lmb) this.e;
                rg8 rg8Var2 = (rg8) this.f;
                tg8 tg8Var2 = og8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -tg8Var2.V0;
                    tg8Var2.V0 = i4;
                    nm.F3(i4, view, null);
                    mob.w(null, 2131744089, new v41(tg8Var2.G0, y73Var2), null);
                    break;
                } else {
                    Activity X = nm.X(context2);
                    if (X != null) {
                        og8Var3.c = true;
                        og8 og8Var4 = tg8Var2.X0;
                        if (og8Var4 != null) {
                            og8Var4.a();
                        }
                        f57 f57Var = new f57(og8Var3, X, lmbVar2, rg8Var2, (byte) 19);
                        lmb lmbVar3 = ((cmb) tg8Var2.u1).d;
                        kmb kmbVar = lmbVar3.D0;
                        if (kmbVar != null) {
                            z3 = kmbVar.release(f57Var);
                            lmbVar3.D0 = null;
                        }
                        if (!z3) {
                            f57Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                og8 og8Var5 = (og8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                lmb lmbVar4 = (lmb) this.e;
                rg8 rg8Var3 = (rg8) this.f;
                tg8 tg8Var3 = og8Var5.x;
                File f = tg8Var3.s1.f();
                if (f == null || !f.exists()) {
                    tg8Var3.P0();
                    break;
                } else {
                    Activity X2 = nm.X(context3);
                    if (X2 != null) {
                        og8Var5.c = true;
                        og8 og8Var6 = tg8Var3.X0;
                        if (og8Var6 != null) {
                            og8Var6.a();
                        }
                        rm7 rm7Var = new rm7(og8Var5, X2, storyItem2, lmbVar4, rg8Var3, (byte) 8);
                        lmb lmbVar5 = ((cmb) tg8Var3.u1).d;
                        kmb kmbVar2 = lmbVar5.D0;
                        if (kmbVar2 != null) {
                            z4 = kmbVar2.release(rm7Var);
                            lmbVar5.D0 = null;
                        }
                        if (!z4) {
                            rm7Var.run();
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
                ule uleVar = (ule) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    qeb.a(tL_messages_stickerSet2, eVar4, uleVar);
                    break;
                } else {
                    ((yv1) eVar4).ya();
                    oy2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                et1 et1Var = (et1) this.b;
                String str6 = (String) this.c;
                x3f x3fVar = (x3f) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    cj6 cj6Var = fj6.D0().B;
                    HashSet k0 = zn9.k0();
                    k0.add(lowerCase);
                    if (k0.size() == 1 && k0.contains(cj6Var.f)) {
                        zn9.n0(null, Boolean.FALSE);
                    } else {
                        zn9.n0(k0, Boolean.FALSE);
                    }
                    x3f.Y = null;
                }
                x3fVar.i();
                x3fVar.T(et1Var.b, true, false);
                v41.b0(et1Var.c).K(R.raw.msg_translate, h2f.A0(nm.X2(et1Var.r[0] ? fj6.a0(null, null, 2131754349, str7) : fj6.a0(null, null, 2131754348, str7))), fj6.M0(2131745018, null), new axe(et1Var, (byte) 8)).j();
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

    public /* synthetic */ yi(AtomicReference atomicReference, df0 df0Var, lr5 lr5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = df0Var;
        this.e = lr5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
