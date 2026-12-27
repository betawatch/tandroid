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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wh(s90 s90Var, Context context, int i, bqd bqdVar, r90 r90Var) {
        this.a = (byte) 3;
        this.c = s90Var;
        this.d = context;
        this.e = bqdVar;
        this.b = r90Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        int i = -1;
        final byte b = 2;
        char c = 1;
        char c2 = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                nk nkVar = (nk) this.c;
                ok okVar = (ok) this.d;
                jb9 jb9Var = (jb9) this.e;
                xef xefVar = (xef) this.b;
                jb9Var.a.v0(nkVar.getValue() + 1, (okVar.getValue() + 1) * 60, jb9Var.b);
                ((d01) xefVar.b).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                kk kkVar = (kk) this.d;
                bl blVar = (bl) this.e;
                xef xefVar2 = (xef) this.b;
                blVar.D(iArr[kkVar.getValue()], 0, true);
                ((d01) xefVar2.b).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                qk qkVar = (qk) this.d;
                bl blVar2 = (bl) this.e;
                xef xefVar3 = (xef) this.b;
                blVar2.D(iArr2[qkVar.getValue()] * 60, 0, true);
                ((d01) xefVar3.b).z0.run();
                break;
            case 3:
                s90 s90Var = (s90) this.c;
                Context context = (Context) this.d;
                bqd bqdVar = (bqd) this.e;
                r90 r90Var = (r90) this.b;
                s90Var.m();
                dl.k(context, bqdVar, new l0(r90Var, (byte) 28));
                break;
            case 4:
                hr0 hr0Var = (hr0) this.c;
                qx1 qx1Var = (qx1) this.d;
                hh7 hh7Var = (hh7) this.e;
                String str = (String) this.b;
                qx1Var.ja(hh7Var, false, false);
                f31.t(hr0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, wp7.w1(aee.w0).r4.Q2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                ew0 ew0Var = (ew0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                y71 y71Var = (y71) this.b;
                strArr[0] = ew0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dw0 dw0Var = (dw0) obj;
                    dw0Var.b.a(TextUtils.equals(dw0Var.a, strArr[0]), true);
                }
                y71Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                yw0 yw0Var = (yw0) this.d;
                String[] strArr2 = (String[]) this.e;
                d01 d01Var = (d01) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    yw0Var.a(strArr2[0]);
                }
                d01Var.dismiss();
                break;
            case 7:
                d01 d01Var2 = (d01) this.c;
                bqd bqdVar2 = (bqd) this.d;
                ImageView imageView = (ImageView) this.e;
                pv pvVar = (pv) this.b;
                w66 I = w66.I(d01Var2.c, bqdVar2, imageView);
                I.b(R.drawable.menu_link_revoke, oo6.M0(2131749119, null), pvVar, false);
                I.q0 = true;
                I.d0(0.0f, -an.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ii7 ii7Var = (ii7) this.e;
                hj7 hj7Var = (hj7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((hh7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                ii7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    hj7Var.d((hh7) arrayList2.get(0));
                }
                hj7Var.n(!chatActivityEnterView.F8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                ch7 ch7Var = (ch7) this.d;
                hh7 hh7Var2 = (hh7) this.e;
                hj7 hj7Var2 = (hj7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (ch7Var != null) {
                    ArrayList arrayList3 = ch7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((hh7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    ch7Var.a();
                } else {
                    hh7Var2.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                hj7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                break;
            case 10:
                s42 s42Var = (s42) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                bqd bqdVar3 = (bqd) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    xhb.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new ui2((Object) s42Var, (Object) c8Var, (byte) 10), bqdVar3);
                    break;
                }
                break;
            case 11:
                final hi6 hi6Var = (hi6) this.c;
                d01 d01Var3 = (d01) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = hi6Var.M;
                FrameLayout frameLayout = hi6Var.n;
                ImageView imageView2 = hi6Var.d;
                if (hi6Var.s == null) {
                    if (d01Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        w66 K = w66.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, oo6.M0(2131751258, null), new Runnable() { // from class: ci6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                hi6 hi6Var2 = hi6Var;
                                switch (b3) {
                                    case 0:
                                        hi6Var2.r.a();
                                        break;
                                    case 1:
                                        hi6Var2.g();
                                        break;
                                    default:
                                        hi6Var2.d();
                                        break;
                                }
                            }
                        }, !hi6Var.y && hi6Var.K);
                        String M0 = oo6.M0(2131750352, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: ci6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                hi6 hi6Var2 = hi6Var;
                                switch (b3) {
                                    case 0:
                                        hi6Var2.r.a();
                                        break;
                                    case 1:
                                        hi6Var2.g();
                                        break;
                                    default:
                                        hi6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ci6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                hi6 hi6Var2 = hi6Var;
                                switch (b3) {
                                    case 0:
                                        hi6Var2.r.a();
                                        break;
                                    case 1:
                                        hi6Var2.g();
                                        break;
                                    default:
                                        hi6Var2.d();
                                        break;
                                }
                            }
                        }, oo6.M0(2131745584, null), !hi6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -an.M(8.0f), an.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!hi6Var.y && hi6Var.K) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(oo6.M0(2131751258, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, hyg.o(-1, 48));
                            c8Var2.setOnClickListener(new zh6(hi6Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(oo6.M0(2131750352, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, hyg.o(-1, 48));
                        c8Var3.setOnClickListener(new zh6(hi6Var, (byte) 1));
                        if (!hi6Var.J) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(oo6.M0(2131745584, null), R.drawable.msg_delete, null);
                            int i5 = fqd.j7;
                            c8Var4.d(fqd.v0(null, i5, false), fqd.v0(null, i5, false));
                            c8Var4.setOnClickListener(new zh6(hi6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, hyg.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = d01Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : d01Var3.c;
                        if (overlayContainerView != null) {
                            hi6.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            xa1 xa1Var = new xa1(hi6Var, context3, overlayContainerView, (byte) 11);
                            jb jbVar = new jb(xa1Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(xa1Var, hyg.c(-1.0f, -1));
                            xa1Var.setAlpha(0.0f);
                            xa1Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            hi6Var.s = o8Var;
                            o8Var.setOnDismissListener(new lm4(hi6Var, xa1Var, overlayContainerView, jbVar, (byte) 1));
                            hi6Var.s.setOutsideTouchable(true);
                            hi6Var.s.setFocusable(true);
                            hi6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            hi6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            hi6Var.s.setInputMethodMode(2);
                            hi6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ai6(hi6Var, (byte) 0));
                            if (an.S1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            hi6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - an.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                fu6 fu6Var = (fu6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                w66 K2 = w66.K(fu6Var.w, fu6Var.a);
                K2.b(R.drawable.msg_help, oo6.M0(2131745035, null), new mi5((Object) fu6Var, str2, (Serializable) str3, (Object) str4, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                sna snaVar = (sna) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    snaVar.run();
                    break;
                }
                break;
            case 14:
                am8 am8Var = (am8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                gvb gvbVar = (gvb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                fm8 fm8Var = am8Var.x;
                am8 am8Var2 = fm8Var.X0;
                if (am8Var2 != null) {
                    am8Var2.a();
                }
                storyItem.dialogId = fm8Var.f1;
                storyItem.messageId = storyItem.id;
                hh7 hh7Var3 = new hh7(fm8Var.g2, storyItem);
                hh7Var3.s0(false);
                gvbVar.L(new zl8(chat.id, hh7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                cv1 cv1Var = (cv1) this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g3(emojiStatus, user, cv1Var);
                break;
            case 16:
                oa9 oa9Var = (oa9) this.c;
                kfb kfbVar = (kfb) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                wfe wfeVar = (wfe) this.b;
                ArrayList i6 = kfbVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        savedStarGift = null;
                    } else if (((TL_stars.SavedStarGift) i6.get(i7)).gift.id == oa9Var.k1) {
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
                    ArrayList arrayList4 = kfbVar.l;
                    arrayList4.removeAll(i6);
                    if (kfbVar.e && !kfbVar.c) {
                        Collections.sort(arrayList4, new sea((byte) 12));
                    }
                    arrayList4.addAll(0, i6);
                    q28.f(kfbVar.a).k(q28.M3, Long.valueOf(kfbVar.b), kfbVar);
                    kfbVar.q();
                    oa9Var.dismiss();
                    ((w51) wfeVar.run()).I(R.raw.ic_pin, oo6.a0(null, null, 2131749908, hdb.s1(savedStarGift2.gift)), oo6.a0(null, null, 2131749909, hdb.s1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 17:
                xp5 xp5Var = (xp5) this.c;
                x0 x0Var = (x0) this.d;
                w66 J = w66.J(xp5Var.c, (bqd) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(an.M(12.0f), an.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                ((VideoAds) this.c).lambda$show$7((w66) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 19:
                Activity activity = (Activity) this.c;
                bqd bqdVar4 = (bqd) this.d;
                pse pseVar = (pse) this.e;
                d01 d01Var4 = (d01) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar4, activity);
                alertDialog$Builder.a.V = oo6.M0(2131742581, null);
                alertDialog$Builder.a.X = oo6.M0(2131742582, null);
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new tpe(pseVar, d01Var4, (byte) 2));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 20:
                y71 y71Var2 = (y71) this.c;
                ege egeVar = (ege) this.d;
                d01 d01Var5 = (d01) this.e;
                bqd bqdVar5 = (bqd) this.b;
                y71Var2.setLoading(true);
                egeVar.a(new que(y71Var2, d01Var5, bqdVar5, c2 == true ? 1 : 0));
                break;
            case 21:
                vye vyeVar = (vye) this.c;
                bqd bqdVar6 = (bqd) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                bqd bqdVar7 = vyeVar.a;
                if (!TextUtils.isEmpty(vyeVar.s) && vyeVar.r != null) {
                    df[] dfVarArr = new df[1];
                    LinearLayout linearLayout = new LinearLayout(vyeVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                    TLRPC.User user2 = vyeVar.r;
                    if (user2 != null) {
                        String l = nee.l(user2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(vyeVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        vg0 vg0Var = new vg0(vyeVar.getContext());
                        vg0Var.setRoundRadius(an.M(15.0f));
                        je0 je0Var = new je0((bqd) null);
                        je0Var.q(vyeVar.r);
                        vg0Var.g(vyeVar.r, je0Var);
                        linearLayout2.addView(vg0Var, hyg.r(30, 30, 16));
                        TextView textView = new TextView(vyeVar.getContext());
                        int i8 = fqd.A6;
                        hrd.X(textView, i8, bqdVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(oo6.a0(null, null, 2131742310, l));
                        textView.setTypeface(an.o());
                        textView.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        linearLayout2.addView(textView, hyg.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, hyg.r(-1, -2, 55));
                        nj6 nj6Var = new nj6(vyeVar.getContext(), null);
                        hrd.X(nj6Var, i8, bqdVar6);
                        hrd.G(nj6Var, fqd.Rc, bqdVar6);
                        nj6Var.setTextSize(1, 16.0f);
                        nj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        nj6Var.setText(an.S2(oo6.a0(null, null, 2131742643, nee.r(vyeVar.r)), -1, 0, new pse(dfVarArr, runnable, (byte) 21), null));
                        linearLayout.addView(nj6Var, hyg.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(vyeVar.getContext());
                    frameLayout2.setPadding(an.M(f2), 0, an.M(f2), 0);
                    TextView textView2 = new TextView(vyeVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    hrd.X(textView2, fqd.A6, bqdVar6);
                    textView2.setText(kye.i0(vyeVar.s));
                    textView2.setPadding(an.M(10.0f), an.M(12.0f), an.M(10.0f), an.M(12.0f));
                    textView2.setTypeface(an.r1("fonts/rmono.ttf"));
                    int i9 = fqd.U6;
                    int u0 = fqd.u0(i9, bqdVar7);
                    int u02 = fqd.u0(i9, bqdVar7);
                    int i10 = fqd.c6;
                    f3a X = fqd.X(u0, fqd.s(u02, fqd.u0(i10, bqdVar7)), 10, 10);
                    drd M = hrd.M(i9);
                    drd p = hrd.p(i9, i10);
                    textView2.setBackground(X);
                    hrd.j(textView2, X, M, p, bqdVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, hyg.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, hyg.t(-1, -2, 55, 0, 14, 0, 0));
                    y4h.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new k75(vyeVar, dfVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, bqdVar6, vyeVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
                    dfVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                y71 y71Var3 = (y71) this.c;
                jye jyeVar = (jye) this.d;
                xy7 xy7Var = (xy7) this.e;
                bqd bqdVar8 = (bqd) this.b;
                if (!y71Var3.U) {
                    y71Var3.setLoading(true);
                    jyeVar.a(new xm7((Object) y71Var3, (Object) xy7Var, (Object) bqdVar8, (byte) 23));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wh(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
