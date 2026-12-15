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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wg(j80 j80Var, Context context, int i, ayb aybVar, i80 i80Var) {
        this.a = (byte) 3;
        this.c = j80Var;
        this.d = context;
        this.e = aybVar;
        this.b = i80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        float f3;
        final byte b = 2;
        int i = -1;
        char c = 1;
        char c2 = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                nj njVar = (nj) this.c;
                oj ojVar = (oj) this.d;
                a49 a49Var = (a49) this.e;
                ckd ckdVar = (ckd) this.b;
                a49Var.a.o0(njVar.getValue() + 1, (ojVar.getValue() + 1) * 60, a49Var.b);
                ((vy0) ckdVar.a).w0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                kj kjVar = (kj) this.d;
                bk bkVar = (bk) this.e;
                ckd ckdVar2 = (ckd) this.b;
                bkVar.H(iArr[kjVar.getValue()], 0, true);
                ((vy0) ckdVar2.a).w0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                qj qjVar = (qj) this.d;
                bk bkVar2 = (bk) this.e;
                ckd ckdVar3 = (ckd) this.b;
                bkVar2.H(iArr2[qjVar.getValue()] * 60, 0, true);
                ((vy0) ckdVar3.a).w0.run();
                break;
            case 3:
                j80 j80Var = (j80) this.c;
                Context context = (Context) this.d;
                ayb aybVar = (ayb) this.e;
                i80 i80Var = (i80) this.b;
                j80Var.m();
                dk.k(context, aybVar, new m0(i80Var, (byte) 26));
                break;
            case 4:
                wp0 wp0Var = (wp0) this.c;
                gw1 gw1Var = (gw1) this.d;
                bb7 bb7Var = (bb7) this.e;
                String str = (String) this.b;
                gw1Var.V9(bb7Var, false, false);
                v11.t(wp0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, mj7.s1(glc.t0).n4.J2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                wu0 wu0Var = (wu0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                o61 o61Var = (o61) this.b;
                strArr[0] = wu0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    vu0 vu0Var = (vu0) obj;
                    vu0Var.b.a(TextUtils.equals(vu0Var.a, strArr[0]), true);
                }
                o61Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                qv0 qv0Var = (qv0) this.d;
                String[] strArr2 = (String[]) this.e;
                vy0 vy0Var = (vy0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    qv0Var.a(strArr2[0]);
                }
                vy0Var.dismiss();
                break;
            case 7:
                vy0 vy0Var2 = (vy0) this.c;
                ayb aybVar2 = (ayb) this.d;
                ImageView imageView = (ImageView) this.e;
                pu puVar = (pu) this.b;
                t06 I = t06.I(vy0Var2.c, aybVar2, imageView);
                I.b(R.drawable.menu_link_revoke, ii6.M0(2131749198, null), puVar, false);
                I.q0 = true;
                I.d0(0.0f, -bm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                cc7 cc7Var = (cc7) this.e;
                cd7 cd7Var = (cd7) this.b;
                int i3 = ChatActivityEnterView.U7;
                chatActivityEnterView.k7 = !chatActivityEnterView.k7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((bb7) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.k7;
                }
                cc7Var.a(!chatActivityEnterView.k7, true);
                if (!arrayList2.isEmpty()) {
                    cd7Var.d((bb7) arrayList2.get(0));
                }
                cd7Var.n(!chatActivityEnterView.k7);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                wa7 wa7Var = (wa7) this.d;
                bb7 bb7Var2 = (bb7) this.e;
                cd7 cd7Var2 = (cd7) this.b;
                int i5 = ChatActivityEnterView.U7;
                if (wa7Var != null) {
                    ArrayList arrayList3 = wa7Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((bb7) obj2).k.invert_media = chatActivityEnterView2.k7;
                    }
                    wa7Var.a();
                } else {
                    bb7Var2.k.invert_media = chatActivityEnterView2.k7;
                }
                chatActivityEnterView2.v0();
                cd7Var2.f(true);
                chatActivityEnterView2.k7 = false;
                break;
            case 10:
                b32 b32Var = (b32) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                ayb aybVar3 = (ayb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    k9b.l1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new xg2((Object) b32Var, (Object) c8Var, (byte) 8), aybVar3);
                    break;
                }
                break;
            case 11:
                final ac6 ac6Var = (ac6) this.c;
                vy0 vy0Var3 = (vy0) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = ac6Var.J;
                FrameLayout frameLayout = ac6Var.n;
                ImageView imageView2 = ac6Var.d;
                if (ac6Var.s == null) {
                    if (vy0Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        t06 K = t06.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, ii6.M0(2131751294, null), new Runnable() { // from class: vb6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                ac6 ac6Var2 = ac6Var;
                                switch (b3) {
                                    case 0:
                                        ac6Var2.r.a();
                                        break;
                                    case 1:
                                        ac6Var2.g();
                                        break;
                                    default:
                                        ac6Var2.d();
                                        break;
                                }
                            }
                        }, !ac6Var.y && ac6Var.H);
                        String M0 = ii6.M0(2131750423, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: vb6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                ac6 ac6Var2 = ac6Var;
                                switch (b3) {
                                    case 0:
                                        ac6Var2.r.a();
                                        break;
                                    case 1:
                                        ac6Var2.g();
                                        break;
                                    default:
                                        ac6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: vb6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                ac6 ac6Var2 = ac6Var;
                                switch (b3) {
                                    case 0:
                                        ac6Var2.r.a();
                                        break;
                                    case 1:
                                        ac6Var2.g();
                                        break;
                                    default:
                                        ac6Var2.d();
                                        break;
                                }
                            }
                        }, ii6.M0(2131745662, null), !ac6Var.G, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -bm.M(8.0f), bm.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!ac6Var.y && ac6Var.H) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(ii6.M0(2131751294, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, j3f.o(-1, 48));
                            c8Var2.setOnClickListener(new sb6(ac6Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(ii6.M0(2131750423, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, j3f.o(-1, 48));
                        c8Var3.setOnClickListener(new sb6(ac6Var, (byte) 1));
                        if (!ac6Var.G) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(ii6.M0(2131745662, null), R.drawable.msg_delete, null);
                            int i7 = eyb.j7;
                            c8Var4.d(eyb.v0(null, i7, false), eyb.v0(null, i7, false));
                            c8Var4.setOnClickListener(new sb6(ac6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, j3f.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = vy0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : vy0Var3.c;
                        if (overlayContainerView != null) {
                            ac6.a(frameLayout, overlayContainerView, fArr);
                            float f4 = fArr[1];
                            n91 n91Var = new n91(ac6Var, context3, overlayContainerView, (byte) 11);
                            jb jbVar = new jb(n91Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(n91Var, j3f.c(-1.0f, -1));
                            n91Var.setAlpha(0.0f);
                            n91Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            ac6Var.s = o8Var;
                            o8Var.setOnDismissListener(new ai4(ac6Var, n91Var, overlayContainerView, jbVar, (byte) 1));
                            ac6Var.s.setOutsideTouchable(true);
                            ac6Var.s.setFocusable(true);
                            ac6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            ac6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            ac6Var.s.setInputMethodMode(2);
                            ac6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new tb6(ac6Var, (byte) 0));
                            if (bm.R1()) {
                                f4 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            ac6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f), (int) (overlayContainerView.getY() + f4 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                vn6 vn6Var = (vn6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                t06 K2 = t06.K(vn6Var.w, vn6Var.a);
                K2.b(R.drawable.msg_help, ii6.M0(2131745113, null), new hb5(vn6Var, str2, str3, str4, (byte) 20), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                yfa yfaVar = (yfa) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    yfaVar.run();
                    break;
                }
                break;
            case 14:
                af8 af8Var = (af8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                qmb qmbVar = (qmb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ff8 ff8Var = af8Var.x;
                af8 af8Var2 = ff8Var.U0;
                if (af8Var2 != null) {
                    af8Var2.a();
                }
                storyItem.dialogId = ff8Var.c1;
                storyItem.messageId = storyItem.id;
                bb7 bb7Var3 = new bb7(ff8Var.d2, storyItem);
                bb7Var3.r0(false);
                qmbVar.L(new ze8(chat.id, bb7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ut1 ut1Var = (ut1) this.b;
                RectF rectF = ProfileActivity.s7;
                profileActivity.V2(emojiStatus, user, ut1Var);
                break;
            case 16:
                j39 j39Var = (j39) this.c;
                v6b v6bVar = (v6b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                rmc rmcVar = (rmc) this.b;
                ArrayList i8 = v6bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 >= i8.size()) {
                        savedStarGift = null;
                    } else if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == j39Var.h1) {
                        savedStarGift = (TL_stars.SavedStarGift) i8.get(i9);
                        i = i9;
                    } else {
                        i9++;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i8.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = v6bVar.l;
                    arrayList4.removeAll(i8);
                    if (v6bVar.e && !v6bVar.c) {
                        Collections.sort(arrayList4, new ona((byte) 6));
                    }
                    arrayList4.addAll(0, i8);
                    sv7.f(v6bVar.a).k(sv7.J3, Long.valueOf(v6bVar.b), v6bVar);
                    v6bVar.q();
                    j39Var.dismiss();
                    ((m41) rmcVar.run()).I(R.raw.ic_pin, ii6.a0(null, null, 2131749979, t4b.p1(savedStarGift2.gift)), ii6.a0(null, null, 2131749980, t4b.p1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 17:
                hk5 hk5Var = (hk5) this.c;
                y0 y0Var = (y0) this.d;
                t06 J = t06.J(hk5Var.c, (ayb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(bm.M(12.0f), bm.M(-32.0f));
                y0Var.a(J);
                break;
            case 18:
                ((VideoAds) this.c).lambda$show$7((t06) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 19:
                Activity activity = (Activity) this.c;
                ayb aybVar4 = (ayb) this.d;
                iwc iwcVar = (iwc) this.e;
                vy0 vy0Var4 = (vy0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar4, activity);
                alertDialog$Builder.a.S = ii6.M0(2131742691, null);
                alertDialog$Builder.a.U = ii6.M0(2131742692, null);
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.j(ii6.M0(2131751557, null), new y0a(iwcVar, vy0Var4, (byte) 28));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 20:
                o61 o61Var2 = (o61) this.c;
                zmc zmcVar = (zmc) this.d;
                vy0 vy0Var5 = (vy0) this.e;
                ayb aybVar5 = (ayb) this.b;
                o61Var2.setLoading(true);
                zmcVar.a(new zzc(o61Var2, vy0Var5, aybVar5, c2 == true ? 1 : 0));
                break;
            case 21:
                d4d d4dVar = (d4d) this.c;
                ayb aybVar6 = (ayb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                ayb aybVar7 = d4dVar.a;
                if (!TextUtils.isEmpty(d4dVar.s) && d4dVar.r != null) {
                    de[] deVarArr = new de[1];
                    LinearLayout linearLayout = new LinearLayout(d4dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    TLRPC.User user2 = d4dVar.r;
                    if (user2 != null) {
                        String l = tlc.l(user2);
                        f3 = 12.0f;
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(d4dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        mf0 mf0Var = new mf0(d4dVar.getContext());
                        mf0Var.setRoundRadius(bm.M(15.0f));
                        ad0 ad0Var = new ad0((ayb) null);
                        ad0Var.q(d4dVar.r);
                        mf0Var.g(d4dVar.r, ad0Var);
                        linearLayout2.addView(mf0Var, j3f.r(30, 30, 16));
                        TextView textView = new TextView(d4dVar.getContext());
                        int i10 = eyb.A6;
                        gzb.X(textView, i10, aybVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(ii6.a0(null, null, 2131742421, l));
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        linearLayout2.addView(textView, j3f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, j3f.r(-1, -2, 55));
                        gd6 gd6Var = new gd6(d4dVar.getContext(), null);
                        gzb.X(gd6Var, i10, aybVar6);
                        gzb.G(gd6Var, eyb.Rc, aybVar6);
                        gd6Var.setTextSize(1, 16.0f);
                        gd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        gd6Var.setText(bm.Q2(ii6.a0(null, null, 2131742752, tlc.r(d4dVar.r)), -1, 0, new iwc(deVarArr, runnable, (byte) 22), null));
                        linearLayout.addView(gd6Var, j3f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                        f3 = 12.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(d4dVar.getContext());
                    frameLayout2.setPadding(bm.M(f2), 0, bm.M(f2), 0);
                    TextView textView2 = new TextView(d4dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    gzb.X(textView2, eyb.A6, aybVar6);
                    textView2.setText(t3d.b0(d4dVar.s));
                    textView2.setPadding(bm.M(10.0f), bm.M(f3), bm.M(10.0f), bm.M(f3));
                    textView2.setTypeface(bm.q1("fonts/rmono.ttf"));
                    int i11 = eyb.U6;
                    int u0 = eyb.u0(i11, aybVar7);
                    int u02 = eyb.u0(i11, aybVar7);
                    int i12 = eyb.c6;
                    xv9 W = eyb.W(u0, eyb.s(u02, eyb.u0(i12, aybVar7)), 10, 10);
                    czb M = gzb.M(i11);
                    czb p = gzb.p(i11, i12);
                    textView2.setBackground(W);
                    gzb.j(textView2, W, M, p, aybVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, j3f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, j3f.t(-1, -2, 55, 0, 14, 0, 0));
                    t9f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new ux4(d4dVar, deVarArr, runnable2, (byte) 29));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, aybVar6, d4dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(ii6.M0(2131747473, null), null);
                    deVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                o61 o61Var3 = (o61) this.c;
                uo9 uo9Var = (uo9) this.d;
                yr7 yr7Var = (yr7) this.e;
                ayb aybVar8 = (ayb) this.b;
                if (!o61Var3.R) {
                    o61Var3.setLoading(true);
                    uo9Var.a(new yt7((Object) o61Var3, (Object) yr7Var, (Object) aybVar8, (byte) 19));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
