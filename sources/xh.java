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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xh(w80 w80Var, Context context, int i, ave aveVar, v80 v80Var) {
        this.a = (byte) 3;
        this.c = w80Var;
        this.d = context;
        this.e = aveVar;
        this.b = v80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        btc btcVar;
        int i;
        float f2;
        final byte b = 2;
        char c = 1;
        char c2 = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                fk fkVar = (fk) this.c;
                gk gkVar = (gk) this.d;
                rw8 rw8Var = (rw8) this.e;
                t25 t25Var = (t25) this.b;
                rw8Var.a.v0(fkVar.getValue() + 1, (gkVar.getValue() + 1) * 60, rw8Var.b);
                ((ny0) t25Var.a).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                ck ckVar = (ck) this.d;
                qk qkVar = (qk) this.e;
                t25 t25Var2 = (t25) this.b;
                qkVar.y(iArr[ckVar.getValue()], 0, true);
                ((ny0) t25Var2.a).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                hk hkVar = (hk) this.d;
                qk qkVar2 = (qk) this.e;
                t25 t25Var3 = (t25) this.b;
                qkVar2.y(iArr2[hkVar.getValue()] * 60, 0, true);
                ((ny0) t25Var3.a).z0.run();
                break;
            case 3:
                w80 w80Var = (w80) this.c;
                Context context = (Context) this.d;
                ave aveVar = (ave) this.e;
                v80 v80Var = (v80) this.b;
                w80Var.p();
                sk.k(context, aveVar, new l0(v80Var, (byte) 28));
                break;
            case 4:
                yp0 yp0Var = (yp0) this.c;
                ku1 ku1Var = (ku1) this.d;
                n57 n57Var = (n57) this.e;
                String str = (String) this.b;
                ku1Var.ja(n57Var, false, false);
                i4h.t(yp0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, rd7.w1(yhf.w0).r4.S2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                qu0 qu0Var = (qu0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                e61 e61Var = (e61) this.b;
                strArr[0] = qu0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    pu0 pu0Var = (pu0) obj;
                    pu0Var.b.a(TextUtils.equals(pu0Var.a, strArr[0]), true);
                }
                e61Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                jv0 jv0Var = (jv0) this.d;
                String[] strArr2 = (String[]) this.e;
                ny0 ny0Var = (ny0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    jv0Var.a(strArr2[0]);
                }
                ny0Var.dismiss();
                break;
            case 7:
                ny0 ny0Var2 = (ny0) this.c;
                ave aveVar2 = (ave) this.d;
                ImageView imageView = (ImageView) this.e;
                cv cvVar = (cv) this.b;
                uv5 I = uv5.I(ny0Var2.c, aveVar2, imageView);
                I.b(R.drawable.menu_link_revoke, md6.M0(2131749119, null), cvVar, false);
                I.q0 = true;
                I.d0(0.0f, -pm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                j67 j67Var = (j67) this.e;
                h77 h77Var = (h77) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((n57) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                j67Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    h77Var.d((n57) arrayList2.get(0));
                }
                h77Var.n(!chatActivityEnterView.F8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                i57 i57Var = (i57) this.d;
                n57 n57Var2 = (n57) this.e;
                h77 h77Var2 = (h77) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (i57Var != null) {
                    ArrayList arrayList3 = i57Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((n57) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    i57Var.a();
                } else {
                    n57Var2.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                h77Var2.f(true);
                chatActivityEnterView2.F8 = false;
                break;
            case 10:
                f12 f12Var = (f12) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                ave aveVar3 = (ave) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    oxa.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new de2((Object) f12Var, (Object) c8Var, (byte) 10), aveVar3);
                    break;
                }
                break;
            case 11:
                final s66 s66Var = (s66) this.c;
                ny0 ny0Var3 = (ny0) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = s66Var.M;
                FrameLayout frameLayout = s66Var.n;
                ImageView imageView2 = s66Var.d;
                if (s66Var.s == null) {
                    if (ny0Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        uv5 K = uv5.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, md6.M0(2131751258, null), new Runnable() { // from class: o66
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                s66 s66Var2 = s66Var;
                                switch (b3) {
                                    case 0:
                                        s66Var2.r.p();
                                        break;
                                    case 1:
                                        s66Var2.g();
                                        break;
                                    default:
                                        s66Var2.d();
                                        break;
                                }
                            }
                        }, !s66Var.y && s66Var.K);
                        String M0 = md6.M0(2131750352, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: o66
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                s66 s66Var2 = s66Var;
                                switch (b3) {
                                    case 0:
                                        s66Var2.r.p();
                                        break;
                                    case 1:
                                        s66Var2.g();
                                        break;
                                    default:
                                        s66Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: o66
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                s66 s66Var2 = s66Var;
                                switch (b3) {
                                    case 0:
                                        s66Var2.r.p();
                                        break;
                                    case 1:
                                        s66Var2.g();
                                        break;
                                    default:
                                        s66Var2.d();
                                        break;
                                }
                            }
                        }, md6.M0(2131745551, null), !s66Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -pm.M(8.0f), pm.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!s66Var.y && s66Var.K) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(md6.M0(2131751258, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, f2i.o(-1, 48));
                            c8Var2.setOnClickListener(new l66(s66Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(md6.M0(2131750352, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, f2i.o(-1, 48));
                        c8Var3.setOnClickListener(new l66(s66Var, (byte) 1));
                        if (!s66Var.J) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(md6.M0(2131745551, null), R.drawable.msg_delete, null);
                            int i5 = eve.j7;
                            c8Var4.d(eve.v0(null, i5, false), eve.v0(null, i5, false));
                            c8Var4.setOnClickListener(new l66(s66Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, f2i.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = ny0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : ny0Var3.c;
                        if (overlayContainerView != null) {
                            s66.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            c91 c91Var = new c91((Object) s66Var, context3, (Object) overlayContainerView, (byte) 11);
                            jb jbVar = new jb(c91Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(c91Var, f2i.c(-1.0f, -1));
                            c91Var.setAlpha(0.0f);
                            c91Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            s66Var.s = o8Var;
                            o8Var.setOnDismissListener(new ye4(s66Var, c91Var, overlayContainerView, jbVar, (byte) 1));
                            s66Var.s.setOutsideTouchable(true);
                            s66Var.s.setFocusable(true);
                            s66Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            s66Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            s66Var.s.setInputMethodMode(2);
                            s66Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new m66(s66Var, b2));
                            if (pm.S1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            s66Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pm.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                zi6 zi6Var = (zi6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                uv5 K2 = uv5.K(zi6Var.w, zi6Var.a);
                K2.b(R.drawable.msg_help, md6.M0(2131745002, null), new x95((Object) zi6Var, str2, (Serializable) str3, (Object) str4, (byte) 19), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                d6a d6aVar = (d6a) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    d6aVar.run();
                    break;
                }
                break;
            case 14:
                a98 a98Var = (a98) this.c;
                i0d i0dVar = (i0d) this.d;
                v9b v9bVar = (v9b) this.e;
                jlb jlbVar = (jlb) this.b;
                f98 f98Var = a98Var.x;
                a98 a98Var2 = f98Var.X0;
                if (a98Var2 != null) {
                    a98Var2.a();
                }
                i0dVar.dialogId = f98Var.f1;
                i0dVar.messageId = i0dVar.id;
                n57 n57Var3 = new n57(f98Var.g2, i0dVar);
                n57Var3.s0(false);
                v9bVar.L(new z88(jlbVar.id, n57Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                xtb xtbVar = (xtb) this.d;
                w8d w8dVar = (w8d) this.e;
                ks1 ks1Var = (ks1) this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g3(xtbVar, w8dVar, ks1Var);
                break;
            case 16:
                wv8 wv8Var = (wv8) this.c;
                eva evaVar = (eva) this.d;
                btc btcVar2 = (btc) this.e;
                pjf pjfVar = (pjf) this.b;
                ArrayList i6 = evaVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        btcVar = null;
                        i = -1;
                    } else if (((btc) i6.get(i7)).gift.id == wv8Var.k1) {
                        btcVar = (btc) i6.get(i7);
                        i = i7;
                    } else {
                        i7++;
                    }
                }
                if (btcVar != null) {
                    btcVar.pinned_to_top = false;
                    i6.set(i, btcVar2);
                    btcVar2.pinned_to_top = true;
                    ArrayList arrayList4 = evaVar.l;
                    arrayList4.removeAll(i6);
                    if (evaVar.e && !evaVar.c) {
                        Collections.sort(arrayList4, new et9((byte) 16));
                    }
                    arrayList4.addAll(0, i6);
                    jq7.f(evaVar.a).k(jq7.M3, Long.valueOf(evaVar.b), evaVar);
                    evaVar.q();
                    wv8Var.dismiss();
                    ((d41) pjfVar.run()).I(R.raw.ic_pin, md6.a0(null, null, 2131749908, bta.t1(btcVar2.gift)), md6.a0(null, null, 2131749909, bta.t1(btcVar.gift))).j();
                    break;
                }
                break;
            case 17:
                pf5 pf5Var = (pf5) this.c;
                x0 x0Var = (x0) this.d;
                uv5 J = uv5.J(pf5Var.c, (ave) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(pm.M(12.0f), pm.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                naf nafVar = (naf) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                String str7 = (String) this.e;
                String str8 = (String) this.b;
                qaf qafVar = nafVar.r;
                paf pafVar = qafVar.G1;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                if (!TextUtils.equals(str7, str8)) {
                    View view2 = pafVar.d;
                    if (view2 == qafVar.x1 || view2 == qafVar.r1) {
                        qafVar.u1 = qafVar.t1;
                    }
                    jaf jafVar = nafVar.f;
                    qafVar.t1 = str8;
                    jafVar.setText(qaf.B0(qaf.H0(str8, null, null)));
                    pafVar.D(qafVar.p1 != null ? qafVar.q1 : qafVar.w1);
                    qaf.P0(qafVar.t1);
                    qafVar.U0();
                    break;
                }
                break;
            case 19:
                ((VideoAds) this.c).lambda$show$7((uv5) this.d, (zvc) this.e, (Context) this.b, view);
                break;
            case 20:
                Activity activity = (Activity) this.c;
                ave aveVar4 = (ave) this.d;
                nsf nsfVar = (nsf) this.e;
                ny0 ny0Var4 = (ny0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar4, activity);
                alertDialog$Builder.a.V = md6.M0(2131742482, null);
                alertDialog$Builder.a.X = md6.M0(2131742483, null);
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new ttf(nsfVar, ny0Var4, b));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 21:
                e61 e61Var2 = (e61) this.c;
                xjf xjfVar = (xjf) this.d;
                ny0 ny0Var5 = (ny0) this.e;
                ave aveVar5 = (ave) this.b;
                e61Var2.setLoading(true);
                xjfVar.a(new lyf(e61Var2, ny0Var5, aveVar5, c2 == true ? 1 : 0));
                break;
            case 22:
                k2g k2gVar = (k2g) this.c;
                ave aveVar6 = (ave) this.d;
                Runnable runnable2 = (Runnable) this.e;
                Runnable runnable3 = (Runnable) this.b;
                ave aveVar7 = k2gVar.a;
                if (!TextUtils.isEmpty(k2gVar.s) && k2gVar.r != null) {
                    bf[] bfVarArr = new bf[1];
                    LinearLayout linearLayout = new LinearLayout(k2gVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                    w8d w8dVar2 = k2gVar.r;
                    if (w8dVar2 != null) {
                        String l = hif.l(w8dVar2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(k2gVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        vf0 vf0Var = new vf0(k2gVar.getContext());
                        vf0Var.setRoundRadius(pm.M(15.0f));
                        md0 md0Var = new md0((ave) null);
                        md0Var.p(k2gVar.r);
                        vf0Var.h(k2gVar.r, md0Var);
                        linearLayout2.addView(vf0Var, f2i.r(30, 30, 16));
                        TextView textView = new TextView(k2gVar.getContext());
                        int i8 = eve.A6;
                        fwe.X(textView, i8, aveVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(md6.a0(null, null, 2131742211, l));
                        textView.setTypeface(pm.o());
                        textView.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        linearLayout2.addView(textView, f2i.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, f2i.r(-1, -2, 55));
                        x76 x76Var = new x76(k2gVar.getContext(), null);
                        fwe.X(x76Var, i8, aveVar6);
                        fwe.G(x76Var, eve.Rc, aveVar6);
                        x76Var.setTextSize(1, 16.0f);
                        x76Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        x76Var.setText(pm.S2(md6.a0(null, null, 2131742544, hif.r(k2gVar.r)), -1, 0, new i2g(bfVarArr, runnable2, b2), null));
                        linearLayout.addView(x76Var, f2i.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(k2gVar.getContext());
                    frameLayout2.setPadding(pm.M(f2), 0, pm.M(f2), 0);
                    TextView textView2 = new TextView(k2gVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    fwe.X(textView2, eve.A6, aveVar6);
                    textView2.setText(y1g.g0(k2gVar.s));
                    textView2.setPadding(pm.M(10.0f), pm.M(12.0f), pm.M(10.0f), pm.M(12.0f));
                    textView2.setTypeface(pm.r1("fonts/rmono.ttf"));
                    int i9 = eve.U6;
                    int u0 = eve.u0(i9, aveVar7);
                    int u02 = eve.u0(i9, aveVar7);
                    int i10 = eve.c6;
                    km9 X = eve.X(u0, eve.s(u02, eve.u0(i10, aveVar7)), 10, 10);
                    bwe M = fwe.M(i9);
                    bwe p = fwe.p(i9, i10);
                    textView2.setBackground(X);
                    fwe.j(textView2, X, M, p, aveVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, f2i.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, f2i.t(-1, -2, 55, 0, 14, 0, 0));
                    bai.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new zy4(k2gVar, bfVarArr, runnable3, (byte) 27));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, aveVar6, k2gVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                    bfVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                e61 e61Var3 = (e61) this.c;
                x1g x1gVar = (x1g) this.d;
                qm7 qm7Var = (qm7) this.e;
                ave aveVar8 = (ave) this.b;
                if (!e61Var3.U) {
                    e61Var3.setLoading(true);
                    x1gVar.a(new rq6((Object) e61Var3, (Object) qm7Var, (Object) aveVar8, (byte) 26));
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
