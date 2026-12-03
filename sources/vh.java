// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vh(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, stb stbVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = stbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x0647  */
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
                utb utbVar = (utb) this.d;
                vtb vtbVar = (vtb) this.e;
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
                        if (eVar instanceof mwb) {
                            wtb.o();
                            eVar.finishFragment();
                        }
                        if (utbVar != null) {
                            vtbVar.u(utbVar.a);
                            wtb.r1(false, false);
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
                so5 so5Var = (so5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ce0Var.b >= 0) {
                    if (so5Var.getFragmentStack() != null && ce0Var.b < so5Var.getFragmentStack().size()) {
                        e eVar3 = (e) so5Var.getFragmentStack().get(ce0Var.b);
                        if (eVar3 instanceof cw1) {
                            cw1 cw1Var = (cw1) eVar3;
                            l2 = Long.valueOf(cw1Var.a());
                            l = Long.valueOf(cw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != ce0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = so5Var.getFragmentStack().size() - 2; size > ce0Var.b; size--) {
                                ((ActionBarLayout) so5Var).a0(size);
                            }
                        } else if (so5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(so5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ce0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < so5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) so5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (so5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ce0Var.a;
                if (cls == cw1.class) {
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
                        eVar2.presentFragment(lr4.h(eVar2, ce0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new cw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ce0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ce0Var.a == r5c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ce0Var.c.id);
                    eVar2.presentFragment(new r5c(bundle3), true);
                }
                if (ce0Var.a == sl3.class) {
                    eVar2.presentFragment(new sl3(null), true);
                    break;
                }
                break;
            case 2:
                g81 g81Var = (g81) this.b;
                o81 o81Var = (o81) this.c;
                h81 h81Var = (h81) this.d;
                mc9 mc9Var = (mc9) this.e;
                g81Var.f.c(o81Var, (q81) h81Var, mc9Var);
                m8 m8Var = g81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ca1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (stb) this.e, (ly0) this.f).show();
                break;
            case 4:
                cw1 cw1Var2 = (cw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                cr0 cr0Var = (cr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(cw1Var2.getParentActivity(), null);
                Drawable mutate = cw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                uub.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, wtb.G8, cw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(cw1Var2.getParentActivity(), true, true);
                a8Var.j(qf6.M0(2131743595, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new vh(cw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new np1(m8Var2, (byte) 0)};
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                m8Var2.setClippingEnabled(true);
                m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var2.setFocusable(true);
                m8Var2.showAsDropDown(cr0Var, (cr0Var.getWidth() / 2) - pl.M(90.0f), pl.M(-16.0f), 83);
                break;
            case 5:
                cw1 cw1Var3 = (cw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                p9c.L0(cw1Var3.getParentActivity(), cw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                b61 b61Var = (b61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qic qicVar = (qic) this.d;
                String[] strArr = (String[]) this.e;
                ly0 ly0Var = (ly0) this.f;
                if (b61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        qicVar.a(strArr[0]);
                    }
                    ly0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ly2 ly2Var = (ly2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                mub mubVar = (mub) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                py2 py2Var = ly2Var.a;
                if (py2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = py2Var.T;
                        if (tL_messages_stickerSet == null) {
                            mubVar.requestLayout();
                            linearLayout.requestLayout();
                            mubVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            ny2 ny2Var = py2Var.l;
                            if (ny2Var != null) {
                                ny2Var.s(tL_messages_stickerSet.set, TextUtils.join("", py2Var.o));
                            }
                            py2Var.d();
                            break;
                        }
                    } else {
                        if (py2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                py2Var.l.S(TextUtils.join("", py2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = py2Var.l.y();
                                ny2 ny2Var2 = py2Var.l;
                                ArrayList arrayList3 = py2Var.o;
                                if (y) {
                                    ny2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    ny2Var2.v(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        py2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ji2 ji2Var = (ji2) this.b;
                ji2 ji2Var2 = (ji2) this.c;
                ji2 ji2Var3 = (ji2) this.d;
                op0 op0Var = (op0) this.e;
                ly0 ly0Var2 = (ly0) this.f;
                op0Var.a(Boolean.valueOf(ji2Var.b()), Boolean.valueOf(ji2Var2.b()), Boolean.valueOf(ji2Var3.b()));
                ly0Var2.dismiss();
                break;
            case 9:
                bl6 bl6Var = (bl6) this.b;
                gu8 gu8Var = (gu8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                b61 b61Var2 = bl6Var.b;
                if (!b61Var2.R) {
                    b61Var2.setLoading(true);
                    xl3 xl3Var = new xl3(bl6Var, (byte) 24);
                    ve4.b("LoginBilling, querying done purchases...");
                    bj0.h().p("inapp", new fh(bl6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new aa5(bl6Var, gu8Var, xl3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                ly0 ly0Var3 = (ly0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                pv7 pv7Var = (pv7) this.f;
                dy5 I = dy5.I(ly0Var3.c, ly0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (ygc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new oi7((Object) pv7Var, intValue2, (byte) 4));
                    }
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-pl.M(8.0f), -pl.M(8.0f));
                I.c0();
                break;
            case 11:
                ob8 ob8Var = (ob8) this.b;
                x73 x73Var = (x73) this.c;
                hib hibVar = (hib) this.d;
                Context context = (Context) this.e;
                mb8 mb8Var = (mb8) this.f;
                nb8 nb8Var = ob8Var.I1;
                ((yhb) ob8Var.K1).g(true);
                ob8Var.m1 = null;
                boolean[] zArr2 = {false};
                if (ob8Var.w1) {
                    xbb O1 = ah7.s1(ob8Var.w2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    ah7.s1(ob8Var.w2).O1().T();
                    ct3 ct3Var = ah7.s1(ob8Var.w2).O1().w;
                    if (!ct3Var.c && !ct3Var.d) {
                        ct3Var.d = true;
                        ys3 ys3Var = new ys3(ct3Var, b);
                        pj7 a0 = pj7.a0(ct3Var.a);
                        a0.a.b(new ie7((Object) a0, z3, (Object) ys3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!ob8Var.w1) {
                    xbb O12 = ah7.s1(ob8Var.w2).O1();
                    TL_stories.StoryItem storyItem = nb8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == ygc.h(i3).e() || ((storyItem.dialogId <= j || (X1 = ah7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = ah7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        ib8 ib8Var = new ib8(ob8Var, ob8Var.getContext(), x73Var, x73Var, hibVar, nb8Var.e, !ob8Var.w1 || ((ob8Var.x1 || ob8Var.C0()) && z), z, context, mb8Var, zArr2);
                        ob8Var.n1 = ib8Var;
                        ImageView imageView = ob8Var.q0;
                        int M = pl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        ib8Var.a = true;
                        ((m8) ib8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                ib8 ib8Var2 = new ib8(ob8Var, ob8Var.getContext(), x73Var, x73Var, hibVar, nb8Var.e, !ob8Var.w1 || ((ob8Var.x1 || ob8Var.C0()) && z), z, context, mb8Var, zArr2);
                ob8Var.n1 = ib8Var2;
                ImageView imageView2 = ob8Var.q0;
                int M2 = pl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                ib8Var2.a = true;
                ((m8) ib8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                ib8 ib8Var3 = (ib8) this.b;
                x73 x73Var2 = (x73) this.c;
                Context context2 = (Context) this.d;
                hib hibVar2 = (hib) this.e;
                mb8 mb8Var2 = (mb8) this.f;
                ob8 ob8Var2 = ib8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -ob8Var2.l1;
                    ob8Var2.l1 = i4;
                    pl.C3(i4, view, null);
                    zzb.x(null, 2131744311, new c41(ob8Var2.W0, x73Var2), null);
                    break;
                } else {
                    Activity X = pl.X(context2);
                    if (X != null) {
                        ib8Var3.c = true;
                        ib8 ib8Var4 = ob8Var2.n1;
                        if (ib8Var4 != null) {
                            ib8Var4.a();
                        }
                        m27 m27Var = new m27(ib8Var3, X, hibVar2, mb8Var2, (byte) 18);
                        hib hibVar3 = ((yhb) ob8Var2.K1).d;
                        gib gibVar = hibVar3.A0;
                        if (gibVar != null) {
                            z3 = gibVar.release(m27Var);
                            hibVar3.A0 = null;
                        }
                        if (!z3) {
                            m27Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                ib8 ib8Var5 = (ib8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                hib hibVar4 = (hib) this.e;
                mb8 mb8Var3 = (mb8) this.f;
                ob8 ob8Var3 = ib8Var5.x;
                File f = ob8Var3.I1.f();
                if (f == null || !f.exists()) {
                    ob8Var3.X0();
                    break;
                } else {
                    Activity X2 = pl.X(context3);
                    if (X2 != null) {
                        ib8Var5.c = true;
                        ib8 ib8Var6 = ob8Var3.n1;
                        if (ib8Var6 != null) {
                            ib8Var6.a();
                        }
                        zt7 zt7Var = new zt7(ib8Var5, X2, storyItem2, hibVar4, mb8Var3, (byte) 6);
                        hib hibVar5 = ((yhb) ob8Var3.K1).d;
                        gib gibVar2 = hibVar5.A0;
                        if (gibVar2 != null) {
                            z4 = gibVar2.release(zt7Var);
                            hibVar5.A0 = null;
                        }
                        if (!z4) {
                            zt7Var.run();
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
                stb stbVar = (stb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    sab.a(tL_messages_stickerSet2, eVar4, stbVar);
                    break;
                } else {
                    ((cw1) eVar4).na();
                    py2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                bt1 bt1Var = (bt1) this.b;
                String str6 = (String) this.c;
                zac zacVar = (zac) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    nf6 nf6Var = qf6.D0().B;
                    HashSet c0 = pj9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(nf6Var.f)) {
                        pj9.f0(null, Boolean.FALSE);
                    } else {
                        pj9.f0(c0, Boolean.FALSE);
                    }
                    zac.P = null;
                }
                zacVar.f();
                zacVar.J(bt1Var.b, true, false);
                SpannableStringBuilder U2 = pl.U2(bt1Var.r[0] ? qf6.a0(null, null, 2131754349, str7) : qf6.a0(null, null, 2131754348, str7));
                String[] strArr2 = p9c.N1;
                if (U2.length() <= 0) {
                    U2 = null;
                } else {
                    U2.replace(0, 1, (CharSequence) U2.toString().substring(0, 1).toUpperCase());
                }
                c41.b0(bt1Var.c).K(R.raw.msg_translate, U2, qf6.M0(2131745208, null), new byb(bt1Var, (byte) 9)).j();
                m8Var4.d(true);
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

    public /* synthetic */ vh(AtomicReference atomicReference, ce0 ce0Var, so5 so5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ce0Var;
        this.e = so5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
