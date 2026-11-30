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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yw2 implements Runnable {
    public final /* synthetic */ cx2 a;

    public yw2(cx2 cx2Var) {
        this.a = cx2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0d09  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        String L0;
        int min;
        ax2 ax2Var;
        ax2 ax2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        nsb nsbVar;
        byte b;
        jw5 J;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        cx2 cx2Var = this.a;
        ll0 ll0Var = cx2Var.t;
        if (cx2Var.w == null || cx2Var.m) {
            return;
        }
        cx2Var.R = true;
        ax2 ax2Var3 = cx2Var.l;
        if (ax2Var3 != null && (J = ax2Var3.J(cx2Var.z)) != null) {
            J.T(ll0Var, cyd.k(cx2Var.c0), true);
            J.t = false;
            J.b0();
            J.p = new fe2(this, (byte) 16);
            ViewGroup viewGroup = J.F;
            tw2 tw2Var = new tw2(this, viewGroup);
            cx2Var.k = tw2Var;
            tw2Var.e = true;
            tw2Var.c = (short) 150;
            tw2Var.g = true;
            tw2Var.setOutsideTouchable(true);
            cx2Var.k.setClippingEnabled(true);
            cx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            cx2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
            cx2Var.k.setInputMethodMode(2);
            cx2Var.k.getContentView().setFocusableInTouchMode(true);
            os5 os5Var = cx2Var.q;
            int min2 = (Math.min(cx2Var.z.getWidth(), cx2Var.z.getHeight() - (os5Var.d + os5Var.b)) - hl.M(40.0f)) / 2;
            int M = (int) ((hl.M(24.0f) - cx2Var.e) + ((int) (cx2Var.e + Math.max(r2 + min2 + (cx2Var.G != null ? hl.M(40.0f) : 0), ((cx2Var.z.getHeight() - r3) - cx2Var.I) / 2) + min2)));
            cx2Var.k.showAtLocation(cx2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                cx2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = cx2Var.e;
            if (f != 0.0f) {
                cx2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rw2
                    public final /* synthetic */ yw2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        yw2 yw2Var = this.b;
                        switch (b3) {
                            case 0:
                                cx2 cx2Var2 = yw2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cx2Var2.g = floatValue;
                                float f2 = cx2Var2.f;
                                cx2Var2.e = se4.A(0.0f, f2, floatValue, f2);
                                cx2Var2.z.invalidate();
                                break;
                            case 1:
                                cx2 cx2Var3 = yw2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cx2Var3.g = floatValue2;
                                float f3 = cx2Var3.f;
                                cx2Var3.e = se4.A(0.0f, f3, floatValue2, f3);
                                cx2Var3.z.invalidate();
                                break;
                            default:
                                cx2 cx2Var4 = yw2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cx2Var4.g = floatValue3;
                                float f4 = cx2Var4.f;
                                cx2Var4.e = se4.A(0.0f, f4, floatValue3, f4);
                                cx2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(v43.f);
                ofFloat.start();
            }
            cx2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (cx2Var.V != 3) {
            ax2 ax2Var4 = cx2Var.l;
            if (ax2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = ax2Var4.d();
                TLRPC.PollAnswer g = cx2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters E1 = a77.E1(d, g.option);
                    if (E1 != null && E1.voters > 0) {
                        a77.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, cx2Var.c0, cx2Var.z.getContext());
            trb trbVar = null;
            jl0 c = ll0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(cyd.k(cx2Var.c0));
            tn8.r(c, hl.M(12.0f), 8.0f);
            c.S.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = cx2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cx2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    ax2 ax2Var5 = cx2Var.l;
                    if (ax2Var5 == null || !ax2Var5.y()) {
                        if (cx2Var.l.u()) {
                            b00.t(null, 2131745308, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        b00.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        b00.s(null, 2131745244, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                ax2 ax2Var6 = cx2Var.l;
                if (ax2Var6 == null || !ax2Var6.y()) {
                    ax2 ax2Var7 = cx2Var.l;
                    arrayList.add(xd6.M0((ax2Var7 == null || !ax2Var7.M()) ? 2131754363 : 2131744498, null));
                    ax2 ax2Var8 = cx2Var.l;
                    if (ax2Var8 != null && ax2Var8.M()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b4 = 16;
                a8 a8Var = new a8(0, cx2Var.c0, cx2Var.w, true, false);
                a8Var.setItemHeight(44);
                a8Var.j(xd6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                a8Var.getTextView().setPadding(xd6.a0 ? 0 : hl.M(40.0f), 0, xd6.a0 ? hl.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(cx2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(cx2Var.z.getContext());
                vsb.h(xrb.G8, cx2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (cx2Var.w == null) {
                    nsbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(cx2Var.r).sendRequest(tL_messages_getMyStickers, new fn0((Object) cx2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    nsbVar = new nsb(cx2Var.w, trbVar, (byte) 4);
                    nsbVar.setLayoutManager(new e76());
                    b = 1;
                    nsbVar.i(new kr(arrayList4, b));
                    nsbVar.setAdapter(new zw2(cx2Var, arrayList4));
                }
                nsbVar.setOnItemClickListener(new u(this, b4));
                frameLayout.addView(a8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new j8(cx2Var.z.getContext(), cx2Var.c0), rwe.o(-1, 8));
                nsb nsbVar2 = nsbVar;
                boolean z3 = b;
                nh nhVar = new nh(this, arrayList2, nsbVar2, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, cx2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(nhVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(nsbVar2, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - hl.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new eo1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                os5 os5Var2 = cx2Var.q;
                int i8 = os5Var2.d + os5Var2.b;
                int min3 = ((int) (Math.min(cx2Var.z.getWidth(), cx2Var.z.getHeight() - i8) / 1.8f)) / 2;
                cx2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, rwe.d(-2, -2.0f, 49, 0.0f, (hl.M(84.0f) + ((int) ((cx2Var.e + Math.max(r0 + min3, ((cx2Var.z.getHeight() - i8) - cx2Var.I) / 2)) + min3))) / hl.p, 0.0f, 0.0f));
                cx2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-hl.M(12.0f));
                cx2Var.L.setAlpha(0.0f);
                cx2Var.L.setScaleX(0.8f);
                cx2Var.L.setScaleY(0.8f);
                cx2Var.L.setPivotY(0.0f);
                cx2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                cx2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(v43.h).start();
                if (cx2Var.P == null) {
                    e21 e21Var = new e21(cx2Var, cx2Var.z.getContext(), wec.t0, cx2Var.c0);
                    cx2Var.P = e21Var;
                    e21Var.O0 = z3;
                    e21Var.setPadding(0, hl.M(22.0f), 0, hl.M(22.0f));
                    cx2Var.P.setClipChildren(false);
                    cx2Var.P.setClipToPadding(false);
                    cx2Var.P.setVisibility(0);
                    cx2Var.P.setHint(xd6.M0(2131744497, null));
                    cx2Var.P.setBubbleOffset(-hl.M(105.0f));
                    cx2Var.P.setMiniBubblesOffset(-hl.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(cx2Var.z.getContext());
                    cx2Var.Q = frameLayout2;
                    frameLayout2.addView(cx2Var.P, rwe.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    cx2Var.z.addView(cx2Var.Q, rwe.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                cx2Var.P.setSelectedEmojis(cx2Var.o);
                cx2Var.P.setDelegate(new ow2(cx2Var));
                cx2Var.P.m(null, null, false);
                cx2Var.Q.setScaleY(0.6f);
                cx2Var.Q.setScaleX(0.6f);
                cx2Var.Q.setAlpha(0.0f);
                hl.e3(new nw2(cx2Var, (byte) 2), 10L);
                cx2Var.K = true;
                cx2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                i3 = 0;
            } else if (i2 != 0) {
                if (i2 != 2 || cx2Var.l == null) {
                    i3 = 0;
                    if (cx2Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        if (cx2Var.l.j(cx2Var.V) && !cx2Var.l.c()) {
                            dp1.p(2131745343, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        if (cx2Var.l.j(cx2Var.V) && !cx2Var.l.c()) {
                            dp1.p(2131745303, arrayList5, arrayList7, valueOf3);
                            arrayList6.add(4);
                        }
                        if (cx2Var.l.b()) {
                            dp1.p(2131745580, arrayList5, arrayList7, valueOf2);
                            arrayList6.add(3);
                        }
                        TLRPC.Document document = cx2Var.W;
                        if (document != null && cx2Var.l.e(document)) {
                            arrayList6.add(dp1.l(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                        }
                        if (cx2Var.W != null) {
                            qu6 d0 = qu6.d0(cx2Var.r);
                            TLRPC.Document document2 = cx2Var.W;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= d0.j0.size()) {
                                    z = false;
                                    break;
                                }
                                TLRPC.Document document3 = (TLRPC.Document) d0.j0.get(i9);
                                if (document3.id == document2.id) {
                                    d0.j0.remove(i9);
                                    d0.j0.add(0, document3);
                                    z = true;
                                    break;
                                }
                                i9++;
                            }
                            if (z) {
                                arrayList5.add(xd6.Y(2131751555, "Delete", new Object[0]));
                                arrayList7.add(valueOf5);
                                arrayList6.add(1);
                            } else {
                                arrayList5.add(xd6.Y(2131745650, "SaveToGIFs", new Object[0]));
                                arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList6.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        cx2Var.K = true;
                        cx2Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        ub1 ub1Var = new ub1((Object) this, (Object) arrayList6, (byte) 25);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, cx2Var.c0);
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(ub1Var);
                            if (z && i11 == arrayList5.size() - 1) {
                                c3.c(xrb.q7, xrb.p7);
                            }
                            i11++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        xw2 xw2Var = new xw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        cx2Var.k = xw2Var;
                        xw2Var.e = true;
                        xw2Var.c = (short) 150;
                        xw2Var.g = true;
                        xw2Var.setOutsideTouchable(true);
                        cx2Var.k.setClippingEnabled(true);
                        cx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        cx2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                        cx2Var.k.setInputMethodMode(2);
                        cx2Var.k.getContentView().setFocusableInTouchMode(true);
                        os5 os5Var3 = cx2Var.q;
                        int min4 = (Math.min(cx2Var.z.getWidth(), cx2Var.z.getHeight() - (os5Var3.d + os5Var3.b)) - hl.M(40.0f)) / 2;
                        int M2 = (int) ((hl.M(24.0f) - cx2Var.e) + ((int) (cx2Var.e + Math.max(r0 + min4 + (cx2Var.G != null ? hl.M(40.0f) : 0), ((cx2Var.z.getHeight() - r2) - cx2Var.I) / 2) + min4)));
                        i3 = 0;
                        cx2Var.k.showAtLocation(cx2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        try {
                            cx2Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = cx2Var.e;
                        if (f2 != 0.0f) {
                            cx2Var.f = f2;
                            final byte b5 = 2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rw2
                                public final /* synthetic */ yw2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    yw2 yw2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            cx2 cx2Var2 = yw2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            cx2Var2.g = floatValue;
                                            float f22 = cx2Var2.f;
                                            cx2Var2.e = se4.A(0.0f, f22, floatValue, f22);
                                            cx2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            cx2 cx2Var3 = yw2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            cx2Var3.g = floatValue2;
                                            float f3 = cx2Var3.f;
                                            cx2Var3.e = se4.A(0.0f, f3, floatValue2, f3);
                                            cx2Var3.z.invalidate();
                                            break;
                                        default:
                                            cx2 cx2Var4 = yw2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            cx2Var4.g = floatValue3;
                                            float f4 = cx2Var4.f;
                                            cx2Var4.e = se4.A(0.0f, f4, floatValue3, f4);
                                            cx2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(v43.f);
                            ofFloat2.start();
                        }
                    }
                } else {
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    if (cx2Var.l.j(cx2Var.V)) {
                        dp1.p(2131745346, arrayList8, arrayList10, valueOf4);
                        arrayList9.add(0);
                    }
                    Boolean T = cx2Var.l.T(cx2Var.W);
                    if (T != null) {
                        if (T.booleanValue()) {
                            dp1.p(2131745266, arrayList8, arrayList10, valueOf);
                            arrayList9.add(1);
                        } else {
                            dp1.p(2131746007, arrayList8, arrayList10, valueOf);
                            arrayList9.add(2);
                        }
                    }
                    if (cx2Var.l.B(cx2Var.W)) {
                        arrayList8.add(xd6.L0(2131751721));
                        arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                        arrayList9.add(3);
                    }
                    if (cx2Var.l.Q(cx2Var.W)) {
                        dp1.p(2131746030, arrayList8, arrayList10, valueOf5);
                        arrayList9.add(4);
                    }
                    boolean C0 = qu6.d0(cx2Var.r).C0(cx2Var.W);
                    if (!a77.H2(cx2Var.W) && !a77.E3(cx2Var.W)) {
                        if (C0) {
                            L0 = xd6.L0(2131751495);
                        } else if (qu6.d0(cx2Var.r).u() && a77.u4(cx2Var.W)) {
                            L0 = xd6.L0(2131754367);
                        }
                        arrayList8.add(L0);
                        arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList9.add(5);
                    }
                    if (arrayList8.isEmpty()) {
                        return;
                    }
                    cx2Var.K = true;
                    cx2Var.z.invalidate();
                    int[] iArr2 = new int[arrayList10.size()];
                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                        iArr2[i12] = ((Integer) arrayList10.get(i12)).intValue();
                    }
                    sw2 sw2Var = new sw2(this, arrayList9, C0);
                    boolean a = cx2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    int i13 = 0;
                    while (i13 < arrayList8.size()) {
                        a8 c4 = r7.c(!a && i13 == 0, i13 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList10.get(i13)).intValue(), (CharSequence) arrayList8.get(i13), false, cx2Var.c0);
                        if (((Integer) arrayList9.get(i13)).intValue() == 4) {
                            c4.c(xrb.q7, xrb.p7);
                        }
                        c4.setTag(Integer.valueOf(i13));
                        c4.setOnClickListener(sw2Var);
                        i13++;
                    }
                    ww2 ww2Var = new ww2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    cx2Var.k = ww2Var;
                    ww2Var.e = true;
                    ww2Var.c = (short) 150;
                    ww2Var.g = true;
                    ww2Var.setOutsideTouchable(true);
                    cx2Var.k.setClippingEnabled(true);
                    cx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    cx2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                    cx2Var.k.setInputMethodMode(2);
                    cx2Var.k.getContentView().setFocusableInTouchMode(true);
                    os5 os5Var4 = cx2Var.q;
                    int min5 = (Math.min(cx2Var.z.getWidth(), cx2Var.z.getHeight() - (os5Var4.d + os5Var4.b)) - hl.M(40.0f)) / 2;
                    int M3 = (int) ((hl.M(24.0f) - cx2Var.e) + ((int) (cx2Var.e + Math.max(r0 + min5 + (cx2Var.G != null ? hl.M(40.0f) : 0), ((cx2Var.z.getHeight() - r2) - cx2Var.I) / 2) + min5)));
                    i3 = 0;
                    cx2Var.k.showAtLocation(cx2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M3);
                    m8.i(actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    try {
                        cx2Var.z.performHapticFeedback(0);
                    } catch (Exception unused3) {
                    }
                    float f3 = cx2Var.e;
                    if (f3 != 0.0f) {
                        cx2Var.f = f3;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        final byte b6 = 1;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rw2
                            public final /* synthetic */ yw2 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b32 = b6;
                                yw2 yw2Var = this.b;
                                switch (b32) {
                                    case 0:
                                        cx2 cx2Var2 = yw2Var.a;
                                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cx2Var2.g = floatValue;
                                        float f22 = cx2Var2.f;
                                        cx2Var2.e = se4.A(0.0f, f22, floatValue, f22);
                                        cx2Var2.z.invalidate();
                                        break;
                                    case 1:
                                        cx2 cx2Var3 = yw2Var.a;
                                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cx2Var3.g = floatValue2;
                                        float f32 = cx2Var3.f;
                                        cx2Var3.e = se4.A(0.0f, f32, floatValue2, f32);
                                        cx2Var3.z.invalidate();
                                        break;
                                    default:
                                        cx2 cx2Var4 = yw2Var.a;
                                        float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cx2Var4.g = floatValue3;
                                        float f4 = cx2Var4.f;
                                        cx2Var4.e = se4.A(0.0f, f4, floatValue3, f4);
                                        cx2Var4.z.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat3.setDuration(350L);
                        ofFloat3.setInterpolator(v43.f);
                        ofFloat3.start();
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                if (a77.W3(cx2Var.W) && !wec.h(k5.a(cx2Var.r).a).p()) {
                    if (cx2Var.O == null) {
                        yn8 yn8Var = new yn8(cx2Var.z.getContext(), cx2Var.c0);
                        cx2Var.O = yn8Var;
                        cx2Var.z.addView(yn8Var, rwe.c(-1.0f, -1));
                        cx2Var.O.setOnClickListener(new pw2(cx2Var, b3));
                        z2 = true;
                        cx2Var.O.b.w.setOnClickListener(new pw2(cx2Var, 1 == true ? 1 : 0));
                    } else {
                        z2 = true;
                    }
                    hl.U3(cx2Var.O, false, 1.0f, z2, false);
                    hl.S3(cx2Var.O, z2);
                    cx2Var.O.setTranslationY(0.0f);
                    cx2Var.K = true;
                    cx2Var.z.invalidate();
                    try {
                        cx2Var.z.performHapticFeedback(0);
                        return;
                    } catch (Exception unused4) {
                        return;
                    }
                }
                boolean C02 = qu6.d0(cx2Var.r).C0(cx2Var.W);
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ax2 ax2Var9 = cx2Var.l;
                if (ax2Var9 != null) {
                    if (ax2Var9.j(cx2Var.V) && !cx2Var.l.c()) {
                        b00.t(null, 2131745308, arrayList11, arrayList13, valueOf4);
                        arrayList12.add(0);
                    }
                    if (!cx2Var.l.j(cx2Var.V) || cx2Var.l.c()) {
                        str = null;
                    } else {
                        str = null;
                        b00.t(null, 2131745303, arrayList11, arrayList13, valueOf3);
                        arrayList12.add(6);
                    }
                    if (cx2Var.l.b()) {
                        b00.t(str, 2131745580, arrayList11, arrayList13, valueOf2);
                        arrayList12.add(3);
                    }
                    if (cx2Var.l.f()) {
                        b00.t(str, 2131748973, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(5);
                    }
                }
                if (!a77.E3(cx2Var.W)) {
                    if (!C02) {
                        i4 = (qu6.d0(cx2Var.r).u() && a77.u4(cx2Var.W)) ? 2131754367 : 2131751495;
                    }
                    arrayList11.add(xd6.M0(i4, null));
                    arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                    arrayList12.add(2);
                }
                ax2 ax2Var10 = cx2Var.l;
                if (ax2Var10 != null && (inputStickerSet = cx2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && ax2Var10.U()) {
                    arrayList11.add(xd6.a0(null, null, 2131743192, new Object[0]));
                    arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                    arrayList12.add(1);
                }
                if (cx2Var.p) {
                    b00.t(null, 2131751494, arrayList11, arrayList13, valueOf5);
                    arrayList12.add(4);
                }
                if (cx2Var.a0 != null && cx2Var.W != null) {
                    TLRPC.TL_messages_stickerSet n0 = qu6.d0(cx2Var.r).n0(cx2Var.a0, true);
                    if (n0 != null && (ax2Var2 = cx2Var.l) != null && ax2Var2.A()) {
                        TLRPC.StickerSet stickerSet = n0.set;
                        if (!stickerSet.emojis && !stickerSet.masks) {
                            b00.s(null, 2131751180, arrayList11, R.drawable.msg_edit, arrayList13);
                            arrayList12.add(7);
                        }
                    }
                    if (n0 != null && n0.set.creator && (ax2Var = cx2Var.l) != null && ax2Var.H()) {
                        b00.t(null, 2131751452, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(8);
                    }
                }
                if (arrayList11.isEmpty()) {
                    return;
                }
                cx2Var.K = true;
                cx2Var.z.invalidate();
                uw2 uw2Var = new uw2(this, arrayList12, C02);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                cx2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                int i14 = 0;
                while (i14 < arrayList11.size()) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i14)).intValue(), (CharSequence) arrayList11.get(i14), false, cx2Var.c0);
                    c5.setTag(Integer.valueOf(i14));
                    c5.setOnClickListener(uw2Var);
                    if (((Integer) arrayList12.get(i14)).intValue() == 8) {
                        int i15 = xrb.q7;
                        c5.c(i15, i15);
                        c5.h(0.1f, i15);
                    }
                    i14++;
                    actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                vw2 vw2Var = new vw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                cx2Var.k = vw2Var;
                vw2Var.e = true;
                vw2Var.c = (short) 100;
                vw2Var.g = true;
                vw2Var.setOutsideTouchable(true);
                cx2Var.k.setClippingEnabled(true);
                cx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                cx2Var.k.setFocusable(true);
                actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                cx2Var.k.setInputMethodMode(2);
                cx2Var.k.getContentView().setFocusableInTouchMode(true);
                os5 os5Var5 = cx2Var.q;
                int i16 = os5Var5.d + os5Var5.b;
                if (cx2Var.V == 1) {
                    min = Math.min(cx2Var.z.getWidth(), cx2Var.z.getHeight() - i16) - hl.M(40.0f);
                } else {
                    boolean z4 = cx2Var.S;
                    st stVar = cx2Var.z;
                    min = (int) (z4 ? Math.min(stVar.getWidth(), cx2Var.z.getHeight() - i16) - hl.O(40.0f) : Math.min(stVar.getWidth(), cx2Var.z.getHeight() - i16) / 1.8f);
                }
                int M4 = hl.M(24.0f) + ((int) (cx2Var.e + Math.max(r0 + r2 + (cx2Var.G != null ? hl.M(40.0f) : 0), ((cx2Var.z.getHeight() - i16) - cx2Var.I) / 2) + (min / 2)));
                if (cx2Var.S) {
                    M4 += hl.M(24.0f);
                }
                cx2Var.k.showAtLocation(cx2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                try {
                    cx2Var.z.performHapticFeedback(0);
                } catch (Exception unused5) {
                }
                i3 = 0;
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout7;
            }
            i5 = i3;
            while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i5);
                if (childAt instanceof a8) {
                    ((a8) childAt).m(12, i5 == 0 ? 1 : i3, i5 == actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() + (-1) ? 1 : i3);
                }
                i5++;
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, cx2Var.c0, cx2Var.z.getContext());
        trb trbVar2 = null;
        jl0 c6 = ll0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(cyd.k(cx2Var.c0));
        tn8.r(c6, hl.M(12.0f), 8.0f);
        c6.S.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = cx2Var.V;
        if (i2 != 3) {
        }
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
