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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wg(j80 j80Var, Context context, int i, k0c k0cVar, i80 i80Var) {
        this.a = (byte) 3;
        this.c = j80Var;
        this.d = context;
        this.e = k0cVar;
        this.b = i80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        final byte b = 2;
        int i = -1;
        char c = 1;
        char c2 = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                nj njVar = (nj) this.c;
                oj ojVar = (oj) this.d;
                w59 w59Var = (w59) this.e;
                mnd mndVar = (mnd) this.b;
                w59Var.a.n0(njVar.getValue() + 1, (ojVar.getValue() + 1) * 60, w59Var.b);
                ((ry0) mndVar.b).w0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                kj kjVar = (kj) this.d;
                bk bkVar = (bk) this.e;
                mnd mndVar2 = (mnd) this.b;
                bkVar.F(iArr[kjVar.getValue()], 0, true);
                ((ry0) mndVar2.b).w0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                qj qjVar = (qj) this.d;
                bk bkVar2 = (bk) this.e;
                mnd mndVar3 = (mnd) this.b;
                bkVar2.F(iArr2[qjVar.getValue()] * 60, 0, true);
                ((ry0) mndVar3.b).w0.run();
                break;
            case 3:
                j80 j80Var = (j80) this.c;
                Context context = (Context) this.d;
                k0c k0cVar = (k0c) this.e;
                i80 i80Var = (i80) this.b;
                j80Var.l();
                dk.k(context, k0cVar, new m0(i80Var, (byte) 26));
                break;
            case 4:
                up0 up0Var = (up0) this.c;
                zv1 zv1Var = (zv1) this.d;
                fc7 fc7Var = (fc7) this.e;
                String str = (String) this.b;
                zv1Var.X9(fc7Var, false, false);
                s11.t(up0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, pk7.u1(znc.t0).n4.P2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                su0 su0Var = (su0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                l61 l61Var = (l61) this.b;
                strArr[0] = su0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ru0 ru0Var = (ru0) obj;
                    ru0Var.b.a(TextUtils.equals(ru0Var.a, strArr[0]), true);
                }
                l61Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                mv0 mv0Var = (mv0) this.d;
                String[] strArr2 = (String[]) this.e;
                ry0 ry0Var = (ry0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    mv0Var.a(strArr2[0]);
                }
                ry0Var.dismiss();
                break;
            case 7:
                ry0 ry0Var2 = (ry0) this.c;
                k0c k0cVar2 = (k0c) this.d;
                ImageView imageView = (ImageView) this.e;
                pu puVar = (pu) this.b;
                g16 I = g16.I(ry0Var2.c, k0cVar2, imageView);
                I.b(R.drawable.menu_link_revoke, wi6.M0(2131749149, null), puVar, false);
                I.q0 = true;
                I.d0(0.0f, -bm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                gd7 gd7Var = (gd7) this.e;
                fe7 fe7Var = (fe7) this.b;
                int i3 = ChatActivityEnterView.V7;
                chatActivityEnterView.k7 = !chatActivityEnterView.k7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((fc7) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.k7;
                }
                gd7Var.a(!chatActivityEnterView.k7, true);
                if (!arrayList2.isEmpty()) {
                    fe7Var.d((fc7) arrayList2.get(0));
                }
                fe7Var.n(!chatActivityEnterView.k7);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                ac7 ac7Var = (ac7) this.d;
                fc7 fc7Var2 = (fc7) this.e;
                fe7 fe7Var2 = (fe7) this.b;
                int i5 = ChatActivityEnterView.V7;
                if (ac7Var != null) {
                    ArrayList arrayList3 = ac7Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((fc7) obj2).k.invert_media = chatActivityEnterView2.k7;
                    }
                    ac7Var.a();
                } else {
                    fc7Var2.k.invert_media = chatActivityEnterView2.k7;
                }
                chatActivityEnterView2.w0();
                fe7Var2.f(true);
                chatActivityEnterView2.k7 = false;
                break;
            case 10:
                u22 u22Var = (u22) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                k0c k0cVar3 = (k0c) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    fbb.l1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new xg2((Object) u22Var, (Object) c8Var, (byte) 8), k0cVar3);
                    break;
                }
                break;
            case 11:
                final oc6 oc6Var = (oc6) this.c;
                ry0 ry0Var3 = (ry0) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = oc6Var.J;
                FrameLayout frameLayout = oc6Var.n;
                ImageView imageView2 = oc6Var.d;
                if (oc6Var.s == null) {
                    if (ry0Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        g16 K = g16.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, wi6.M0(2131751291, null), new Runnable() { // from class: jc6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                oc6 oc6Var2 = oc6Var;
                                switch (b3) {
                                    case 0:
                                        oc6Var2.r.a();
                                        break;
                                    case 1:
                                        oc6Var2.g();
                                        break;
                                    default:
                                        oc6Var2.d();
                                        break;
                                }
                            }
                        }, !oc6Var.y && oc6Var.H);
                        String M0 = wi6.M0(2131750386, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: jc6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                oc6 oc6Var2 = oc6Var;
                                switch (b3) {
                                    case 0:
                                        oc6Var2.r.a();
                                        break;
                                    case 1:
                                        oc6Var2.g();
                                        break;
                                    default:
                                        oc6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: jc6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                oc6 oc6Var2 = oc6Var;
                                switch (b3) {
                                    case 0:
                                        oc6Var2.r.a();
                                        break;
                                    case 1:
                                        oc6Var2.g();
                                        break;
                                    default:
                                        oc6Var2.d();
                                        break;
                                }
                            }
                        }, wi6.M0(2131745612, null), !oc6Var.G, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -bm.M(8.0f), bm.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!oc6Var.y && oc6Var.H) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(wi6.M0(2131751291, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, o6f.o(-1, 48));
                            c8Var2.setOnClickListener(new gc6(oc6Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(wi6.M0(2131750386, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, o6f.o(-1, 48));
                        c8Var3.setOnClickListener(new gc6(oc6Var, (byte) 1));
                        if (!oc6Var.G) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(wi6.M0(2131745612, null), R.drawable.msg_delete, null);
                            int i7 = p0c.j7;
                            c8Var4.d(p0c.v0(null, i7, false), p0c.v0(null, i7, false));
                            c8Var4.setOnClickListener(new gc6(oc6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, o6f.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = ry0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : ry0Var3.c;
                        if (overlayContainerView != null) {
                            oc6.a(frameLayout, overlayContainerView, fArr);
                            float f3 = fArr[1];
                            k91 k91Var = new k91(oc6Var, context3, overlayContainerView, (byte) 11);
                            jb jbVar = new jb(k91Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(k91Var, o6f.c(-1.0f, -1));
                            k91Var.setAlpha(0.0f);
                            k91Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            oc6Var.s = o8Var;
                            o8Var.setOnDismissListener(new xh4(oc6Var, k91Var, overlayContainerView, jbVar, (byte) 1));
                            oc6Var.s.setOutsideTouchable(true);
                            oc6Var.s.setFocusable(true);
                            oc6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            oc6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            oc6Var.s.setInputMethodMode(2);
                            oc6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new hc6(oc6Var, (byte) 0));
                            if (bm.S1()) {
                                f3 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            oc6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f), (int) (overlayContainerView.getY() + f3 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                ko6 ko6Var = (ko6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                g16 K2 = g16.K(ko6Var.w, ko6Var.a);
                K2.b(R.drawable.msg_help, wi6.M0(2131745063, null), new hd5((Object) ko6Var, str2, (Serializable) str3, (Object) str4, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                kha khaVar = (kha) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    khaVar.run();
                    break;
                }
                break;
            case 14:
                qg8 qg8Var = (qg8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                qob qobVar = (qob) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                vg8 vg8Var = qg8Var.x;
                qg8 qg8Var2 = vg8Var.U0;
                if (qg8Var2 != null) {
                    qg8Var2.a();
                }
                storyItem.dialogId = vg8Var.c1;
                storyItem.messageId = storyItem.id;
                fc7 fc7Var3 = new fc7(vg8Var.d2, storyItem);
                fc7Var3.s0(false);
                qobVar.L(new pg8(chat.id, fc7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                nt1 nt1Var = (nt1) this.b;
                RectF rectF = ProfileActivity.g7;
                profileActivity.X2(emojiStatus, user, nt1Var);
                break;
            case 16:
                a59 a59Var = (a59) this.c;
                r8b r8bVar = (r8b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                upc upcVar = (upc) this.b;
                ArrayList i8 = r8bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 >= i8.size()) {
                        savedStarGift = null;
                    } else if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == a59Var.h1) {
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
                    ArrayList arrayList4 = r8bVar.l;
                    arrayList4.removeAll(i8);
                    if (r8bVar.e && !r8bVar.c) {
                        Collections.sort(arrayList4, new jla((byte) 8));
                    }
                    arrayList4.addAll(0, i8);
                    xw7.f(r8bVar.a).k(xw7.M3, Long.valueOf(r8bVar.b), r8bVar);
                    r8bVar.q();
                    a59Var.dismiss();
                    ((j41) upcVar.run()).I(R.raw.ic_pin, wi6.a0(null, null, 2131749942, o6b.s1(savedStarGift2.gift)), wi6.a0(null, null, 2131749943, o6b.s1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 17:
                uk5 uk5Var = (uk5) this.c;
                y0 y0Var = (y0) this.d;
                g16 J = g16.J(uk5Var.c, (k0c) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(bm.M(12.0f), bm.M(-32.0f));
                y0Var.a(J);
                break;
            case 18:
                ((VideoAds) this.c).lambda$show$7((g16) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 19:
                Activity activity = (Activity) this.c;
                k0c k0cVar4 = (k0c) this.d;
                c5d c5dVar = (c5d) this.e;
                ry0 ry0Var4 = (ry0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar4, activity);
                alertDialog$Builder.a.S = wi6.M0(2131742609, null);
                alertDialog$Builder.a.U = wi6.M0(2131742610, null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new n2a(c5dVar, ry0Var4, (byte) 28));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 20:
                l61 l61Var2 = (l61) this.c;
                cqc cqcVar = (cqc) this.d;
                ry0 ry0Var5 = (ry0) this.e;
                k0c k0cVar5 = (k0c) this.b;
                l61Var2.setLoading(true);
                cqcVar.a(new h3d(l61Var2, ry0Var5, k0cVar5, c2 == true ? 1 : 0));
                break;
            case 21:
                l7d l7dVar = (l7d) this.c;
                k0c k0cVar6 = (k0c) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                k0c k0cVar7 = l7dVar.a;
                if (!TextUtils.isEmpty(l7dVar.s) && l7dVar.r != null) {
                    de[] deVarArr = new de[1];
                    LinearLayout linearLayout = new LinearLayout(l7dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    TLRPC.User user2 = l7dVar.r;
                    if (user2 != null) {
                        String l = moc.l(user2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(l7dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        mf0 mf0Var = new mf0(l7dVar.getContext());
                        mf0Var.setRoundRadius(bm.M(15.0f));
                        ad0 ad0Var = new ad0((k0c) null);
                        ad0Var.q(l7dVar.r);
                        mf0Var.g(l7dVar.r, ad0Var);
                        linearLayout2.addView(mf0Var, o6f.r(30, 30, 16));
                        TextView textView = new TextView(l7dVar.getContext());
                        int i10 = p0c.A6;
                        r1c.X(textView, i10, k0cVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(wi6.a0(null, null, 2131742338, l));
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        linearLayout2.addView(textView, o6f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, o6f.r(-1, -2, 55));
                        ud6 ud6Var = new ud6(l7dVar.getContext(), null);
                        r1c.X(ud6Var, i10, k0cVar6);
                        r1c.G(ud6Var, p0c.Rc, k0cVar6);
                        ud6Var.setTextSize(1, 16.0f);
                        ud6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        ud6Var.setText(bm.R2(wi6.a0(null, null, 2131742671, moc.r(l7dVar.r)), -1, 0, new c5d(deVarArr, runnable, (byte) 8), null));
                        linearLayout.addView(ud6Var, o6f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(l7dVar.getContext());
                    frameLayout2.setPadding(bm.M(f2), 0, bm.M(f2), 0);
                    TextView textView2 = new TextView(l7dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    r1c.X(textView2, p0c.A6, k0cVar6);
                    textView2.setText(b7d.a0(l7dVar.s));
                    textView2.setPadding(bm.M(10.0f), bm.M(12.0f), bm.M(10.0f), bm.M(12.0f));
                    textView2.setTypeface(bm.r1("fonts/rmono.ttf"));
                    int i11 = p0c.U6;
                    int u0 = p0c.u0(i11, k0cVar7);
                    int u02 = p0c.u0(i11, k0cVar7);
                    int i12 = p0c.c6;
                    tx9 X = p0c.X(u0, p0c.s(u02, p0c.u0(i12, k0cVar7)), 10, 10);
                    n1c M = r1c.M(i11);
                    n1c p = r1c.p(i11, i12);
                    textView2.setBackground(X);
                    r1c.j(textView2, X, M, p, k0cVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, o6f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, o6f.t(-1, -2, 55, 0, 14, 0, 0));
                    cdf.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new p25(l7dVar, deVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, k0cVar6, l7dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                    deVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                l61 l61Var3 = (l61) this.c;
                a7d a7dVar = (a7d) this.d;
                ct7 ct7Var = (ct7) this.e;
                k0c k0cVar8 = (k0c) this.b;
                if (!l61Var3.R) {
                    l61Var3.setLoading(true);
                    a7dVar.a(new dv7((Object) l61Var3, (Object) ct7Var, (Object) k0cVar8, (byte) 23));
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
