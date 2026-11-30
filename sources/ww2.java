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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ww2 implements Runnable {
    public final /* synthetic */ ax2 a;

    public ww2(ax2 ax2Var) {
        this.a = ax2Var;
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
        yw2 yw2Var;
        yw2 yw2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        frb frbVar;
        byte b;
        gv5 J;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        ax2 ax2Var = this.a;
        ll0 ll0Var = ax2Var.t;
        if (ax2Var.w == null || ax2Var.m) {
            return;
        }
        ax2Var.R = true;
        yw2 yw2Var3 = ax2Var.l;
        if (yw2Var3 != null && (J = yw2Var3.J(ax2Var.z)) != null) {
            J.T(ll0Var, awd.k(ax2Var.c0), true);
            J.t = false;
            J.b0();
            J.p = new ee2(this, (byte) 16);
            ViewGroup viewGroup = J.F;
            rw2 rw2Var = new rw2(this, viewGroup);
            ax2Var.k = rw2Var;
            rw2Var.e = true;
            rw2Var.c = (short) 150;
            rw2Var.g = true;
            rw2Var.setOutsideTouchable(true);
            ax2Var.k.setClippingEnabled(true);
            ax2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            ax2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
            ax2Var.k.setInputMethodMode(2);
            ax2Var.k.getContentView().setFocusableInTouchMode(true);
            lr5 lr5Var = ax2Var.q;
            int min2 = (Math.min(ax2Var.z.getWidth(), ax2Var.z.getHeight() - (lr5Var.d + lr5Var.b)) - gl.M(40.0f)) / 2;
            int M = (int) ((gl.M(24.0f) - ax2Var.e) + ((int) (ax2Var.e + Math.max(r2 + min2 + (ax2Var.G != null ? gl.M(40.0f) : 0), ((ax2Var.z.getHeight() - r3) - ax2Var.I) / 2) + min2)));
            ax2Var.k.showAtLocation(ax2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                ax2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = ax2Var.e;
            if (f != 0.0f) {
                ax2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pw2
                    public final /* synthetic */ ww2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        ww2 ww2Var = this.b;
                        switch (b3) {
                            case 0:
                                ax2 ax2Var2 = ww2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ax2Var2.g = floatValue;
                                float f2 = ax2Var2.f;
                                ax2Var2.e = me4.A(0.0f, f2, floatValue, f2);
                                ax2Var2.z.invalidate();
                                break;
                            case 1:
                                ax2 ax2Var3 = ww2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ax2Var3.g = floatValue2;
                                float f3 = ax2Var3.f;
                                ax2Var3.e = me4.A(0.0f, f3, floatValue2, f3);
                                ax2Var3.z.invalidate();
                                break;
                            default:
                                ax2 ax2Var4 = ww2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ax2Var4.g = floatValue3;
                                float f4 = ax2Var4.f;
                                ax2Var4.e = me4.A(0.0f, f4, floatValue3, f4);
                                ax2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(t43.f);
                ofFloat.start();
            }
            ax2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (ax2Var.V != 3) {
            yw2 yw2Var4 = ax2Var.l;
            if (yw2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = yw2Var4.d();
                TLRPC.PollAnswer g = ax2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters E1 = y57.E1(d, g.option);
                    if (E1 != null && E1.voters > 0) {
                        y57.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, ax2Var.c0, ax2Var.z.getContext());
            kqb kqbVar = null;
            jl0 c = ll0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(awd.k(ax2Var.c0));
            km8.r(c, gl.M(12.0f), 8.0f);
            c.S.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = ax2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ax2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    yw2 yw2Var5 = ax2Var.l;
                    if (yw2Var5 == null || !yw2Var5.y()) {
                        if (ax2Var.l.u()) {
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
                yw2 yw2Var6 = ax2Var.l;
                if (yw2Var6 == null || !yw2Var6.y()) {
                    yw2 yw2Var7 = ax2Var.l;
                    arrayList.add(sc6.M0((yw2Var7 == null || !yw2Var7.M()) ? 2131754363 : 2131744498, null));
                    yw2 yw2Var8 = ax2Var.l;
                    if (yw2Var8 != null && yw2Var8.M()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b4 = 16;
                a8 a8Var = new a8(0, ax2Var.c0, ax2Var.w, true, false);
                a8Var.setItemHeight(44);
                a8Var.j(sc6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                a8Var.getTextView().setPadding(sc6.a0 ? 0 : gl.M(40.0f), 0, sc6.a0 ? gl.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(ax2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(ax2Var.z.getContext());
                nrb.h(pqb.G8, ax2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (ax2Var.w == null) {
                    frbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(ax2Var.r).sendRequest(tL_messages_getMyStickers, new fn0((Object) ax2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    frbVar = new frb(ax2Var.w, kqbVar, (byte) 4);
                    frbVar.setLayoutManager(new a66());
                    b = 1;
                    frbVar.i(new kr(arrayList4, b));
                    frbVar.setAdapter(new xw2(ax2Var, arrayList4));
                }
                frbVar.setOnItemClickListener(new u(this, b4));
                frameLayout.addView(a8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new j8(ax2Var.z.getContext(), ax2Var.c0), que.o(-1, 8));
                frb frbVar2 = frbVar;
                boolean z3 = b;
                mh mhVar = new mh(this, arrayList2, frbVar2, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, ax2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(mhVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(frbVar2, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - gl.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new eo1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                lr5 lr5Var2 = ax2Var.q;
                int i8 = lr5Var2.d + lr5Var2.b;
                int min3 = ((int) (Math.min(ax2Var.z.getWidth(), ax2Var.z.getHeight() - i8) / 1.8f)) / 2;
                ax2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, que.d(-2, -2.0f, 49, 0.0f, (gl.M(84.0f) + ((int) ((ax2Var.e + Math.max(r0 + min3, ((ax2Var.z.getHeight() - i8) - ax2Var.I) / 2)) + min3))) / gl.p, 0.0f, 0.0f));
                ax2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-gl.M(12.0f));
                ax2Var.L.setAlpha(0.0f);
                ax2Var.L.setScaleX(0.8f);
                ax2Var.L.setScaleY(0.8f);
                ax2Var.L.setPivotY(0.0f);
                ax2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                ax2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43.h).start();
                if (ax2Var.P == null) {
                    e21 e21Var = new e21(ax2Var, ax2Var.z.getContext(), pdc.t0, ax2Var.c0);
                    ax2Var.P = e21Var;
                    e21Var.O0 = z3;
                    e21Var.setPadding(0, gl.M(22.0f), 0, gl.M(22.0f));
                    ax2Var.P.setClipChildren(false);
                    ax2Var.P.setClipToPadding(false);
                    ax2Var.P.setVisibility(0);
                    ax2Var.P.setHint(sc6.M0(2131744497, null));
                    ax2Var.P.setBubbleOffset(-gl.M(105.0f));
                    ax2Var.P.setMiniBubblesOffset(-gl.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(ax2Var.z.getContext());
                    ax2Var.Q = frameLayout2;
                    frameLayout2.addView(ax2Var.P, que.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    ax2Var.z.addView(ax2Var.Q, que.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                ax2Var.P.setSelectedEmojis(ax2Var.o);
                ax2Var.P.setDelegate(new mw2(ax2Var));
                ax2Var.P.m(null, null, false);
                ax2Var.Q.setScaleY(0.6f);
                ax2Var.Q.setScaleX(0.6f);
                ax2Var.Q.setAlpha(0.0f);
                gl.e3(new lw2(ax2Var, (byte) 2), 10L);
                ax2Var.K = true;
                ax2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                i3 = 0;
            } else if (i2 != 0) {
                if (i2 != 2 || ax2Var.l == null) {
                    i3 = 0;
                    if (ax2Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        if (ax2Var.l.j(ax2Var.V) && !ax2Var.l.c()) {
                            dp1.p(2131745343, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        if (ax2Var.l.j(ax2Var.V) && !ax2Var.l.c()) {
                            dp1.p(2131745303, arrayList5, arrayList7, valueOf3);
                            arrayList6.add(4);
                        }
                        if (ax2Var.l.b()) {
                            dp1.p(2131745580, arrayList5, arrayList7, valueOf2);
                            arrayList6.add(3);
                        }
                        TLRPC.Document document = ax2Var.W;
                        if (document != null && ax2Var.l.e(document)) {
                            arrayList6.add(dp1.l(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                        }
                        if (ax2Var.W != null) {
                            ot6 d0 = ot6.d0(ax2Var.r);
                            TLRPC.Document document2 = ax2Var.W;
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
                                arrayList5.add(sc6.Y(2131751555, "Delete", new Object[0]));
                                arrayList7.add(valueOf5);
                                arrayList6.add(1);
                            } else {
                                arrayList5.add(sc6.Y(2131745650, "SaveToGIFs", new Object[0]));
                                arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList6.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        ax2Var.K = true;
                        ax2Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        ub1 ub1Var = new ub1((Object) this, (Object) arrayList6, (byte) 25);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, ax2Var.c0);
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(ub1Var);
                            if (z && i11 == arrayList5.size() - 1) {
                                c3.c(pqb.q7, pqb.p7);
                            }
                            i11++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        vw2 vw2Var = new vw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        ax2Var.k = vw2Var;
                        vw2Var.e = true;
                        vw2Var.c = (short) 150;
                        vw2Var.g = true;
                        vw2Var.setOutsideTouchable(true);
                        ax2Var.k.setClippingEnabled(true);
                        ax2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        ax2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                        ax2Var.k.setInputMethodMode(2);
                        ax2Var.k.getContentView().setFocusableInTouchMode(true);
                        lr5 lr5Var3 = ax2Var.q;
                        int min4 = (Math.min(ax2Var.z.getWidth(), ax2Var.z.getHeight() - (lr5Var3.d + lr5Var3.b)) - gl.M(40.0f)) / 2;
                        int M2 = (int) ((gl.M(24.0f) - ax2Var.e) + ((int) (ax2Var.e + Math.max(r0 + min4 + (ax2Var.G != null ? gl.M(40.0f) : 0), ((ax2Var.z.getHeight() - r2) - ax2Var.I) / 2) + min4)));
                        i3 = 0;
                        ax2Var.k.showAtLocation(ax2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        try {
                            ax2Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = ax2Var.e;
                        if (f2 != 0.0f) {
                            ax2Var.f = f2;
                            final byte b5 = 2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pw2
                                public final /* synthetic */ ww2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    ww2 ww2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            ax2 ax2Var2 = ww2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            ax2Var2.g = floatValue;
                                            float f22 = ax2Var2.f;
                                            ax2Var2.e = me4.A(0.0f, f22, floatValue, f22);
                                            ax2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            ax2 ax2Var3 = ww2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            ax2Var3.g = floatValue2;
                                            float f3 = ax2Var3.f;
                                            ax2Var3.e = me4.A(0.0f, f3, floatValue2, f3);
                                            ax2Var3.z.invalidate();
                                            break;
                                        default:
                                            ax2 ax2Var4 = ww2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            ax2Var4.g = floatValue3;
                                            float f4 = ax2Var4.f;
                                            ax2Var4.e = me4.A(0.0f, f4, floatValue3, f4);
                                            ax2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(t43.f);
                            ofFloat2.start();
                        }
                    }
                } else {
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    if (ax2Var.l.j(ax2Var.V)) {
                        dp1.p(2131745346, arrayList8, arrayList10, valueOf4);
                        arrayList9.add(0);
                    }
                    Boolean S = ax2Var.l.S(ax2Var.W);
                    if (S != null) {
                        if (S.booleanValue()) {
                            dp1.p(2131745266, arrayList8, arrayList10, valueOf);
                            arrayList9.add(1);
                        } else {
                            dp1.p(2131746007, arrayList8, arrayList10, valueOf);
                            arrayList9.add(2);
                        }
                    }
                    if (ax2Var.l.C(ax2Var.W)) {
                        arrayList8.add(sc6.L0(2131751721));
                        arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                        arrayList9.add(3);
                    }
                    if (ax2Var.l.Q(ax2Var.W)) {
                        dp1.p(2131746030, arrayList8, arrayList10, valueOf5);
                        arrayList9.add(4);
                    }
                    boolean C0 = ot6.d0(ax2Var.r).C0(ax2Var.W);
                    if (!y57.H2(ax2Var.W) && !y57.E3(ax2Var.W)) {
                        if (C0) {
                            L0 = sc6.L0(2131751495);
                        } else if (ot6.d0(ax2Var.r).u() && y57.u4(ax2Var.W)) {
                            L0 = sc6.L0(2131754367);
                        }
                        arrayList8.add(L0);
                        arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList9.add(5);
                    }
                    if (arrayList8.isEmpty()) {
                        return;
                    }
                    ax2Var.K = true;
                    ax2Var.z.invalidate();
                    int[] iArr2 = new int[arrayList10.size()];
                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                        iArr2[i12] = ((Integer) arrayList10.get(i12)).intValue();
                    }
                    qw2 qw2Var = new qw2(this, arrayList9, C0);
                    boolean a = ax2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    int i13 = 0;
                    while (i13 < arrayList8.size()) {
                        a8 c4 = r7.c(!a && i13 == 0, i13 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList10.get(i13)).intValue(), (CharSequence) arrayList8.get(i13), false, ax2Var.c0);
                        if (((Integer) arrayList9.get(i13)).intValue() == 4) {
                            c4.c(pqb.q7, pqb.p7);
                        }
                        c4.setTag(Integer.valueOf(i13));
                        c4.setOnClickListener(qw2Var);
                        i13++;
                    }
                    uw2 uw2Var = new uw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    ax2Var.k = uw2Var;
                    uw2Var.e = true;
                    uw2Var.c = (short) 150;
                    uw2Var.g = true;
                    uw2Var.setOutsideTouchable(true);
                    ax2Var.k.setClippingEnabled(true);
                    ax2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    ax2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                    ax2Var.k.setInputMethodMode(2);
                    ax2Var.k.getContentView().setFocusableInTouchMode(true);
                    lr5 lr5Var4 = ax2Var.q;
                    int min5 = (Math.min(ax2Var.z.getWidth(), ax2Var.z.getHeight() - (lr5Var4.d + lr5Var4.b)) - gl.M(40.0f)) / 2;
                    int M3 = (int) ((gl.M(24.0f) - ax2Var.e) + ((int) (ax2Var.e + Math.max(r0 + min5 + (ax2Var.G != null ? gl.M(40.0f) : 0), ((ax2Var.z.getHeight() - r2) - ax2Var.I) / 2) + min5)));
                    i3 = 0;
                    ax2Var.k.showAtLocation(ax2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M3);
                    m8.i(actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    try {
                        ax2Var.z.performHapticFeedback(0);
                    } catch (Exception unused3) {
                    }
                    float f3 = ax2Var.e;
                    if (f3 != 0.0f) {
                        ax2Var.f = f3;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        final byte b6 = 1;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pw2
                            public final /* synthetic */ ww2 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b32 = b6;
                                ww2 ww2Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ax2 ax2Var2 = ww2Var.a;
                                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ax2Var2.g = floatValue;
                                        float f22 = ax2Var2.f;
                                        ax2Var2.e = me4.A(0.0f, f22, floatValue, f22);
                                        ax2Var2.z.invalidate();
                                        break;
                                    case 1:
                                        ax2 ax2Var3 = ww2Var.a;
                                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ax2Var3.g = floatValue2;
                                        float f32 = ax2Var3.f;
                                        ax2Var3.e = me4.A(0.0f, f32, floatValue2, f32);
                                        ax2Var3.z.invalidate();
                                        break;
                                    default:
                                        ax2 ax2Var4 = ww2Var.a;
                                        float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ax2Var4.g = floatValue3;
                                        float f4 = ax2Var4.f;
                                        ax2Var4.e = me4.A(0.0f, f4, floatValue3, f4);
                                        ax2Var4.z.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat3.setDuration(350L);
                        ofFloat3.setInterpolator(t43.f);
                        ofFloat3.start();
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                if (y57.W3(ax2Var.W) && !pdc.h(k5.a(ax2Var.r).a).p()) {
                    if (ax2Var.O == null) {
                        qm8 qm8Var = new qm8(ax2Var.z.getContext(), ax2Var.c0);
                        ax2Var.O = qm8Var;
                        ax2Var.z.addView(qm8Var, que.c(-1.0f, -1));
                        ax2Var.O.setOnClickListener(new nw2(ax2Var, b3));
                        z2 = true;
                        ax2Var.O.b.w.setOnClickListener(new nw2(ax2Var, 1 == true ? 1 : 0));
                    } else {
                        z2 = true;
                    }
                    gl.U3(ax2Var.O, false, 1.0f, z2, false);
                    gl.S3(ax2Var.O, z2);
                    ax2Var.O.setTranslationY(0.0f);
                    ax2Var.K = true;
                    ax2Var.z.invalidate();
                    try {
                        ax2Var.z.performHapticFeedback(0);
                        return;
                    } catch (Exception unused4) {
                        return;
                    }
                }
                boolean C02 = ot6.d0(ax2Var.r).C0(ax2Var.W);
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                yw2 yw2Var9 = ax2Var.l;
                if (yw2Var9 != null) {
                    if (yw2Var9.j(ax2Var.V) && !ax2Var.l.c()) {
                        b00.t(null, 2131745308, arrayList11, arrayList13, valueOf4);
                        arrayList12.add(0);
                    }
                    if (!ax2Var.l.j(ax2Var.V) || ax2Var.l.c()) {
                        str = null;
                    } else {
                        str = null;
                        b00.t(null, 2131745303, arrayList11, arrayList13, valueOf3);
                        arrayList12.add(6);
                    }
                    if (ax2Var.l.b()) {
                        b00.t(str, 2131745580, arrayList11, arrayList13, valueOf2);
                        arrayList12.add(3);
                    }
                    if (ax2Var.l.f()) {
                        b00.t(str, 2131748973, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(5);
                    }
                }
                if (!y57.E3(ax2Var.W)) {
                    if (!C02) {
                        i4 = (ot6.d0(ax2Var.r).u() && y57.u4(ax2Var.W)) ? 2131754367 : 2131751495;
                    }
                    arrayList11.add(sc6.M0(i4, null));
                    arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                    arrayList12.add(2);
                }
                yw2 yw2Var10 = ax2Var.l;
                if (yw2Var10 != null && (inputStickerSet = ax2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && yw2Var10.T()) {
                    arrayList11.add(sc6.a0(null, null, 2131743192, new Object[0]));
                    arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                    arrayList12.add(1);
                }
                if (ax2Var.p) {
                    b00.t(null, 2131751494, arrayList11, arrayList13, valueOf5);
                    arrayList12.add(4);
                }
                if (ax2Var.a0 != null && ax2Var.W != null) {
                    TLRPC.TL_messages_stickerSet n0 = ot6.d0(ax2Var.r).n0(ax2Var.a0, true);
                    if (n0 != null && (yw2Var2 = ax2Var.l) != null && yw2Var2.A()) {
                        TLRPC.StickerSet stickerSet = n0.set;
                        if (!stickerSet.emojis && !stickerSet.masks) {
                            b00.s(null, 2131751180, arrayList11, R.drawable.msg_edit, arrayList13);
                            arrayList12.add(7);
                        }
                    }
                    if (n0 != null && n0.set.creator && (yw2Var = ax2Var.l) != null && yw2Var.H()) {
                        b00.t(null, 2131751452, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(8);
                    }
                }
                if (arrayList11.isEmpty()) {
                    return;
                }
                ax2Var.K = true;
                ax2Var.z.invalidate();
                sw2 sw2Var = new sw2(this, arrayList12, C02);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                ax2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                int i14 = 0;
                while (i14 < arrayList11.size()) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i14)).intValue(), (CharSequence) arrayList11.get(i14), false, ax2Var.c0);
                    c5.setTag(Integer.valueOf(i14));
                    c5.setOnClickListener(sw2Var);
                    if (((Integer) arrayList12.get(i14)).intValue() == 8) {
                        int i15 = pqb.q7;
                        c5.c(i15, i15);
                        c5.h(0.1f, i15);
                    }
                    i14++;
                    actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                tw2 tw2Var = new tw2(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                ax2Var.k = tw2Var;
                tw2Var.e = true;
                tw2Var.c = (short) 100;
                tw2Var.g = true;
                tw2Var.setOutsideTouchable(true);
                ax2Var.k.setClippingEnabled(true);
                ax2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                ax2Var.k.setFocusable(true);
                actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                ax2Var.k.setInputMethodMode(2);
                ax2Var.k.getContentView().setFocusableInTouchMode(true);
                lr5 lr5Var5 = ax2Var.q;
                int i16 = lr5Var5.d + lr5Var5.b;
                if (ax2Var.V == 1) {
                    min = Math.min(ax2Var.z.getWidth(), ax2Var.z.getHeight() - i16) - gl.M(40.0f);
                } else {
                    boolean z4 = ax2Var.S;
                    st stVar = ax2Var.z;
                    min = (int) (z4 ? Math.min(stVar.getWidth(), ax2Var.z.getHeight() - i16) - gl.O(40.0f) : Math.min(stVar.getWidth(), ax2Var.z.getHeight() - i16) / 1.8f);
                }
                int M4 = gl.M(24.0f) + ((int) (ax2Var.e + Math.max(r0 + r2 + (ax2Var.G != null ? gl.M(40.0f) : 0), ((ax2Var.z.getHeight() - i16) - ax2Var.I) / 2) + (min / 2)));
                if (ax2Var.S) {
                    M4 += gl.M(24.0f);
                }
                ax2Var.k.showAtLocation(ax2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                try {
                    ax2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, ax2Var.c0, ax2Var.z.getContext());
        kqb kqbVar2 = null;
        jl0 c6 = ll0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(awd.k(ax2Var.c0));
        km8.r(c6, gl.M(12.0f), 8.0f);
        c6.S.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = ax2Var.V;
        if (i2 != 3) {
        }
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
