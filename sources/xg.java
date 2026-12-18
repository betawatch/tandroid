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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xg(u80 u80Var, Context context, int i, f6c f6cVar, t80 t80Var) {
        this.a = (byte) 3;
        this.c = u80Var;
        this.d = context;
        this.e = f6cVar;
        this.b = t80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        float f2;
        final byte b = 2;
        char c = 1;
        char c2 = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                oj ojVar = (oj) this.c;
                pj pjVar = (pj) this.d;
                ua9 ua9Var = (ua9) this.e;
                sud sudVar = (sud) this.b;
                ua9Var.a.u0(ojVar.getValue() + 1, (pjVar.getValue() + 1) * 60, ua9Var.b);
                ((jz0) sudVar.b).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                lj ljVar = (lj) this.d;
                ck ckVar = (ck) this.e;
                sud sudVar2 = (sud) this.b;
                ckVar.B(iArr[ljVar.getValue()], 0, true);
                ((jz0) sudVar2.b).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                rj rjVar = (rj) this.d;
                ck ckVar2 = (ck) this.e;
                sud sudVar3 = (sud) this.b;
                ckVar2.B(iArr2[rjVar.getValue()] * 60, 0, true);
                ((jz0) sudVar3.b).z0.run();
                break;
            case 3:
                u80 u80Var = (u80) this.c;
                Context context = (Context) this.d;
                f6c f6cVar = (f6c) this.e;
                t80 t80Var = (t80) this.b;
                u80Var.m();
                ek.k(context, f6cVar, new l0(t80Var, (byte) 26));
                break;
            case 4:
                mq0 mq0Var = (mq0) this.c;
                zw1 zw1Var = (zw1) this.d;
                ug7 ug7Var = (ug7) this.e;
                String str = (String) this.b;
                zw1Var.ca(ug7Var, false, false);
                l21.t(mq0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, ep7.s1(ztc.w0).q4.K2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                kv0 kv0Var = (kv0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                f71 f71Var = (f71) this.b;
                strArr[0] = kv0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    jv0 jv0Var = (jv0) obj;
                    jv0Var.b.a(TextUtils.equals(jv0Var.a, strArr[0]), true);
                }
                f71Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                ew0 ew0Var = (ew0) this.d;
                String[] strArr2 = (String[]) this.e;
                jz0 jz0Var = (jz0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ew0Var.a(strArr2[0]);
                }
                jz0Var.dismiss();
                break;
            case 7:
                jz0 jz0Var2 = (jz0) this.c;
                f6c f6cVar2 = (f6c) this.d;
                ImageView imageView = (ImageView) this.e;
                ru ruVar = (ru) this.b;
                y56 I = y56.I(jz0Var2.c, f6cVar2, imageView);
                I.b(R.drawable.menu_link_revoke, on6.M0(2131749162, null), ruVar, false);
                I.q0 = true;
                I.d0(0.0f, -cm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                uh7 uh7Var = (uh7) this.e;
                ui7 ui7Var = (ui7) this.b;
                float f3 = ChatActivityEnterView.j9;
                chatActivityEnterView.x8 = !chatActivityEnterView.x8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((ug7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.x8;
                }
                uh7Var.a(!chatActivityEnterView.x8, true);
                if (!arrayList2.isEmpty()) {
                    ui7Var.d((ug7) arrayList2.get(0));
                }
                ui7Var.n(!chatActivityEnterView.x8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                pg7 pg7Var = (pg7) this.d;
                ug7 ug7Var2 = (ug7) this.e;
                ui7 ui7Var2 = (ui7) this.b;
                float f4 = ChatActivityEnterView.j9;
                if (pg7Var != null) {
                    ArrayList arrayList3 = pg7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((ug7) obj2).k.invert_media = chatActivityEnterView2.x8;
                    }
                    pg7Var.a();
                } else {
                    ug7Var2.k.invert_media = chatActivityEnterView2.x8;
                }
                chatActivityEnterView2.v0();
                ui7Var2.f(true);
                chatActivityEnterView2.x8 = false;
                break;
            case 10:
                d42 d42Var = (d42) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                f6c f6cVar3 = (f6c) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    fhb.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new ai2((Object) d42Var, (Object) c8Var, (byte) 8), f6cVar3);
                    break;
                }
                break;
            case 11:
                final gh6 gh6Var = (gh6) this.c;
                jz0 jz0Var3 = (jz0) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = gh6Var.M;
                FrameLayout frameLayout = gh6Var.n;
                ImageView imageView2 = gh6Var.d;
                if (gh6Var.s == null) {
                    if (jz0Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        y56 K = y56.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, on6.M0(2131751294, null), new Runnable() { // from class: bh6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                gh6 gh6Var2 = gh6Var;
                                switch (b3) {
                                    case 0:
                                        gh6Var2.r.a();
                                        break;
                                    case 1:
                                        gh6Var2.g();
                                        break;
                                    default:
                                        gh6Var2.d();
                                        break;
                                }
                            }
                        }, !gh6Var.y && gh6Var.K);
                        String M0 = on6.M0(2131750399, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: bh6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                gh6 gh6Var2 = gh6Var;
                                switch (b3) {
                                    case 0:
                                        gh6Var2.r.a();
                                        break;
                                    case 1:
                                        gh6Var2.g();
                                        break;
                                    default:
                                        gh6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: bh6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                gh6 gh6Var2 = gh6Var;
                                switch (b3) {
                                    case 0:
                                        gh6Var2.r.a();
                                        break;
                                    case 1:
                                        gh6Var2.g();
                                        break;
                                    default:
                                        gh6Var2.d();
                                        break;
                                }
                            }
                        }, on6.M0(2131745626, null), !gh6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -cm.M(8.0f), cm.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!gh6Var.y && gh6Var.K) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(on6.M0(2131751294, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, zdf.o(-1, 48));
                            c8Var2.setOnClickListener(new yg6(gh6Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(on6.M0(2131750399, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, zdf.o(-1, 48));
                        c8Var3.setOnClickListener(new yg6(gh6Var, (byte) 1));
                        if (!gh6Var.J) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(on6.M0(2131745626, null), R.drawable.msg_delete, null);
                            int i5 = j6c.j7;
                            c8Var4.d(j6c.v0(null, i5, false), j6c.v0(null, i5, false));
                            c8Var4.setOnClickListener(new yg6(gh6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, zdf.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = jz0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : jz0Var3.c;
                        if (overlayContainerView != null) {
                            gh6.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            ea1 ea1Var = new ea1(gh6Var, context3, overlayContainerView, (byte) 11);
                            jb jbVar = new jb(ea1Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(ea1Var, zdf.c(-1.0f, -1));
                            ea1Var.setAlpha(0.0f);
                            ea1Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            gh6Var.s = o8Var;
                            o8Var.setOnDismissListener(new pl4(gh6Var, ea1Var, overlayContainerView, jbVar, (byte) 1));
                            gh6Var.s.setOutsideTouchable(true);
                            gh6Var.s.setFocusable(true);
                            gh6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            gh6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            gh6Var.s.setInputMethodMode(2);
                            gh6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new zg6(gh6Var, (byte) 0));
                            if (cm.R1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            gh6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - cm.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                dt6 dt6Var = (dt6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                y56 K2 = y56.K(dt6Var.w, dt6Var.a);
                K2.b(R.drawable.msg_help, on6.M0(2131745077, null), new yf5(dt6Var, str2, str3, str4, (byte) 20), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                una unaVar = (una) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    unaVar.run();
                    break;
                }
                break;
            case 14:
                sl8 sl8Var = (sl8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                kub kubVar = (kub) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                xl8 xl8Var = sl8Var.x;
                sl8 sl8Var2 = xl8Var.X0;
                if (sl8Var2 != null) {
                    sl8Var2.a();
                }
                storyItem.dialogId = xl8Var.f1;
                storyItem.messageId = storyItem.id;
                ug7 ug7Var3 = new ug7(xl8Var.g2, storyItem);
                ug7Var3.r0(false);
                kubVar.L(new rl8(chat.id, ug7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                mu1 mu1Var = (mu1) this.b;
                RectF rectF = ProfileActivity.v7;
                profileActivity.c3(emojiStatus, user, mu1Var);
                break;
            case 16:
                da9 da9Var = (da9) this.c;
                reb rebVar = (reb) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                qvc qvcVar = (qvc) this.b;
                ArrayList i6 = rebVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        savedStarGift = null;
                        i = -1;
                    } else if (((TL_stars.SavedStarGift) i6.get(i7)).gift.id == da9Var.k1) {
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
                    ArrayList arrayList4 = rebVar.l;
                    arrayList4.removeAll(i6);
                    if (rebVar.e && !rebVar.c) {
                        Collections.sort(arrayList4, new lfa((byte) 10));
                    }
                    arrayList4.addAll(0, i6);
                    v18.f(rebVar.a).k(v18.J3, Long.valueOf(rebVar.b), rebVar);
                    rebVar.q();
                    da9Var.dismiss();
                    ((d51) qvcVar.run()).I(R.raw.ic_pin, on6.a0(null, null, 2131749955, pcb.q1(savedStarGift2.gift)), on6.a0(null, null, 2131749956, pcb.q1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 17:
                bp5 bp5Var = (bp5) this.c;
                x0 x0Var = (x0) this.d;
                y56 J = y56.J(bp5Var.c, (f6c) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(cm.M(12.0f), cm.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                ((VideoAds) this.c).lambda$show$7((y56) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 19:
                Activity activity = (Activity) this.c;
                f6c f6cVar4 = (f6c) this.d;
                mad madVar = (mad) this.e;
                jz0 jz0Var4 = (jz0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar4, activity);
                alertDialog$Builder.a.V = on6.M0(2131742654, null);
                alertDialog$Builder.a.X = on6.M0(2131742655, null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new fed(madVar, jz0Var4, b2));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 20:
                f71 f71Var2 = (f71) this.c;
                yvc yvcVar = (yvc) this.d;
                jz0 jz0Var5 = (jz0) this.e;
                f6c f6cVar5 = (f6c) this.b;
                f71Var2.setLoading(true);
                yvcVar.a(new kad(f71Var2, jz0Var5, f6cVar5, c2 == true ? 1 : 0));
                break;
            case 21:
                ned nedVar = (ned) this.c;
                f6c f6cVar6 = (f6c) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                f6c f6cVar7 = nedVar.a;
                if (!TextUtils.isEmpty(nedVar.s) && nedVar.r != null) {
                    ee[] eeVarArr = new ee[1];
                    LinearLayout linearLayout = new LinearLayout(nedVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                    TLRPC.User user2 = nedVar.r;
                    if (user2 != null) {
                        String l = muc.l(user2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(nedVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                        xf0 xf0Var = new xf0(nedVar.getContext());
                        xf0Var.setRoundRadius(cm.M(15.0f));
                        ld0 ld0Var = new ld0((f6c) null);
                        ld0Var.q(nedVar.r);
                        xf0Var.g(nedVar.r, ld0Var);
                        linearLayout2.addView(xf0Var, zdf.r(30, 30, 16));
                        TextView textView = new TextView(nedVar.getContext());
                        int i8 = j6c.A6;
                        m7c.X(textView, i8, f6cVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(on6.a0(null, null, 2131742383, l));
                        textView.setTypeface(cm.o());
                        textView.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                        linearLayout2.addView(textView, zdf.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, zdf.r(-1, -2, 55));
                        mi6 mi6Var = new mi6(nedVar.getContext(), null);
                        m7c.X(mi6Var, i8, f6cVar6);
                        m7c.G(mi6Var, j6c.Rc, f6cVar6);
                        mi6Var.setTextSize(1, 16.0f);
                        mi6Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                        mi6Var.setText(cm.Q2(on6.a0(null, null, 2131742716, muc.r(nedVar.r)), -1, 0, new mad(eeVarArr, runnable, (byte) 13), null));
                        linearLayout.addView(mi6Var, zdf.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(nedVar.getContext());
                    frameLayout2.setPadding(cm.M(f2), 0, cm.M(f2), 0);
                    TextView textView2 = new TextView(nedVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    m7c.X(textView2, j6c.A6, f6cVar6);
                    textView2.setText(ced.h0(nedVar.s));
                    textView2.setPadding(cm.M(10.0f), cm.M(12.0f), cm.M(10.0f), cm.M(12.0f));
                    textView2.setTypeface(cm.q1("fonts/rmono.ttf"));
                    int i9 = j6c.U6;
                    int u0 = j6c.u0(i9, f6cVar7);
                    int u02 = j6c.u0(i9, f6cVar7);
                    int i10 = j6c.c6;
                    w2a W = j6c.W(u0, j6c.s(u02, j6c.u0(i10, f6cVar7)), 10, 10);
                    i7c M = m7c.M(i9);
                    i7c p = m7c.p(i9, i10);
                    textView2.setBackground(W);
                    m7c.j(textView2, W, M, p, f6cVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, zdf.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, zdf.t(-1, -2, 55, 0, 14, 0, 0));
                    nkf.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new i65(nedVar, eeVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, f6cVar6, nedVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                    eeVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                f71 f71Var3 = (f71) this.c;
                tv9 tv9Var = (tv9) this.d;
                dy7 dy7Var = (dy7) this.e;
                f6c f6cVar8 = (f6c) this.b;
                if (!f71Var3.U) {
                    f71Var3.setLoading(true);
                    tv9Var.a(new a08((Object) f71Var3, (Object) dy7Var, (Object) f6cVar8, (byte) 19));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
