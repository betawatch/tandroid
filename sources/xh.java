// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xh(u90 u90Var, Context context, int i, z6c z6cVar, t90 t90Var) {
        this.a = (byte) 3;
        this.c = u90Var;
        this.d = context;
        this.e = z6cVar;
        this.b = t90Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        float f2;
        byte b = 22;
        final byte b2 = 2;
        Object[] objArr = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                ok okVar = (ok) this.c;
                pk pkVar = (pk) this.d;
                nb9 nb9Var = (nb9) this.e;
                wvd wvdVar = (wvd) this.b;
                nb9Var.a.v0(okVar.getValue() + 1, (pkVar.getValue() + 1) * 60, nb9Var.b);
                ((h01) wvdVar.b).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                lk lkVar = (lk) this.d;
                cl clVar = (cl) this.e;
                wvd wvdVar2 = (wvd) this.b;
                clVar.B(iArr[lkVar.getValue()], 0, true);
                ((h01) wvdVar2.b).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                rk rkVar = (rk) this.d;
                cl clVar2 = (cl) this.e;
                wvd wvdVar3 = (wvd) this.b;
                clVar2.B(iArr2[rkVar.getValue()] * 60, 0, true);
                ((h01) wvdVar3.b).z0.run();
                break;
            case 3:
                u90 u90Var = (u90) this.c;
                Context context = (Context) this.d;
                z6c z6cVar = (z6c) this.e;
                t90 t90Var = (t90) this.b;
                u90Var.m();
                el.k(context, z6cVar, new l0(t90Var, (byte) 28));
                break;
            case 4:
                lr0 lr0Var = (lr0) this.c;
                wx1 wx1Var = (wx1) this.d;
                qh7 qh7Var = (qh7) this.e;
                String str = (String) this.b;
                wx1Var.ga(qh7Var, false, false);
                k31.t(lr0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, cq7.w1(yuc.w0).r4.P2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                iw0 iw0Var = (iw0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                d81 d81Var = (d81) this.b;
                strArr[0] = iw0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    hw0 hw0Var = (hw0) obj;
                    hw0Var.b.a(TextUtils.equals(hw0Var.a, strArr[0]), true);
                }
                d81Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                cx0 cx0Var = (cx0) this.d;
                String[] strArr2 = (String[]) this.e;
                h01 h01Var = (h01) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    cx0Var.a(strArr2[0]);
                }
                h01Var.dismiss();
                break;
            case 7:
                h01 h01Var2 = (h01) this.c;
                z6c z6cVar2 = (z6c) this.d;
                ImageView imageView = (ImageView) this.e;
                rv rvVar = (rv) this.b;
                d76 I = d76.I(h01Var2.c, z6cVar2, imageView);
                I.b(R.drawable.menu_link_revoke, uo6.M0(2131749119, null), rvVar, false);
                I.q0 = true;
                I.d0(0.0f, -cn.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ri7 ri7Var = (ri7) this.e;
                qj7 qj7Var = (qj7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((qh7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                ri7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    qj7Var.d((qh7) arrayList2.get(0));
                }
                qj7Var.n(!chatActivityEnterView.F8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                lh7 lh7Var = (lh7) this.d;
                qh7 qh7Var2 = (qh7) this.e;
                qj7 qj7Var2 = (qj7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (lh7Var != null) {
                    ArrayList arrayList3 = lh7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((qh7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    lh7Var.a();
                } else {
                    qh7Var2.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                qj7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                break;
            case 10:
                y42 y42Var = (y42) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                z6c z6cVar3 = (z6c) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    eib.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new cj2((Object) y42Var, (Object) c8Var, (byte) 10), z6cVar3);
                    break;
                }
                break;
            case 11:
                final ni6 ni6Var = (ni6) this.c;
                h01 h01Var3 = (h01) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = ni6Var.M;
                FrameLayout frameLayout = ni6Var.n;
                ImageView imageView2 = ni6Var.d;
                if (ni6Var.s == null) {
                    if (h01Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        d76 K = d76.K(eVar, imageView2);
                        boolean z = !ni6Var.y && ni6Var.K;
                        String M0 = uo6.M0(2131751258, null);
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        K.l(R.drawable.msg_edit, M0, new Runnable() { // from class: ii6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr2;
                                ni6 ni6Var2 = ni6Var;
                                switch (b4) {
                                    case 0:
                                        ni6Var2.r.a();
                                        break;
                                    case 1:
                                        ni6Var2.g();
                                        break;
                                    default:
                                        ni6Var2.d();
                                        break;
                                }
                            }
                        }, z);
                        K.b(R.drawable.msg_qrcode, uo6.M0(2131750352, null), new Runnable() { // from class: ii6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                ni6 ni6Var2 = ni6Var;
                                switch (b4) {
                                    case 0:
                                        ni6Var2.r.a();
                                        break;
                                    case 1:
                                        ni6Var2.g();
                                        break;
                                    default:
                                        ni6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ii6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                ni6 ni6Var2 = ni6Var;
                                switch (b4) {
                                    case 0:
                                        ni6Var2.r.a();
                                        break;
                                    case 1:
                                        ni6Var2.g();
                                        break;
                                    default:
                                        ni6Var2.d();
                                        break;
                                }
                            }
                        }, uo6.M0(2131745584, null), !ni6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -cn.M(8.0f), cn.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!ni6Var.y && ni6Var.K) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(uo6.M0(2131751258, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, eff.o(-1, 48));
                            c8Var2.setOnClickListener(new fi6(ni6Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(uo6.M0(2131750352, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, eff.o(-1, 48));
                        c8Var3.setOnClickListener(new fi6(ni6Var, (byte) 1));
                        if (!ni6Var.J) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(uo6.M0(2131745584, null), R.drawable.msg_delete, null);
                            int i5 = d7c.j7;
                            c8Var4.d(d7c.v0(null, i5, false), d7c.v0(null, i5, false));
                            c8Var4.setOnClickListener(new fi6(ni6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, eff.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = h01Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : h01Var3.c;
                        if (overlayContainerView != null) {
                            ni6.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            cb1 cb1Var = new cb1(ni6Var, context3, overlayContainerView, (byte) 11);
                            jb jbVar = new jb(cb1Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(cb1Var, eff.c(-1.0f, -1));
                            cb1Var.setAlpha(0.0f);
                            cb1Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            ni6Var.s = o8Var;
                            o8Var.setOnDismissListener(new rm4(ni6Var, cb1Var, overlayContainerView, jbVar, (byte) 1));
                            ni6Var.s.setOutsideTouchable(true);
                            ni6Var.s.setFocusable(true);
                            ni6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            ni6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            ni6Var.s.setInputMethodMode(2);
                            ni6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new gi6(ni6Var, (byte) 0));
                            if (cn.S1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            ni6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - cn.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                ku6 ku6Var = (ku6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                d76 K2 = d76.K(ku6Var.w, ku6Var.a);
                K2.b(R.drawable.msg_help, uo6.M0(2131745035, null), new ti5((Object) ku6Var, str2, (Serializable) str3, (Object) str4, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                zna znaVar = (zna) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    znaVar.run();
                    break;
                }
                break;
            case 14:
                em8 em8Var = (em8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                nvb nvbVar = (nvb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                jm8 jm8Var = em8Var.x;
                em8 em8Var2 = jm8Var.X0;
                if (em8Var2 != null) {
                    em8Var2.a();
                }
                storyItem.dialogId = jm8Var.f1;
                storyItem.messageId = storyItem.id;
                qh7 qh7Var3 = new qh7(jm8Var.g2, storyItem);
                qh7Var3.s0(false);
                nvbVar.L(new dm8(chat.id, qh7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                iv1 iv1Var = (iv1) this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g3(emojiStatus, user, iv1Var);
                break;
            case 16:
                sa9 sa9Var = (sa9) this.c;
                qfb qfbVar = (qfb) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                uwc uwcVar = (uwc) this.b;
                ArrayList i6 = qfbVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        savedStarGift = null;
                        i = -1;
                    } else if (((TL_stars.SavedStarGift) i6.get(i7)).gift.id == sa9Var.k1) {
                        savedStarGift = (TL_stars.SavedStarGift) i6.get(i7);
                        i = i7;
                    } else {
                        i7++;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i6.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = qfbVar.l;
                    arrayList4.removeAll(i6);
                    if (qfbVar.e && !qfbVar.c) {
                        Collections.sort(arrayList4, new zea((byte) 12));
                    }
                    arrayList4.addAll(0, i6);
                    v28.f(qfbVar.a).k(v28.M3, Long.valueOf(qfbVar.b), qfbVar);
                    qfbVar.q();
                    sa9Var.dismiss();
                    ((b61) uwcVar.run()).I(R.raw.ic_pin, uo6.a0(null, null, 2131749908, ndb.s1(savedStarGift2.gift)), uo6.a0(null, null, 2131749909, ndb.s1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 17:
                eq5 eq5Var = (eq5) this.c;
                x0 x0Var = (x0) this.d;
                d76 J = d76.J(eq5Var.c, (z6c) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(cn.M(12.0f), cn.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                ((VideoAds) this.c).lambda$show$7((d76) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 19:
                Activity activity = (Activity) this.c;
                z6c z6cVar4 = (z6c) this.d;
                l9d l9dVar = (l9d) this.e;
                h01 h01Var4 = (h01) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar4, activity);
                alertDialog$Builder.a.V = uo6.M0(2131742581, null);
                alertDialog$Builder.a.X = uo6.M0(2131742582, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new jfd(l9dVar, h01Var4, b3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 20:
                d81 d81Var2 = (d81) this.c;
                cxc cxcVar = (cxc) this.d;
                h01 h01Var5 = (h01) this.e;
                z6c z6cVar5 = (z6c) this.b;
                d81Var2.setLoading(true);
                cxcVar.a(new nbd(d81Var2, h01Var5, z6cVar5, b3));
                break;
            case 21:
                tfd tfdVar = (tfd) this.c;
                z6c z6cVar6 = (z6c) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                z6c z6cVar7 = tfdVar.a;
                if (!TextUtils.isEmpty(tfdVar.s) && tfdVar.r != null) {
                    ef[] efVarArr = new ef[1];
                    LinearLayout linearLayout = new LinearLayout(tfdVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                    TLRPC.User user2 = tfdVar.r;
                    if (user2 != null) {
                        String l = lvc.l(user2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(tfdVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        yg0 yg0Var = new yg0(tfdVar.getContext());
                        yg0Var.setRoundRadius(cn.M(15.0f));
                        le0 le0Var = new le0((z6c) null);
                        le0Var.q(tfdVar.r);
                        yg0Var.g(tfdVar.r, le0Var);
                        linearLayout2.addView(yg0Var, eff.r(30, 30, 16));
                        TextView textView = new TextView(tfdVar.getContext());
                        int i8 = d7c.A6;
                        f8c.X(textView, i8, z6cVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(uo6.a0(null, null, 2131742310, l));
                        textView.setTypeface(cn.o());
                        textView.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        linearLayout2.addView(textView, eff.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, eff.r(-1, -2, 55));
                        tj6 tj6Var = new tj6(tfdVar.getContext(), null);
                        f8c.X(tj6Var, i8, z6cVar6);
                        f8c.G(tj6Var, d7c.Rc, z6cVar6);
                        tj6Var.setTextSize(1, 16.0f);
                        tj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        tj6Var.setText(cn.R2(uo6.a0(null, null, 2131742643, lvc.r(tfdVar.r)), -1, 0, new l9d(efVarArr, runnable, (byte) 22), null));
                        linearLayout.addView(tj6Var, eff.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(tfdVar.getContext());
                    frameLayout2.setPadding(cn.M(f2), 0, cn.M(f2), 0);
                    TextView textView2 = new TextView(tfdVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    f8c.X(textView2, d7c.A6, z6cVar6);
                    textView2.setText(hfd.h0(tfdVar.s));
                    textView2.setPadding(cn.M(10.0f), cn.M(12.0f), cn.M(10.0f), cn.M(12.0f));
                    textView2.setTypeface(cn.r1("fonts/rmono.ttf"));
                    int i9 = d7c.U6;
                    int u0 = d7c.u0(i9, z6cVar7);
                    int u02 = d7c.u0(i9, z6cVar7);
                    int i10 = d7c.c6;
                    k3a X = d7c.X(u0, d7c.s(u02, d7c.u0(i10, z6cVar7)), 10, 10);
                    b8c M = f8c.M(i9);
                    b8c p = f8c.p(i9, i10);
                    textView2.setBackground(X);
                    f8c.j(textView2, X, M, p, z6cVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, eff.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, eff.t(-1, -2, 55, 0, 14, 0, 0));
                    slf.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new o75(tfdVar, efVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, z6cVar6, tfdVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                    efVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                d81 d81Var3 = (d81) this.c;
                gfd gfdVar = (gfd) this.d;
                az7 az7Var = (az7) this.e;
                z6c z6cVar8 = (z6c) this.b;
                if (!d81Var3.U) {
                    d81Var3.setLoading(true);
                    gfdVar.a(new z08(d81Var3, az7Var, z6cVar8, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xh(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
