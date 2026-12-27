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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wh(s90 s90Var, Context context, int i, krd krdVar, r90 r90Var) {
        this.a = (byte) 3;
        this.c = s90Var;
        this.d = context;
        this.e = krdVar;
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
                ic9 ic9Var = (ic9) this.e;
                mgf mgfVar = (mgf) this.b;
                ic9Var.a.v0(nkVar.getValue() + 1, (okVar.getValue() + 1) * 60, ic9Var.b);
                ((d01) mgfVar.b).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                kk kkVar = (kk) this.d;
                bl blVar = (bl) this.e;
                mgf mgfVar2 = (mgf) this.b;
                blVar.D(iArr[kkVar.getValue()], 0, true);
                ((d01) mgfVar2.b).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                qk qkVar = (qk) this.d;
                bl blVar2 = (bl) this.e;
                mgf mgfVar3 = (mgf) this.b;
                blVar2.D(iArr2[qkVar.getValue()] * 60, 0, true);
                ((d01) mgfVar3.b).z0.run();
                break;
            case 3:
                s90 s90Var = (s90) this.c;
                Context context = (Context) this.d;
                krd krdVar = (krd) this.e;
                r90 r90Var = (r90) this.b;
                s90Var.m();
                dl.k(context, krdVar, new l0(r90Var, (byte) 28));
                break;
            case 4:
                hr0 hr0Var = (hr0) this.c;
                rx1 rx1Var = (rx1) this.d;
                vh7 vh7Var = (vh7) this.e;
                String str = (String) this.b;
                rx1Var.ja(vh7Var, false, false);
                g31.t(hr0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, kq7.w1(mfe.w0).r4.R2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                ew0 ew0Var = (ew0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                z71 z71Var = (z71) this.b;
                strArr[0] = ew0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dw0 dw0Var = (dw0) obj;
                    dw0Var.b.a(TextUtils.equals(dw0Var.a, strArr[0]), true);
                }
                z71Var.setEnabled(strArr[0] != null);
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
                krd krdVar2 = (krd) this.d;
                ImageView imageView = (ImageView) this.e;
                pv pvVar = (pv) this.b;
                y66 I = y66.I(d01Var2.c, krdVar2, imageView);
                I.b(R.drawable.menu_link_revoke, qo6.M0(2131749119, null), pvVar, false);
                I.q0 = true;
                I.d0(0.0f, -an.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                wi7 wi7Var = (wi7) this.e;
                vj7 vj7Var = (vj7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((vh7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                wi7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    vj7Var.d((vh7) arrayList2.get(0));
                }
                vj7Var.n(!chatActivityEnterView.F8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                qh7 qh7Var = (qh7) this.d;
                vh7 vh7Var2 = (vh7) this.e;
                vj7 vj7Var2 = (vj7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (qh7Var != null) {
                    ArrayList arrayList3 = qh7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((vh7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    qh7Var.a();
                } else {
                    vh7Var2.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                vj7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                break;
            case 10:
                t42 t42Var = (t42) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                krd krdVar3 = (krd) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    wib.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new vi2((Object) t42Var, (Object) c8Var, (byte) 10), krdVar3);
                    break;
                }
                break;
            case 11:
                final ji6 ji6Var = (ji6) this.c;
                d01 d01Var3 = (d01) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = ji6Var.M;
                FrameLayout frameLayout = ji6Var.n;
                ImageView imageView2 = ji6Var.d;
                if (ji6Var.s == null) {
                    if (d01Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        y66 K = y66.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, qo6.M0(2131751258, null), new Runnable() { // from class: ei6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                ji6 ji6Var2 = ji6Var;
                                switch (b3) {
                                    case 0:
                                        ji6Var2.r.a();
                                        break;
                                    case 1:
                                        ji6Var2.g();
                                        break;
                                    default:
                                        ji6Var2.d();
                                        break;
                                }
                            }
                        }, !ji6Var.y && ji6Var.K);
                        String M0 = qo6.M0(2131750352, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: ei6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                ji6 ji6Var2 = ji6Var;
                                switch (b3) {
                                    case 0:
                                        ji6Var2.r.a();
                                        break;
                                    case 1:
                                        ji6Var2.g();
                                        break;
                                    default:
                                        ji6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ei6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                ji6 ji6Var2 = ji6Var;
                                switch (b3) {
                                    case 0:
                                        ji6Var2.r.a();
                                        break;
                                    case 1:
                                        ji6Var2.g();
                                        break;
                                    default:
                                        ji6Var2.d();
                                        break;
                                }
                            }
                        }, qo6.M0(2131745584, null), !ji6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -an.M(8.0f), an.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!ji6Var.y && ji6Var.K) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(qo6.M0(2131751258, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, tzg.o(-1, 48));
                            c8Var2.setOnClickListener(new bi6(ji6Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(qo6.M0(2131750352, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, tzg.o(-1, 48));
                        c8Var3.setOnClickListener(new bi6(ji6Var, (byte) 1));
                        if (!ji6Var.J) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(qo6.M0(2131745584, null), R.drawable.msg_delete, null);
                            int i5 = ord.j7;
                            c8Var4.d(ord.v0(null, i5, false), ord.v0(null, i5, false));
                            c8Var4.setOnClickListener(new bi6(ji6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, tzg.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = d01Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : d01Var3.c;
                        if (overlayContainerView != null) {
                            ji6.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            ya1 ya1Var = new ya1(ji6Var, context3, overlayContainerView, (byte) 11);
                            jb jbVar = new jb(ya1Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(ya1Var, tzg.c(-1.0f, -1));
                            ya1Var.setAlpha(0.0f);
                            ya1Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            ji6Var.s = o8Var;
                            o8Var.setOnDismissListener(new mm4(ji6Var, ya1Var, overlayContainerView, jbVar, (byte) 1));
                            ji6Var.s.setOutsideTouchable(true);
                            ji6Var.s.setFocusable(true);
                            ji6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            ji6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            ji6Var.s.setInputMethodMode(2);
                            ji6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ci6(ji6Var, (byte) 0));
                            if (an.S1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            ji6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - an.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                hu6 hu6Var = (hu6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                y66 K2 = y66.K(hu6Var.w, hu6Var.a);
                K2.b(R.drawable.msg_help, qo6.M0(2131745035, null), new oi5((Object) hu6Var, str2, (Serializable) str3, (Object) str4, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                roa roaVar = (roa) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    roaVar.run();
                    break;
                }
                break;
            case 14:
                an8 an8Var = (an8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ewb ewbVar = (ewb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                fn8 fn8Var = an8Var.x;
                an8 an8Var2 = fn8Var.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                }
                storyItem.dialogId = fn8Var.f1;
                storyItem.messageId = storyItem.id;
                vh7 vh7Var3 = new vh7(fn8Var.g2, storyItem);
                vh7Var3.s0(false);
                ewbVar.L(new zm8(chat.id, vh7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                dv1 dv1Var = (dv1) this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g3(emojiStatus, user, dv1Var);
                break;
            case 16:
                nb9 nb9Var = (nb9) this.c;
                jgb jgbVar = (jgb) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                ihe iheVar = (ihe) this.b;
                ArrayList i6 = jgbVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        savedStarGift = null;
                    } else if (((TL_stars.SavedStarGift) i6.get(i7)).gift.id == nb9Var.k1) {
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
                    ArrayList arrayList4 = jgbVar.l;
                    arrayList4.removeAll(i6);
                    if (jgbVar.e && !jgbVar.c) {
                        Collections.sort(arrayList4, new rfa((byte) 12));
                    }
                    arrayList4.addAll(0, i6);
                    e38.f(jgbVar.a).k(e38.M3, Long.valueOf(jgbVar.b), jgbVar);
                    jgbVar.q();
                    nb9Var.dismiss();
                    ((x51) iheVar.run()).I(R.raw.ic_pin, qo6.a0(null, null, 2131749908, geb.s1(savedStarGift2.gift)), qo6.a0(null, null, 2131749909, geb.s1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 17:
                zp5 zp5Var = (zp5) this.c;
                x0 x0Var = (x0) this.d;
                y66 J = y66.J(zp5Var.c, (krd) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(an.M(12.0f), an.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                ((VideoAds) this.c).lambda$show$7((y66) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 19:
                Activity activity = (Activity) this.c;
                krd krdVar4 = (krd) this.d;
                lse lseVar = (lse) this.e;
                d01 d01Var4 = (d01) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar4, activity);
                alertDialog$Builder.a.V = qo6.M0(2131742581, null);
                alertDialog$Builder.a.X = qo6.M0(2131742582, null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new ire(lseVar, d01Var4, (byte) 2));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 20:
                z71 z71Var2 = (z71) this.c;
                qhe qheVar = (qhe) this.d;
                d01 d01Var5 = (d01) this.e;
                krd krdVar5 = (krd) this.b;
                z71Var2.setLoading(true);
                qheVar.a(new ewe(z71Var2, d01Var5, krdVar5, c2 == true ? 1 : 0));
                break;
            case 21:
                j0f j0fVar = (j0f) this.c;
                krd krdVar6 = (krd) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                krd krdVar7 = j0fVar.a;
                if (!TextUtils.isEmpty(j0fVar.s) && j0fVar.r != null) {
                    df[] dfVarArr = new df[1];
                    LinearLayout linearLayout = new LinearLayout(j0fVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                    TLRPC.User user2 = j0fVar.r;
                    if (user2 != null) {
                        String l = zfe.l(user2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(j0fVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        vg0 vg0Var = new vg0(j0fVar.getContext());
                        vg0Var.setRoundRadius(an.M(15.0f));
                        je0 je0Var = new je0((krd) null);
                        je0Var.q(j0fVar.r);
                        vg0Var.g(j0fVar.r, je0Var);
                        linearLayout2.addView(vg0Var, tzg.r(30, 30, 16));
                        TextView textView = new TextView(j0fVar.getContext());
                        int i8 = ord.A6;
                        qsd.X(textView, i8, krdVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(qo6.a0(null, null, 2131742310, l));
                        textView.setTypeface(an.o());
                        textView.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        linearLayout2.addView(textView, tzg.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, tzg.r(-1, -2, 55));
                        pj6 pj6Var = new pj6(j0fVar.getContext(), null);
                        qsd.X(pj6Var, i8, krdVar6);
                        qsd.G(pj6Var, ord.Rc, krdVar6);
                        pj6Var.setTextSize(1, 16.0f);
                        pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        pj6Var.setText(an.S2(qo6.a0(null, null, 2131742643, zfe.r(j0fVar.r)), -1, 0, new lse(dfVarArr, runnable, (byte) 24), null));
                        linearLayout.addView(pj6Var, tzg.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(j0fVar.getContext());
                    frameLayout2.setPadding(an.M(f2), 0, an.M(f2), 0);
                    TextView textView2 = new TextView(j0fVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    qsd.X(textView2, ord.A6, krdVar6);
                    textView2.setText(yze.i0(j0fVar.s));
                    textView2.setPadding(an.M(10.0f), an.M(12.0f), an.M(10.0f), an.M(12.0f));
                    textView2.setTypeface(an.r1("fonts/rmono.ttf"));
                    int i9 = ord.U6;
                    int u0 = ord.u0(i9, krdVar7);
                    int u02 = ord.u0(i9, krdVar7);
                    int i10 = ord.c6;
                    e4a X = ord.X(u0, ord.s(u02, ord.u0(i10, krdVar7)), 10, 10);
                    msd M = qsd.M(i9);
                    msd p = qsd.p(i9, i10);
                    textView2.setBackground(X);
                    qsd.j(textView2, X, M, p, krdVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, tzg.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, tzg.t(-1, -2, 55, 0, 14, 0, 0));
                    m6h.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new l75(j0fVar, dfVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, krdVar6, j0fVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                    dfVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                z71 z71Var3 = (z71) this.c;
                xze xzeVar = (xze) this.d;
                lz7 lz7Var = (lz7) this.e;
                krd krdVar8 = (krd) this.b;
                if (!z71Var3.U) {
                    z71Var3.setLoading(true);
                    xzeVar.a(new mn7((Object) z71Var3, (Object) lz7Var, (Object) krdVar8, (byte) 23));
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
