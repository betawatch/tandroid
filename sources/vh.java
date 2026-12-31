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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vh(x80 x80Var, Context context, int i, wue wueVar, w80 w80Var) {
        this.a = (byte) 3;
        this.c = x80Var;
        this.d = context;
        this.e = wueVar;
        this.b = w80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        etc etcVar;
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
                zz8 zz8Var = (zz8) this.e;
                jt2 jt2Var = (jt2) this.b;
                zz8Var.a.u0(fkVar.getValue() + 1, (gkVar.getValue() + 1) * 60, zz8Var.b);
                ((sy0) jt2Var.b).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                ck ckVar = (ck) this.d;
                qk qkVar = (qk) this.e;
                jt2 jt2Var2 = (jt2) this.b;
                qkVar.B(iArr[ckVar.getValue()], 0, true);
                ((sy0) jt2Var2.b).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                hk hkVar = (hk) this.d;
                qk qkVar2 = (qk) this.e;
                jt2 jt2Var3 = (jt2) this.b;
                qkVar2.B(iArr2[hkVar.getValue()] * 60, 0, true);
                ((sy0) jt2Var3.b).z0.run();
                break;
            case 3:
                x80 x80Var = (x80) this.c;
                Context context = (Context) this.d;
                wue wueVar = (wue) this.e;
                w80 w80Var = (w80) this.b;
                x80Var.x();
                sk.k(context, wueVar, new l0(w80Var, (byte) 28));
                break;
            case 4:
                bq0 bq0Var = (bq0) this.c;
                wu1 wu1Var = (wu1) this.d;
                z77 z77Var = (z77) this.e;
                String str = (String) this.b;
                wu1Var.ja(z77Var, false, false);
                j4h.t(bq0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, gg7.w1(zhf.w0).r4.S2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                tu0 tu0Var = (tu0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                k61 k61Var = (k61) this.b;
                strArr[0] = tu0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    su0 su0Var = (su0) obj;
                    su0Var.b.a(TextUtils.equals(su0Var.a, strArr[0]), true);
                }
                k61Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                nv0 nv0Var = (nv0) this.d;
                String[] strArr2 = (String[]) this.e;
                sy0 sy0Var = (sy0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    nv0Var.a(strArr2[0]);
                }
                sy0Var.dismiss();
                break;
            case 7:
                sy0 sy0Var2 = (sy0) this.c;
                wue wueVar2 = (wue) this.d;
                ImageView imageView = (ImageView) this.e;
                cv cvVar = (cv) this.b;
                wx5 I = wx5.I(sy0Var2.c, wueVar2, imageView);
                I.b(R.drawable.menu_link_revoke, rf6.M0(2131749119, null), cvVar, false);
                I.q0 = true;
                I.d0(0.0f, -pm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                x87 x87Var = (x87) this.e;
                w97 w97Var = (w97) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((z77) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                x87Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    w97Var.d((z77) arrayList2.get(0));
                }
                w97Var.n(!chatActivityEnterView.F8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                u77 u77Var = (u77) this.d;
                z77 z77Var2 = (z77) this.e;
                w97 w97Var2 = (w97) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (u77Var != null) {
                    ArrayList arrayList3 = u77Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((z77) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    u77Var.a();
                } else {
                    z77Var2.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.w0();
                w97Var2.f(true);
                chatActivityEnterView2.F8 = false;
                break;
            case 10:
                s12 s12Var = (s12) this.c;
                Context context2 = (Context) this.d;
                c8 c8Var = (c8) this.e;
                wue wueVar3 = (wue) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    n2b.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new ye2((Object) s12Var, (Object) c8Var, (byte) 10), wueVar3);
                    break;
                }
                break;
            case 11:
                final w86 w86Var = (w86) this.c;
                sy0 sy0Var3 = (sy0) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = w86Var.M;
                FrameLayout frameLayout = w86Var.n;
                ImageView imageView2 = w86Var.d;
                if (w86Var.s == null) {
                    if (sy0Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        wx5 K = wx5.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, rf6.M0(2131751258, null), new Runnable() { // from class: s86
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                w86 w86Var2 = w86Var;
                                switch (b3) {
                                    case 0:
                                        w86Var2.r.a();
                                        break;
                                    case 1:
                                        w86Var2.g();
                                        break;
                                    default:
                                        w86Var2.d();
                                        break;
                                }
                            }
                        }, !w86Var.y && w86Var.K);
                        String M0 = rf6.M0(2131750352, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: s86
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                w86 w86Var2 = w86Var;
                                switch (b3) {
                                    case 0:
                                        w86Var2.r.a();
                                        break;
                                    case 1:
                                        w86Var2.g();
                                        break;
                                    default:
                                        w86Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: s86
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                w86 w86Var2 = w86Var;
                                switch (b3) {
                                    case 0:
                                        w86Var2.r.a();
                                        break;
                                    case 1:
                                        w86Var2.g();
                                        break;
                                    default:
                                        w86Var2.d();
                                        break;
                                }
                            }
                        }, rf6.M0(2131745551, null), !w86Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -pm.M(8.0f), pm.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!w86Var.y && w86Var.K) {
                            c8 c8Var2 = new c8(context3, true, false);
                            c8Var2.k(rf6.M0(2131751258, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, g2i.o(-1, 48));
                            c8Var2.setOnClickListener(new p86(w86Var, (byte) 0));
                        }
                        c8 c8Var3 = new c8(context3, true, false);
                        c8Var3.k(rf6.M0(2131750352, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, g2i.o(-1, 48));
                        c8Var3.setOnClickListener(new p86(w86Var, (byte) 1));
                        if (!w86Var.J) {
                            c8 c8Var4 = new c8(context3, false, true);
                            c8Var4.k(rf6.M0(2131745551, null), R.drawable.msg_delete, null);
                            int i5 = ave.j7;
                            c8Var4.d(ave.v0(null, i5, false), ave.v0(null, i5, false));
                            c8Var4.setOnClickListener(new p86(w86Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, g2i.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = sy0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : sy0Var3.c;
                        if (overlayContainerView != null) {
                            w86.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            i91 i91Var = new i91((Object) w86Var, context3, (Object) overlayContainerView, (byte) 11);
                            jb jbVar = new jb(i91Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                            overlayContainerView.addView(i91Var, g2i.c(-1.0f, -1));
                            i91Var.setAlpha(0.0f);
                            i91Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            w86Var.s = o8Var;
                            o8Var.setOnDismissListener(new rg4(w86Var, i91Var, overlayContainerView, jbVar, (byte) 1));
                            w86Var.s.setOutsideTouchable(true);
                            w86Var.s.setFocusable(true);
                            w86Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            w86Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            w86Var.s.setInputMethodMode(2);
                            w86Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new q86(w86Var, b2));
                            if (pm.S1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            w86Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pm.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                dl6 dl6Var = (dl6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                wx5 K2 = wx5.K(dl6Var.w, dl6Var.a);
                K2.b(R.drawable.msg_help, rf6.M0(2131745002, null), new tb5((Object) dl6Var, str2, (Serializable) str3, (Object) str4, (byte) 19), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                oaa oaaVar = (oaa) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    oaaVar.run();
                    break;
                }
                break;
            case 14:
                sb8 sb8Var = (sb8) this.c;
                e0d e0dVar = (e0d) this.d;
                efb efbVar = (efb) this.e;
                iqb iqbVar = (iqb) this.b;
                xb8 xb8Var = sb8Var.x;
                sb8 sb8Var2 = xb8Var.X0;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                }
                e0dVar.dialogId = xb8Var.f1;
                e0dVar.messageId = e0dVar.id;
                z77 z77Var3 = new z77(xb8Var.g2, e0dVar);
                z77Var3.s0(false);
                efbVar.L(new rb8(iqbVar.id, z77Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                rwb rwbVar = (rwb) this.d;
                s8d s8dVar = (s8d) this.e;
                ts1 ts1Var = (ts1) this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g3(rwbVar, s8dVar, ts1Var);
                break;
            case 16:
                ez8 ez8Var = (ez8) this.c;
                c0b c0bVar = (c0b) this.d;
                etc etcVar2 = (etc) this.e;
                qjf qjfVar = (qjf) this.b;
                ArrayList i6 = c0bVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        etcVar = null;
                        i = -1;
                    } else if (((etc) i6.get(i7)).gift.id == ez8Var.k1) {
                        etcVar = (etc) i6.get(i7);
                        i = i7;
                    } else {
                        i7++;
                    }
                }
                if (etcVar != null) {
                    etcVar.pinned_to_top = false;
                    i6.set(i, etcVar2);
                    etcVar2.pinned_to_top = true;
                    ArrayList arrayList4 = c0bVar.l;
                    arrayList4.removeAll(i6);
                    if (c0bVar.e && !c0bVar.c) {
                        Collections.sort(arrayList4, new mx9((byte) 16));
                    }
                    arrayList4.addAll(0, i6);
                    ws7.f(c0bVar.a).k(ws7.M3, Long.valueOf(c0bVar.b), c0bVar);
                    c0bVar.q();
                    ez8Var.dismiss();
                    ((j41) qjfVar.run()).I(R.raw.ic_pin, rf6.a0(null, null, 2131749908, zxa.t1(etcVar2.gift)), rf6.a0(null, null, 2131749909, zxa.t1(etcVar.gift))).j();
                    break;
                }
                break;
            case 17:
                lh5 lh5Var = (lh5) this.c;
                x0 x0Var = (x0) this.d;
                wx5 J = wx5.J(lh5Var.c, (wue) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(pm.M(12.0f), pm.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                maf mafVar = (maf) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                String str7 = (String) this.e;
                String str8 = (String) this.b;
                paf pafVar = mafVar.r;
                oaf oafVar = pafVar.G1;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                if (!TextUtils.equals(str7, str8)) {
                    View view2 = oafVar.d;
                    if (view2 == pafVar.x1 || view2 == pafVar.r1) {
                        pafVar.u1 = pafVar.t1;
                    }
                    iaf iafVar = mafVar.f;
                    pafVar.t1 = str8;
                    iafVar.setText(paf.A0(paf.H0(str8, null, null)));
                    oafVar.D(pafVar.p1 != null ? pafVar.q1 : pafVar.w1);
                    paf.P0(pafVar.t1);
                    pafVar.U0();
                    break;
                }
                break;
            case 19:
                ((VideoAds) this.c).lambda$show$7((wx5) this.d, (cwc) this.e, (Context) this.b, view);
                break;
            case 20:
                Activity activity = (Activity) this.c;
                wue wueVar4 = (wue) this.d;
                psf psfVar = (psf) this.e;
                sy0 sy0Var4 = (sy0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar4, activity);
                alertDialog$Builder.a.V = rf6.M0(2131742544, null);
                alertDialog$Builder.a.X = rf6.M0(2131742545, null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new vtf(psfVar, sy0Var4, b));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 21:
                k61 k61Var2 = (k61) this.c;
                yjf yjfVar = (yjf) this.d;
                sy0 sy0Var5 = (sy0) this.e;
                wue wueVar5 = (wue) this.b;
                k61Var2.setLoading(true);
                yjfVar.a(new oyf(k61Var2, sy0Var5, wueVar5, c2 == true ? 1 : 0));
                break;
            case 22:
                n2g n2gVar = (n2g) this.c;
                wue wueVar6 = (wue) this.d;
                Runnable runnable2 = (Runnable) this.e;
                Runnable runnable3 = (Runnable) this.b;
                wue wueVar7 = n2gVar.a;
                if (!TextUtils.isEmpty(n2gVar.s) && n2gVar.r != null) {
                    bf[] bfVarArr = new bf[1];
                    LinearLayout linearLayout = new LinearLayout(n2gVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                    s8d s8dVar2 = n2gVar.r;
                    if (s8dVar2 != null) {
                        String l = iif.l(s8dVar2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(n2gVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        wf0 wf0Var = new wf0(n2gVar.getContext());
                        wf0Var.setRoundRadius(pm.M(15.0f));
                        nd0 nd0Var = new nd0((wue) null);
                        nd0Var.p(n2gVar.r);
                        wf0Var.g(n2gVar.r, nd0Var);
                        linearLayout2.addView(wf0Var, g2i.r(30, 30, 16));
                        TextView textView = new TextView(n2gVar.getContext());
                        int i8 = ave.A6;
                        bwe.X(textView, i8, wueVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(rf6.a0(null, null, 2131742273, l));
                        textView.setTypeface(pm.o());
                        textView.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        linearLayout2.addView(textView, g2i.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, g2i.r(-1, -2, 55));
                        aa6 aa6Var = new aa6(n2gVar.getContext(), null);
                        bwe.X(aa6Var, i8, wueVar6);
                        bwe.G(aa6Var, ave.Rc, wueVar6);
                        aa6Var.setTextSize(1, 16.0f);
                        aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        aa6Var.setText(pm.S2(rf6.a0(null, null, 2131742606, iif.r(n2gVar.r)), -1, 0, new psf(bfVarArr, runnable2, (byte) 28), null));
                        linearLayout.addView(aa6Var, g2i.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(n2gVar.getContext());
                    frameLayout2.setPadding(pm.M(f2), 0, pm.M(f2), 0);
                    TextView textView2 = new TextView(n2gVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    bwe.X(textView2, ave.A6, wueVar6);
                    textView2.setText(c2g.f0(n2gVar.s));
                    textView2.setPadding(pm.M(10.0f), pm.M(12.0f), pm.M(10.0f), pm.M(12.0f));
                    textView2.setTypeface(pm.r1("fonts/rmono.ttf"));
                    int i9 = ave.U6;
                    int u0 = ave.u0(i9, wueVar7);
                    int u02 = ave.u0(i9, wueVar7);
                    int i10 = ave.c6;
                    rq9 X = ave.X(u0, ave.s(u02, ave.u0(i10, wueVar7)), 10, 10);
                    xve M = bwe.M(i9);
                    xve p = bwe.p(i9, i10);
                    textView2.setBackground(X);
                    bwe.j(textView2, X, M, p, wueVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, g2i.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, g2i.t(-1, -2, 55, 0, 14, 0, 0));
                    u8i.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new v05(n2gVar, bfVarArr, runnable3, (byte) 27));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wueVar6, n2gVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                    bfVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                k61 k61Var3 = (k61) this.c;
                b2g b2gVar = (b2g) this.d;
                ep7 ep7Var = (ep7) this.e;
                wue wueVar8 = (wue) this.b;
                if (!k61Var3.U) {
                    k61Var3.setLoading(true);
                    b2gVar.a(new av6((Object) k61Var3, (Object) ep7Var, (Object) wueVar8, (byte) 26));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vh(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
