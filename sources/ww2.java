// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ww2 implements Runnable {
    public final /* synthetic */ zw2 a;

    public ww2(zw2 zw2Var) {
        this.a = zw2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0d06  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        boolean z;
        int i3;
        String L0;
        int min;
        xw2 xw2Var;
        xw2 xw2Var2;
        q6c q6cVar;
        int i4;
        String str;
        boolean z2;
        int i5;
        pve pveVar;
        wx5 f1;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        zw2 zw2Var = this.a;
        en0 en0Var = zw2Var.t;
        if (zw2Var.w == null || zw2Var.m) {
            return;
        }
        zw2Var.R = true;
        xw2 xw2Var3 = zw2Var.l;
        if (xw2Var3 != null && (f1 = xw2Var3.f1(zw2Var.z)) != null) {
            f1.T(en0Var, u3h.k(zw2Var.c0), true);
            f1.t = false;
            f1.b0();
            f1.p = new p92(this, (byte) 20);
            ViewGroup viewGroup = f1.H;
            rw2 rw2Var = new rw2(this, viewGroup);
            zw2Var.k = rw2Var;
            rw2Var.e = true;
            rw2Var.c = (short) 150;
            rw2Var.g = true;
            rw2Var.setOutsideTouchable(true);
            zw2Var.k.setClippingEnabled(true);
            zw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            zw2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
            zw2Var.k.setInputMethodMode(2);
            zw2Var.k.getContentView().setFocusableInTouchMode(true);
            ut5 ut5Var = zw2Var.q;
            int min2 = (Math.min(zw2Var.z.getWidth(), zw2Var.z.getHeight() - (ut5Var.d + ut5Var.b)) - pm.M(40.0f)) / 2;
            int M = (int) ((pm.M(24.0f) - zw2Var.e) + ((int) (zw2Var.e + Math.max(r2 + min2 + (zw2Var.G != null ? pm.M(40.0f) : 0), ((zw2Var.z.getHeight() - r3) - zw2Var.I) / 2) + min2)));
            zw2Var.k.showAtLocation(zw2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                zw2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = zw2Var.e;
            if (f != 0.0f) {
                zw2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pw2
                    public final /* synthetic */ ww2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        ww2 ww2Var = this.b;
                        switch (b2) {
                            case 0:
                                zw2 zw2Var2 = ww2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw2Var2.g = floatValue;
                                float f2 = zw2Var2.f;
                                zw2Var2.e = of4.A(0.0f, f2, floatValue, f2);
                                zw2Var2.z.invalidate();
                                break;
                            case 1:
                                zw2 zw2Var3 = ww2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw2Var3.g = floatValue2;
                                float f3 = zw2Var3.f;
                                zw2Var3.e = of4.A(0.0f, f3, floatValue2, f3);
                                zw2Var3.z.invalidate();
                                break;
                            default:
                                zw2 zw2Var4 = ww2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw2Var4.g = floatValue3;
                                float f4 = zw2Var4.f;
                                zw2Var4.e = of4.A(0.0f, f4, floatValue3, f4);
                                zw2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(t43.f);
                ofFloat.start();
            }
            zw2Var.K = true;
            return;
        }
        byte b2 = 0;
        if (zw2Var.V != 3) {
            xw2 xw2Var4 = zw2Var.l;
            if (xw2Var4 != null) {
                hgc f2 = xw2Var4.f();
                toc n = zw2Var.l.n();
                if (f2 != null && f2.poll != null && n != null) {
                    uoc J1 = z77.J1(f2, n.option);
                    if (J1 != null && J1.voters > 0) {
                        z77.A(f2);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, zw2Var.c0, zw2Var.z.getContext());
            wue wueVar = null;
            cn0 c = en0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(u3h.k(zw2Var.c0));
            qp8.s(c, pm.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = zw2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                dpd dpdVar = zw2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (dpdVar == null) {
                    xw2 xw2Var5 = zw2Var.l;
                    if (xw2Var5 == null || !xw2Var5.z0()) {
                        if (zw2Var.l.h0()) {
                            c50.u(null, 2131745111, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        c50.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        c50.t(null, 2131745047, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                xw2 xw2Var6 = zw2Var.l;
                if (xw2Var6 == null || !xw2Var6.z0()) {
                    xw2 xw2Var7 = zw2Var.l;
                    arrayList.add(rf6.M0((xw2Var7 == null || !xw2Var7.p1()) ? 2131754363 : 2131744267, null));
                    xw2 xw2Var8 = zw2Var.l;
                    if (xw2Var8 != null && xw2Var8.p1()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b3 = 20;
                c8 c8Var = new c8(0, zw2Var.c0, zw2Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(rf6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(rf6.a0 ? 0 : pm.M(40.0f), 0, rf6.a0 ? pm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(zw2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(zw2Var.z.getContext());
                bwe.h(ave.A8, zw2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (zw2Var.w == null) {
                    pveVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new xzc());
                    cbe cbeVar = new cbe();
                    cbeVar.limit = 100;
                    ConnectionsManager.getInstance(zw2Var.r).sendRequest(cbeVar, new wo0(zw2Var, arrayList4, cbeVar, b3));
                    byte b4 = 4;
                    pveVar = new pve(zw2Var.w, wueVar, b4);
                    pveVar.setLayoutManager(new l86());
                    pveVar.i(new ys(arrayList4, b4));
                    pveVar.setAdapter(new st((Object) zw2Var, (Object) arrayList4, (byte) 3));
                }
                pveVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(zw2Var.z.getContext(), zw2Var.c0), g2i.o(-1, 8));
                bj bjVar = new bj(this, arrayList2, pveVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, zw2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(bjVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(pveVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - pm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new ap1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                ut5 ut5Var2 = zw2Var.q;
                int i8 = ut5Var2.d + ut5Var2.b;
                int min3 = ((int) (Math.min(zw2Var.z.getWidth(), zw2Var.z.getHeight() - i8) / 1.8f)) / 2;
                zw2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, g2i.d(-2, -2.0f, 49, 0.0f, (pm.M(84.0f) + ((int) ((zw2Var.e + Math.max(r0 + min3, ((zw2Var.z.getHeight() - i8) - zw2Var.I) / 2)) + min3))) / pm.p, 0.0f, 0.0f));
                zw2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-pm.M(12.0f));
                zw2Var.L.setAlpha(0.0f);
                zw2Var.L.setScaleX(0.8f);
                zw2Var.L.setScaleY(0.8f);
                zw2Var.L.setPivotY(0.0f);
                zw2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                zw2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43.h).start();
                if (zw2Var.P == null) {
                    k31 k31Var = new k31(zw2Var, zw2Var.z.getContext(), zhf.w0, zw2Var.c0);
                    zw2Var.P = k31Var;
                    k31Var.R0 = true;
                    k31Var.setPadding(0, pm.M(22.0f), 0, pm.M(22.0f));
                    zw2Var.P.setClipChildren(false);
                    zw2Var.P.setClipToPadding(false);
                    zw2Var.P.setVisibility(0);
                    zw2Var.P.setHint(rf6.M0(2131744266, null));
                    zw2Var.P.setBubbleOffset(-pm.M(105.0f));
                    zw2Var.P.setMiniBubblesOffset(-pm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(zw2Var.z.getContext());
                    zw2Var.Q = frameLayout2;
                    frameLayout2.addView(zw2Var.P, g2i.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    zw2Var.z.addView(zw2Var.Q, g2i.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                zw2Var.P.setSelectedEmojis(zw2Var.o);
                zw2Var.P.setDelegate(new mw2(zw2Var));
                zw2Var.P.m(null, null, false);
                zw2Var.Q.setScaleY(0.6f);
                zw2Var.Q.setScaleX(0.6f);
                zw2Var.Q.setAlpha(0.0f);
                pm.i3(new lw2(zw2Var, (byte) 2), 10L);
                zw2Var.K = true;
                zw2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                int i9 = 8;
                if (i2 != 0) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    if (i2 == 2 && zw2Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        if (zw2Var.l.v(zw2Var.V)) {
                            c50.r(2131745149, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        Boolean b22 = zw2Var.l.b2(zw2Var.W);
                        if (b22 != null) {
                            if (b22.booleanValue()) {
                                c50.r(2131745069, arrayList5, arrayList7, valueOf);
                                arrayList6.add(1);
                            } else {
                                c50.r(2131745819, arrayList5, arrayList7, valueOf);
                                arrayList6.add(2);
                            }
                        }
                        if (zw2Var.l.H0(zw2Var.W)) {
                            arrayList5.add(rf6.L0(2131751687));
                            arrayList7.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList6.add(3);
                        }
                        if (zw2Var.l.V1(zw2Var.W)) {
                            c50.r(2131745842, arrayList5, arrayList7, valueOf5);
                            arrayList6.add(4);
                        }
                        boolean D0 = cw6.e0(zw2Var.r).D0(zw2Var.W);
                        if (!z77.T2(zw2Var.W) && !z77.S3(zw2Var.W)) {
                            if (D0) {
                                L0 = rf6.L0(2131751461);
                            } else if (cw6.e0(zw2Var.r).v() && z77.I4(zw2Var.W)) {
                                L0 = rf6.L0(2131754367);
                            }
                            arrayList5.add(L0);
                            arrayList7.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList6.add(5);
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        zw2Var.K = true;
                        zw2Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        qw2 qw2Var = new qw2(this, arrayList6, D0);
                        boolean a = zw2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            c8 c3 = t7.c(!a && i11 == 0, i11 == arrayList5.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, zw2Var.c0);
                            if (((Integer) arrayList6.get(i11)).intValue() == 4) {
                                c3.c(ave.k7, ave.j7);
                            }
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(qw2Var);
                            i11++;
                        }
                        uw2 uw2Var = new uw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        zw2Var.k = uw2Var;
                        uw2Var.e = true;
                        uw2Var.c = (short) 150;
                        uw2Var.g = true;
                        uw2Var.setOutsideTouchable(true);
                        zw2Var.k.setClippingEnabled(true);
                        zw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        zw2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                        zw2Var.k.setInputMethodMode(2);
                        zw2Var.k.getContentView().setFocusableInTouchMode(true);
                        ut5 ut5Var3 = zw2Var.q;
                        int min4 = (Math.min(zw2Var.z.getWidth(), zw2Var.z.getHeight() - (ut5Var3.d + ut5Var3.b)) - pm.M(40.0f)) / 2;
                        int M2 = (int) ((pm.M(24.0f) - zw2Var.e) + ((int) (zw2Var.e + Math.max(r0 + min4 + (zw2Var.G != null ? pm.M(40.0f) : 0), ((zw2Var.z.getHeight() - r2) - zw2Var.I) / 2) + min4)));
                        zw2Var.k.showAtLocation(zw2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            zw2Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f3 = zw2Var.e;
                        if (f3 != 0.0f) {
                            zw2Var.f = f3;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pw2
                                public final /* synthetic */ ww2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b23 = b5;
                                    ww2 ww2Var = this.b;
                                    switch (b23) {
                                        case 0:
                                            zw2 zw2Var2 = ww2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            zw2Var2.g = floatValue;
                                            float f22 = zw2Var2.f;
                                            zw2Var2.e = of4.A(0.0f, f22, floatValue, f22);
                                            zw2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            zw2 zw2Var3 = ww2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            zw2Var3.g = floatValue2;
                                            float f32 = zw2Var3.f;
                                            zw2Var3.e = of4.A(0.0f, f32, floatValue2, f32);
                                            zw2Var3.z.invalidate();
                                            break;
                                        default:
                                            zw2 zw2Var4 = ww2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            zw2Var4.g = floatValue3;
                                            float f4 = zw2Var4.f;
                                            zw2Var4.e = of4.A(0.0f, f4, floatValue3, f4);
                                            zw2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(t43.f);
                            ofFloat2.start();
                        }
                    } else if (zw2Var.l != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        if (zw2Var.l.v(zw2Var.V) && !zw2Var.l.e()) {
                            c50.r(2131745146, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        if (zw2Var.l.v(zw2Var.V) && !zw2Var.l.e()) {
                            c50.r(2131745106, arrayList8, arrayList10, valueOf3);
                            arrayList9.add(4);
                        }
                        if (zw2Var.l.b()) {
                            c50.r(2131745389, arrayList8, arrayList10, valueOf2);
                            arrayList9.add(3);
                        }
                        TLRPC.Document document = zw2Var.W;
                        if (document != null && zw2Var.l.j(document)) {
                            arrayList9.add(vp1.m(2131754478, arrayList8, R.drawable.outline_caption_24, arrayList10, 11));
                        }
                        if (zw2Var.W != null) {
                            cw6 e0 = cw6.e0(zw2Var.r);
                            TLRPC.Document document2 = zw2Var.W;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= e0.m0.size()) {
                                    z = false;
                                    break;
                                }
                                TLRPC.Document document3 = (TLRPC.Document) e0.m0.get(i12);
                                if (document3.id == document2.id) {
                                    e0.m0.remove(i12);
                                    e0.m0.add(0, document3);
                                    z = true;
                                    break;
                                }
                                i12++;
                            }
                            if (z) {
                                arrayList8.add(rf6.Y(2131751521, "Delete", new Object[0]));
                                arrayList10.add(valueOf5);
                                arrayList9.add(1);
                            } else {
                                arrayList8.add(rf6.Y(2131745459, "SaveToGIFs", new Object[0]));
                                arrayList10.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList9.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        zw2Var.K = true;
                        zw2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        sc1 sc1Var = new sc1((Object) this, (Object) arrayList9, (byte) 24);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, zw2Var.c0);
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(sc1Var);
                            if (z && i14 == arrayList8.size() - 1) {
                                c4.c(ave.k7, ave.j7);
                            }
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        vw2 vw2Var = new vw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        zw2Var.k = vw2Var;
                        vw2Var.e = true;
                        vw2Var.c = (short) 150;
                        vw2Var.g = true;
                        vw2Var.setOutsideTouchable(true);
                        zw2Var.k.setClippingEnabled(true);
                        zw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        zw2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                        zw2Var.k.setInputMethodMode(2);
                        zw2Var.k.getContentView().setFocusableInTouchMode(true);
                        ut5 ut5Var4 = zw2Var.q;
                        int min5 = (Math.min(zw2Var.z.getWidth(), zw2Var.z.getHeight() - (ut5Var4.d + ut5Var4.b)) - pm.M(40.0f)) / 2;
                        int M3 = (int) ((pm.M(24.0f) - zw2Var.e) + ((int) (zw2Var.e + Math.max(r0 + min5 + (zw2Var.G != null ? pm.M(40.0f) : 0), ((zw2Var.z.getHeight() - r2) - zw2Var.I) / 2) + min5)));
                        i3 = 0;
                        zw2Var.k.showAtLocation(zw2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        try {
                            zw2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f4 = zw2Var.e;
                        if (f4 != 0.0f) {
                            zw2Var.f = f4;
                            final byte b6 = 2;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pw2
                                public final /* synthetic */ ww2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b23 = b6;
                                    ww2 ww2Var = this.b;
                                    switch (b23) {
                                        case 0:
                                            zw2 zw2Var2 = ww2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            zw2Var2.g = floatValue;
                                            float f22 = zw2Var2.f;
                                            zw2Var2.e = of4.A(0.0f, f22, floatValue, f22);
                                            zw2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            zw2 zw2Var3 = ww2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            zw2Var3.g = floatValue2;
                                            float f32 = zw2Var3.f;
                                            zw2Var3.e = of4.A(0.0f, f32, floatValue2, f32);
                                            zw2Var3.z.invalidate();
                                            break;
                                        default:
                                            zw2 zw2Var4 = ww2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            zw2Var4.g = floatValue3;
                                            float f42 = zw2Var4.f;
                                            zw2Var4.e = of4.A(0.0f, f42, floatValue3, f42);
                                            zw2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(t43.f);
                            ofFloat3.start();
                        }
                        i5 = i3;
                        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
                            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5);
                            if (childAt instanceof c8) {
                                ((c8) childAt).n(12, i5 == 0 ? 1 : i3, i5 == actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() + (-1) ? 1 : i3);
                            }
                            i5++;
                        }
                    }
                } else {
                    if (z77.k4(zw2Var.W) && !zhf.h(l5.a(zw2Var.r).a).p()) {
                        if (zw2Var.O == null) {
                            wp8 wp8Var = new wp8(zw2Var.z.getContext(), zw2Var.c0);
                            zw2Var.O = wp8Var;
                            zw2Var.z.addView(wp8Var, g2i.c(-1.0f, -1));
                            zw2Var.O.setOnClickListener(new nw2(zw2Var, b2));
                            z2 = true;
                            zw2Var.O.b.y.setOnClickListener(new nw2(zw2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        pm.Y3(zw2Var.O, false, 1.0f, z2, false);
                        pm.W3(zw2Var.O, z2);
                        zw2Var.O.setTranslationY(0.0f);
                        zw2Var.K = true;
                        zw2Var.z.invalidate();
                        try {
                            zw2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = cw6.e0(zw2Var.r).D0(zw2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    xw2 xw2Var9 = zw2Var.l;
                    if (xw2Var9 != null) {
                        if (xw2Var9.v(zw2Var.V) && !zw2Var.l.e()) {
                            c50.u(null, 2131745111, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!zw2Var.l.v(zw2Var.V) || zw2Var.l.e()) {
                            str = null;
                        } else {
                            str = null;
                            c50.u(null, 2131745106, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (zw2Var.l.b()) {
                            c50.u(str, 2131745389, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (zw2Var.l.l()) {
                            c50.u(str, 2131748869, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!z77.S3(zw2Var.W)) {
                        if (!D02) {
                            i4 = (cw6.e0(zw2Var.r).v() && z77.I4(zw2Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(rf6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    xw2 xw2Var10 = zw2Var.l;
                    if (xw2Var10 != null && (q6cVar = zw2Var.a0) != null && !(q6cVar instanceof z6c) && xw2Var10.e2()) {
                        arrayList11.add(rf6.a0(null, null, 2131742957, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (zw2Var.p) {
                        c50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (zw2Var.a0 != null && zw2Var.W != null) {
                        dpd o0 = cw6.e0(zw2Var.r).o0(zw2Var.a0, true);
                        if (o0 != null && (xw2Var2 = zw2Var.l) != null && xw2Var2.D0()) {
                            rzc rzcVar = o0.set;
                            if (!rzcVar.emojis && !rzcVar.masks) {
                                c50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (xw2Var = zw2Var.l) != null && xw2Var.c1()) {
                            c50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    zw2Var.K = true;
                    zw2Var.z.invalidate();
                    sw2 sw2Var = new sw2(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    zw2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, zw2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(sw2Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = ave.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    tw2 tw2Var = new tw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    zw2Var.k = tw2Var;
                    tw2Var.e = true;
                    tw2Var.c = (short) 100;
                    tw2Var.g = true;
                    tw2Var.setOutsideTouchable(true);
                    zw2Var.k.setClippingEnabled(true);
                    zw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    zw2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                    zw2Var.k.setInputMethodMode(2);
                    zw2Var.k.getContentView().setFocusableInTouchMode(true);
                    ut5 ut5Var5 = zw2Var.q;
                    int i18 = ut5Var5.d + ut5Var5.b;
                    if (zw2Var.V == 1) {
                        min = Math.min(zw2Var.z.getWidth(), zw2Var.z.getHeight() - i18) - pm.M(40.0f);
                    } else {
                        boolean z3 = zw2Var.S;
                        o2a o2aVar = zw2Var.z;
                        min = (int) (z3 ? Math.min(o2aVar.getWidth(), zw2Var.z.getHeight() - i18) - pm.O(40.0f) : Math.min(o2aVar.getWidth(), zw2Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = pm.M(24.0f) + ((int) (zw2Var.e + Math.max(r0 + r2 + (zw2Var.G != null ? pm.M(40.0f) : 0), ((zw2Var.z.getHeight() - i18) - zw2Var.I) / 2) + (min / 2)));
                    if (zw2Var.S) {
                        M4 += pm.M(24.0f);
                    }
                    zw2Var.k.showAtLocation(zw2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        zw2Var.z.performHapticFeedback(0);
                    } catch (Exception unused5) {
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                }
            }
            i3 = 0;
            i5 = i3;
            while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, zw2Var.c0, zw2Var.z.getContext());
        wue wueVar2 = null;
        cn0 c6 = en0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(u3h.k(zw2Var.c0));
        qp8.s(c6, pm.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = zw2Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
