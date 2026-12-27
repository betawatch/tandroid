// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class vj7 extends Dialog implements a38 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public wf2 E0;
    public eod F0;
    public Paint G0;
    public float H;
    public final kj7 I;
    public final qj7 J;
    public final kj7 K;
    public long L;
    public nn M;
    public final rj7 N;
    public final lp2 O;
    public final ch7 P;
    public final ArrayList Q;
    public int R;
    public final fv6 S;
    public wf2 T;
    public int U;
    public p02 V;
    public final Paint W;
    public d X;
    public fz1 Y;
    public z12 Z;
    public final Context a;
    public mj7 a0;
    public final krd b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public t26 d;
    public final lj7 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public nj7 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final q8b l0;
    public final ab5 m0;
    public Matrix n;
    public final go0 n0;
    public RectF o0;
    public mq4 p0;
    public rz q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public boolean s0;
    public boolean t0;
    public final int[] u0;
    public final float[] v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public wf2 y0;
    public float z0;

    public vj7(Context context, krd krdVar) {
        super(context, R.style.TransparentDialog);
        int i = mfe.w0;
        this.c = i;
        this.d = t26.e;
        this.Q = new ArrayList();
        this.S = new fv6();
        final byte b = 1;
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        final byte b2 = 0;
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = krdVar;
        an.T(getWindow());
        kj7 kj7Var = new kj7(this, context, b);
        this.I = kj7Var;
        this.l0 = q8b.d(1, kj7Var, kj7Var);
        kj7Var.setOnClickListener(new View.OnClickListener(this) { // from class: jj7
            public final /* synthetic */ vj7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vj7 vj7Var = this.b;
                switch (b3) {
                    case 0:
                        vj7Var.onBackPressed();
                        break;
                    default:
                        vj7Var.onBackPressed();
                        break;
                }
            }
        });
        kj7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new db2(this, b));
        ab5 ab5Var = new ab5();
        this.m0 = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.n0 = go0Var;
        go0Var.h = new ipe(kj7Var);
        go0Var.i = kj7Var;
        qj7 qj7Var = new qj7(this, context, krdVar);
        this.J = qj7Var;
        qj7Var.setClipToPadding(false);
        kj7Var.addView(qj7Var, tzg.e(-1, -1, e38.D1));
        hk3 hk3Var = new hk3((Object) this, (byte) 25);
        WeakHashMap weakHashMap = sne.a;
        kne.i(kj7Var, hk3Var);
        rj7 rj7Var = new rj7(this, context, krdVar);
        this.N = rj7Var;
        rj7Var.setOnClickListener(new View.OnClickListener(this) { // from class: jj7
            public final /* synthetic */ vj7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vj7 vj7Var = this.b;
                switch (b3) {
                    case 0:
                        vj7Var.onBackPressed();
                        break;
                    default:
                        vj7Var.onBackPressed();
                        break;
                }
            }
        });
        rj7Var.setOnItemClickListener(new uo4(this, (byte) 14));
        rj7Var.setOnScrollListener(new ts2(this, (byte) 29));
        rj7Var.setItemAnimator(new tj7(null, rj7Var, krdVar));
        ch7 ch7Var = new ch7(this, (byte) 2);
        this.P = ch7Var;
        ch7Var.O = new rt0(this, (byte) 11);
        rj7Var.setLayoutManager(ch7Var);
        rj7Var.i(new rm3((byte) 9));
        lp2 lp2Var = new lp2(this, context, krdVar, b);
        this.O = lp2Var;
        rj7Var.setAdapter(lp2Var);
        rj7Var.setVerticalScrollBarEnabled(false);
        rj7Var.setOverScrollMode(2);
        qj7Var.addView(rj7Var, tzg.c(-2.0f, -1));
        kj7 kj7Var2 = new kj7(this, context, b2);
        this.K = kj7Var2;
        kj7Var.addView(kj7Var2, tzg.c(-1.0f, -1));
        this.d0 = new lj7(this, kj7Var2, i);
    }

    public final void a(e eVar) {
        t93 t93Var;
        if (this.h0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        kq7.w1(i).G0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.g0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.g0.setClipToPadding(false);
        this.g0.setPadding(0, 0, 0, an.M(24.0f));
        nj7 nj7Var = new nj7(5, this.c, this.b, getContext(), null);
        this.h0 = nj7Var;
        nj7Var.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setPadding(an.M(4.0f), an.M(22.0f), an.M(4.0f), an.M(22.0f));
        this.h0.setDelegate(new oj7(this, eVar));
        this.h0.setTop(false);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setVisibility(0);
        this.h0.setHint(qo6.M0(2131754436, null));
        this.h0.setBubbleOffset(an.M(-25.0f));
        this.h0.setMiniBubblesOffset(an.M(2.0f));
        this.J.addView(this.g0, tzg.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.g0.addView(this.h0, tzg.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.h0.setScaleY(0.4f);
        this.h0.setScaleX(0.4f);
        this.h0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = kq7.w1(i).f5;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            e38.f(i).b(this, e38.A3);
        } else {
            u();
        }
        nj7 nj7Var2 = this.h0;
        byte b = 1;
        if (nj7Var2 != null && !nj7Var2.k1) {
            nj7Var2.k1 = true;
            nj7Var2.l1 = true;
            x93 x93Var = nj7Var2.B0;
            if (x93Var != null && (t93Var = x93Var.m) != null && !t93Var.P1) {
                t93Var.P1 = true;
                t93Var.Q1 = true;
                nia niaVar = t93Var.l0;
                if (niaVar != null) {
                    niaVar.invalidate();
                }
                dia diaVar = t93Var.m0;
                if (diaVar != null) {
                    diaVar.invalidate();
                }
            }
        }
        new ka6(this.I, false, new gi7(this, b));
    }

    public final void b(int[] iArr) {
        rz rzVar = this.q0;
        if (rzVar == null) {
            this.Z.getLocationOnScreen(iArr);
            iArr[0] = xr1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) rzVar.c;
        bue bueVar = (bue) rzVar.d;
        if (!rzVar.b || (!bueVar.O3 && bueVar.isAttachedToWindow() && !bueVar.V1.isEmpty())) {
            int[] iArr3 = bueVar.P3;
            RectF rectF = bueVar.V1;
            bueVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            rzVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.r0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = an.M(22.0f) + ((i - this.Z.l()) - an.M(6.0f));
        iArr[1] = an.M(22.0f) + (iArr4[1] - this.Z.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        nj7 nj7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        if (!z && (nj7Var = this.h0) != null && this.i0) {
            nj7Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-an.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new t40((byte) 6, this, z2));
        this.C0.addListener(new x5(this, z, z2, runnable));
        this.C0.setInterpolator(d93.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(vh7 vh7Var) {
        qh7 j = j(vh7Var);
        if (j == null) {
            e(vh7Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((vh7) obj);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != e38.A3 || (messages_availableeffects = kq7.w1(this.c).f5) == null || messages_availableeffects.effects.isEmpty()) {
            return;
        }
        u();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        mj7 mj7Var = this.a0;
        if (mj7Var != null) {
            mj7Var.invalidate();
        }
        z12 z12Var = this.Z;
        if (z12Var != null) {
            z12Var.invalidate();
        }
        c(new gj7(this, (byte) 2), false);
        this.I.invalidate();
        e38.f(this.c).n(this, e38.A3);
    }

    public final void e(vh7 vh7Var) {
        wf2 wf2Var;
        rj7 rj7Var = this.N;
        if (rj7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= rj7Var.getChildCount()) {
                wf2Var = null;
                break;
            }
            View childAt = rj7Var.getChildAt(i2);
            if (childAt instanceof wf2) {
                wf2Var = (wf2) childAt;
                if (wf2Var.getMessageObject() == vh7Var) {
                    break;
                }
            }
            i2++;
        }
        wf2 wf2Var2 = wf2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == vh7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (wf2Var2 == null) {
            rj7Var.getAdapter().g(i3);
            return;
        }
        vh7Var.M1 = true;
        wf2Var2.M3(vh7Var, wf2Var2.getCurrentMessagesGroup(), wf2Var2.V2(), wf2Var2.W2(), wf2Var2.M2());
        rj7Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        q8b.f(false);
        q8b q8bVar = this.l0;
        if (q8bVar != null) {
            q8bVar.b(this.I);
        }
        super.dismiss();
        e38.f(this.c).n(this, e38.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = an.M(28.0f) + this.F0.c;
        float M2 = an.M(32.0f);
        RectF rectF = an.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.G0);
        this.F0.c(f8 + an.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        vh7 messageObject;
        if (this.t0 || this.h0 == null) {
            return 0L;
        }
        if (this.o0 != null) {
            this.t0 = true;
            return this.L;
        }
        wf2 wf2Var = this.T;
        if (wf2Var == null || (messageObject = wf2Var.getMessageObject()) == null) {
            return 0L;
        }
        TLRPC.Message message = messageObject.k;
        if ((message.flags2 & 4) == 0) {
            return 0L;
        }
        this.t0 = true;
        return message.effect;
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.x0;
    }

    public final qh7 j(vh7 vh7Var) {
        if (vh7Var.g1() == 0) {
            return null;
        }
        qh7 qh7Var = (qh7) this.S.f(vh7Var.g1());
        if (qh7Var == null || (qh7Var.d.size() > 1 && qh7Var.e(vh7Var) != null)) {
            return qh7Var;
        }
        return null;
    }

    public final /* synthetic */ void k() {
        super.dismiss();
    }

    public final /* synthetic */ void l() {
        super.dismiss();
    }

    public final void n(boolean z) {
        ch7 ch7Var;
        rj7 rj7Var = this.N;
        if (rj7Var == null || rj7Var.getAdapter() == null || (ch7Var = this.P) == null) {
            return;
        }
        int b = rj7Var.getAdapter().b();
        ch7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, an.M(12.0f), z);
        this.D0 = z;
    }

    public final void o(boolean z, float f) {
        rz rzVar = this.q0;
        if (rzVar != null) {
            bue bueVar = (bue) rzVar.d;
            bueVar.O3 = z;
            bueVar.invalidate();
        } else {
            z12 z12Var = this.Z;
            if (z12Var != null) {
                if (z) {
                    f = 0.0f;
                }
                z12Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.e0) {
            an.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        nj7 nj7Var = this.h0;
        if (nj7Var == null || nj7Var.getReactionsWindow() == null) {
            this.t0 = true;
            super.onBackPressed();
        } else {
            if (this.h0.getReactionsWindow().D) {
                return;
            }
            this.h0.getReactionsWindow().d();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        kj7 kj7Var = this.I;
        setContentView(kj7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = e38.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        kj7Var.setSystemUiVisibility(256);
        an.o3(kj7Var, !ord.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect b1;
        this.L = j;
        boolean i = this.S.i();
        ArrayList arrayList = this.Q;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        vh7 vh7Var = (size < 0 || size >= arrayList.size()) ? null : (vh7) arrayList.get(size);
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.h0 == null || (b1 = kq7.w1(this.c).b1(j)) == null) {
            return;
        }
        this.h0.setSelectedReactionAnimated(jm9.e(b1));
    }

    public final void q(y66 y66Var) {
        int i = ord.y8;
        krd krdVar = this.b;
        y66Var.W(ord.q1(0.06f, ord.u0(i, krdVar)));
        y66Var.T(this.n0, r1g.k(krdVar), false);
        ViewGroup viewGroup = y66Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, tzg.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        fv6 fv6Var;
        wf2 wf2Var;
        int i;
        int i2;
        wf2 wf2Var2;
        ArrayList arrayList2;
        qh7 qh7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            fv6Var = this.S;
            if (i3 >= size) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList.get(i3);
            if (vh7Var.J2()) {
                qh7 qh7Var2 = (qh7) fv6Var.f(vh7Var.h1());
                if (qh7Var2 == null) {
                    qh7Var2 = new qh7();
                    qh7Var2.n = false;
                    long g1 = vh7Var.g1();
                    qh7Var2.a = g1;
                    fv6Var.k(g1, qh7Var2);
                }
                ArrayList arrayList3 = qh7Var2.d;
                if (qh7Var2.e(vh7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(vh7Var);
                            break;
                        } else if (((vh7) arrayList3.get(i4)).i1() != vh7Var.i1()) {
                            i4++;
                        }
                    }
                }
            } else if (vh7Var.h1() != 0) {
                vh7Var.k.grouped_id = 0L;
                vh7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < fv6Var.m(); i5++) {
            ((qh7) fv6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.R;
            vh7 vh7Var2 = (vh7) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                wf2 wf2Var3 = this.E0;
                if (wf2Var3 == null) {
                    wf2 wf2Var4 = new wf2(getContext(), this.c, true, null, this.b);
                    this.E0 = wf2Var4;
                    wf2Var = wf2Var4;
                } else {
                    wf2Var = wf2Var3;
                }
                wf2Var.l6 = false;
                wf2Var.n6 = false;
                wf2Var.o6 = false;
                wf2Var.p6 = false;
                wf2Var.q6 = false;
                qh7 qh7Var3 = (qh7) fv6Var.f(vh7Var2.g1());
                kf2 kf2Var = wf2Var.X0;
                kf2Var.s0 = true;
                kf2 kf2Var2 = wf2Var.I7;
                kf2Var2.s0 = true;
                ImageReceiver imageReceiver = wf2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = wf2Var.N7;
                imageReceiver2.s0 = true;
                if (qh7Var3 != null) {
                    ArrayList arrayList5 = qh7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != qh7Var3.f.size()) {
                            qh7Var3.a();
                        }
                        wf2Var.ie = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            vh7 vh7Var3 = (vh7) arrayList5.get(i8);
                            nh7 e = qh7Var3.e(vh7Var3);
                            if (e == null || (e.l & 4) == 0) {
                                qh7 qh7Var4 = qh7Var3;
                                wf2Var2 = wf2Var;
                                arrayList2 = arrayList5;
                                qh7Var = qh7Var4;
                            } else {
                                wf2 wf2Var5 = wf2Var;
                                arrayList2 = arrayList5;
                                qh7Var = qh7Var3;
                                wf2Var5.L3(vh7Var3, qh7Var, false, false, false, false);
                                wf2Var2 = wf2Var5;
                                i2 += wf2Var2.j7;
                            }
                            i8++;
                            qh7 qh7Var5 = qh7Var;
                            arrayList5 = arrayList2;
                            wf2Var = wf2Var2;
                            qh7Var3 = qh7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                wf2Var.L3(vh7Var2, qh7Var3, false, false, false, false);
                kf2Var.s0 = false;
                kf2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                wf2Var.j4();
                i2 = wf2Var.j7;
            }
            this.R = Math.max(i7, i2);
            i6 = i + 1;
        }
        rj7 rj7Var = this.N;
        rj7Var.getAdapter().f();
        int b = rj7Var.getAdapter().b();
        this.P.h1(b > 10 ? b % 10 : 0, an.M(12.0f), true);
    }

    public final z12 s(z12 z12Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = z12Var;
        mj7 mj7Var = new mj7(this, getContext(), z12Var.d, this.b, z12Var, z);
        this.a0 = mj7Var;
        mj7Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        z12 z12Var2 = this.Z;
        mj7 mj7Var2 = this.a0;
        mj7Var2.K = z12Var2.K;
        mj7Var2.w0 = z12Var2.w0;
        mj7Var2.i0.t(z12Var2.i0.i, false, true);
        mj7Var2.j0 = z12Var2.j0;
        mj7Var2.setEmoji(z12Var2.n.f[0]);
        mj7Var2.i(z12Var2.x, z12Var2.w, true);
        mj7Var2.V.f(true, z12Var2.V.c);
        mj7Var2.I.f(true, z12Var2.I.c);
        int i = z12Var2.O;
        int i2 = z12Var2.P;
        mj7Var2.O = i;
        mj7Var2.P = i2;
        float f = z12Var2.S;
        float f2 = z12Var2.T;
        mj7Var2.S = f;
        mj7Var2.T = f2;
        this.a0.V.f(true, z12Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(z12Var.getWidth(), z12Var.getHeight()));
        z12 z12Var3 = this.Z;
        z12Var.getHeight();
        this.b0 = z12Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            q8b.f(true);
            super.show();
            final float alpha = this.Z.getAlpha();
            o(true, alpha);
            ica.d(new jhe() { // from class: ij7
                @Override // jhe
                public final void a(Object obj, Object obj2) {
                    vj7 vj7Var = vj7.this;
                    vj7Var.o(false, alpha);
                    vj7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    vj7Var.h = paint;
                    Bitmap bitmap = vj7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    vj7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    vj7Var.n = new Matrix();
                    ab5 ab5Var = vj7Var.m0;
                    ab5Var.b((Bitmap) obj2);
                    rn0.d(ab5Var, vj7Var.I);
                    ViewGroup viewGroup = vj7Var.c0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            kj7 kj7Var = this.K;
            if (kj7Var != null) {
                kj7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.F0 = j > 0 ? new eod(wib.j1(false, qo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, an.o()) : null;
        if (this.G0 == null) {
            Paint paint = new Paint(1);
            this.G0 = paint;
            paint.setColor(TLObject.FLAG_30);
        }
        this.N.invalidate();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.O.f();
                return;
            }
            vh7 vh7Var = (vh7) arrayList.get(i);
            if (vh7Var != null && (message = vh7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.spoiler = j > 0;
            }
            i++;
        }
    }

    public final void u() {
        if (this.i0) {
            return;
        }
        this.j0 = false;
        this.i0 = true;
        this.h0.m(null, null, true);
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(d93.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
