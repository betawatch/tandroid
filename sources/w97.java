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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class w97 extends Dialog implements ss7 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public hc2 E0;
    public ore F0;
    public Paint G0;
    public float H;
    public final l97 I;
    public final r97 J;
    public final l97 K;
    public long L;
    public cn M;
    public final s97 N;
    public final kl2 O;
    public final qv P;
    public final ArrayList Q;
    public int R;
    public final bm6 S;
    public hc2 T;
    public int U;
    public ux1 V;
    public final Paint W;
    public d X;
    public jw1 Y;
    public bz1 Z;
    public final Context a;
    public n97 a0;
    public final wue b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public ut5 d;
    public final m97 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public o97 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final rsa l0;
    public final f45 m0;
    public Matrix n;
    public final en0 n0;
    public RectF o0;
    public gk4 p0;
    public yy q0;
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
    public hc2 y0;
    public float z0;

    public w97(Context context, wue wueVar) {
        super(context, R.style.TransparentDialog);
        int i = zhf.w0;
        this.c = i;
        this.d = ut5.e;
        this.Q = new ArrayList();
        this.S = new bm6();
        final byte b = 1;
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        final byte b2 = 0;
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = wueVar;
        pm.T(getWindow());
        l97 l97Var = new l97(this, context, b);
        this.I = l97Var;
        this.l0 = rsa.d(1, l97Var, l97Var);
        l97Var.setOnClickListener(new View.OnClickListener(this) { // from class: k97
            public final /* synthetic */ w97 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                w97 w97Var = this.b;
                switch (b3) {
                    case 0:
                        w97Var.onBackPressed();
                        break;
                    default:
                        w97Var.onBackPressed();
                        break;
                }
            }
        });
        l97Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new x72(this, b));
        f45 f45Var = new f45();
        this.m0 = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.n0 = en0Var;
        en0Var.h = new xrf(l97Var);
        en0Var.i = l97Var;
        r97 r97Var = new r97(this, context, wueVar);
        this.J = r97Var;
        r97Var.setClipToPadding(false);
        l97Var.addView(r97Var, g2i.e(-1, -1, ws7.D1));
        bn3 bn3Var = new bn3((Object) this, (byte) 24);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(l97Var, bn3Var);
        s97 s97Var = new s97(this, context, wueVar);
        this.N = s97Var;
        s97Var.setOnClickListener(new View.OnClickListener(this) { // from class: k97
            public final /* synthetic */ w97 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                w97 w97Var = this.b;
                switch (b3) {
                    case 0:
                        w97Var.onBackPressed();
                        break;
                    default:
                        w97Var.onBackPressed();
                        break;
                }
            }
        });
        byte b3 = 14;
        s97Var.setOnItemClickListener(new si4(this, b3));
        s97Var.setOnScrollListener(new q87(this, b));
        s97Var.setItemAnimator(new u97(null, s97Var, wueVar));
        qv qvVar = new qv(this, (byte) 3);
        this.P = qvVar;
        qvVar.O = new rv(this, b3);
        s97Var.setLayoutManager(qvVar);
        s97Var.i(new di3((byte) 10));
        kl2 kl2Var = new kl2(this, context, wueVar, b);
        this.O = kl2Var;
        s97Var.setAdapter(kl2Var);
        s97Var.setVerticalScrollBarEnabled(false);
        s97Var.setOverScrollMode(2);
        r97Var.addView(s97Var, g2i.c(-2.0f, -1));
        l97 l97Var2 = new l97(this, context, b2);
        this.K = l97Var2;
        l97Var.addView(l97Var2, g2i.c(-1.0f, -1));
        this.d0 = new m97(this, l97Var2, i);
    }

    public final void a(e eVar) {
        j53 j53Var;
        if (this.h0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        gg7.w1(i).G0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.g0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.g0.setClipToPadding(false);
        this.g0.setPadding(0, 0, 0, pm.M(24.0f));
        o97 o97Var = new o97(5, this.c, this.b, getContext(), null);
        this.h0 = o97Var;
        o97Var.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setPadding(pm.M(4.0f), pm.M(22.0f), pm.M(4.0f), pm.M(22.0f));
        this.h0.setDelegate(new p97(this, eVar));
        this.h0.setTop(false);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setVisibility(0);
        this.h0.setHint(rf6.M0(2131754436, null));
        this.h0.setBubbleOffset(pm.M(-25.0f));
        this.h0.setMiniBubblesOffset(pm.M(2.0f));
        this.J.addView(this.g0, g2i.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.g0.addView(this.h0, g2i.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.h0.setScaleY(0.4f);
        this.h0.setScaleX(0.4f);
        this.h0.setAlpha(0.0f);
        cld cldVar = gg7.w1(i).f5;
        if (cldVar == null || cldVar.effects.isEmpty()) {
            ws7.f(i).b(this, ws7.A3);
        } else {
            u();
        }
        o97 o97Var2 = this.h0;
        byte b = 1;
        if (o97Var2 != null && !o97Var2.k1) {
            o97Var2.k1 = true;
            o97Var2.l1 = true;
            n53 n53Var = o97Var2.B0;
            if (n53Var != null && (j53Var = n53Var.m) != null && !j53Var.P1) {
                j53Var.P1 = true;
                j53Var.Q1 = true;
                n4a n4aVar = j53Var.l0;
                if (n4aVar != null) {
                    n4aVar.invalidate();
                }
                d4a d4aVar = j53Var.m0;
                if (d4aVar != null) {
                    d4aVar.invalidate();
                }
            }
        }
        new d16(this.I, false, new i87(this, b));
    }

    public final void b(int[] iArr) {
        yy yyVar = this.q0;
        if (yyVar == null) {
            this.Z.getLocationOnScreen(iArr);
            iArr[0] = vp1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) yyVar.c;
        lwf lwfVar = (lwf) yyVar.d;
        if (!yyVar.b || (!lwfVar.O3 && lwfVar.isAttachedToWindow() && !lwfVar.V1.isEmpty())) {
            int[] iArr3 = lwfVar.P3;
            RectF rectF = lwfVar.V1;
            lwfVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            yyVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.r0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = pm.M(22.0f) + ((i - this.Z.l()) - pm.M(6.0f));
        iArr[1] = pm.M(22.0f) + (iArr4[1] - this.Z.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        o97 o97Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        if (!z && (o97Var = this.h0) != null && this.i0) {
            o97Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-pm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new z30(this, z2, (byte) 6));
        this.C0.addListener(new y5(this, z, z2, runnable));
        this.C0.setInterpolator(t43.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(z77 z77Var) {
        u77 j = j(z77Var);
        if (j == null) {
            e(z77Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((z77) obj);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cld cldVar;
        if (i != ws7.A3 || (cldVar = gg7.w1(this.c).f5) == null || cldVar.effects.isEmpty()) {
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
        n97 n97Var = this.a0;
        if (n97Var != null) {
            n97Var.invalidate();
        }
        bz1 bz1Var = this.Z;
        if (bz1Var != null) {
            bz1Var.invalidate();
        }
        c(new h97(this, (byte) 2), false);
        this.I.invalidate();
        ws7.f(this.c).n(this, ws7.A3);
    }

    public final void e(z77 z77Var) {
        hc2 hc2Var;
        s97 s97Var = this.N;
        if (s97Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= s97Var.getChildCount()) {
                hc2Var = null;
                break;
            }
            View childAt = s97Var.getChildAt(i2);
            if (childAt instanceof hc2) {
                hc2Var = (hc2) childAt;
                if (hc2Var.getMessageObject() == z77Var) {
                    break;
                }
            }
            i2++;
        }
        hc2 hc2Var2 = hc2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == z77Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (hc2Var2 == null) {
            s97Var.getAdapter().g(i3);
            return;
        }
        z77Var.M1 = true;
        hc2Var2.O3(z77Var, hc2Var2.getCurrentMessagesGroup(), hc2Var2.X2(), hc2Var2.Y2(), hc2Var2.O2());
        s97Var.getAdapter().g(i3);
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
        rsa.f(false);
        rsa rsaVar = this.l0;
        if (rsaVar != null) {
            rsaVar.b(this.I);
        }
        super.dismiss();
        ws7.f(this.c).n(this, ws7.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = pm.M(28.0f) + this.F0.c;
        float M2 = pm.M(32.0f);
        RectF rectF = pm.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.G0);
        this.F0.c(f8 + pm.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        z77 messageObject;
        if (this.t0 || this.h0 == null) {
            return 0L;
        }
        if (this.o0 != null) {
            this.t0 = true;
            return this.L;
        }
        hc2 hc2Var = this.T;
        if (hc2Var == null || (messageObject = hc2Var.getMessageObject()) == null) {
            return 0L;
        }
        fac facVar = messageObject.k;
        if ((facVar.flags2 & 4) == 0) {
            return 0L;
        }
        this.t0 = true;
        return facVar.effect;
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.x0;
    }

    public final u77 j(z77 z77Var) {
        if (z77Var.h1() == 0) {
            return null;
        }
        u77 u77Var = (u77) this.S.f(z77Var.h1());
        if (u77Var == null || (u77Var.d.size() > 1 && u77Var.e(z77Var) != null)) {
            return u77Var;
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
        qv qvVar;
        s97 s97Var = this.N;
        if (s97Var == null || s97Var.getAdapter() == null || (qvVar = this.P) == null) {
            return;
        }
        int b = s97Var.getAdapter().b();
        qvVar.h1(z ? b > 10 ? b % 10 : 0 : b - 1, pm.M(12.0f), z);
        this.D0 = z;
    }

    public final void o(boolean z, float f) {
        yy yyVar = this.q0;
        if (yyVar != null) {
            lwf lwfVar = (lwf) yyVar.d;
            lwfVar.O3 = z;
            lwfVar.invalidate();
        } else {
            bz1 bz1Var = this.Z;
            if (bz1Var != null) {
                if (z) {
                    f = 0.0f;
                }
                bz1Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.e0) {
            pm.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        o97 o97Var = this.h0;
        if (o97Var == null || o97Var.getReactionsWindow() == null) {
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
        l97 l97Var = this.I;
        setContentView(l97Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ws7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        l97Var.setSystemUiVisibility(256);
        pm.o3(l97Var, !ave.I.o());
    }

    public final void p(long j) {
        alb b1;
        this.L = j;
        boolean i = this.S.i();
        ArrayList arrayList = this.Q;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        z77 z77Var = (size < 0 || size >= arrayList.size()) ? null : (z77) arrayList.get(size);
        if (z77Var != null) {
            fac facVar = z77Var.k;
            facVar.flags2 |= 4;
            facVar.effect = j;
        }
        if (this.h0 == null || (b1 = gg7.w1(this.c).b1(j)) == null) {
            return;
        }
        this.h0.setSelectedReactionAnimated(p99.d(b1));
    }

    public final void q(wx5 wx5Var) {
        int i = ave.y8;
        wue wueVar = this.b;
        wx5Var.W(ave.q1(0.06f, ave.u0(i, wueVar)));
        wx5Var.T(this.n0, u3h.k(wueVar), false);
        ViewGroup viewGroup = wx5Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, g2i.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        bm6 bm6Var;
        hc2 hc2Var;
        int i;
        int i2;
        hc2 hc2Var2;
        ArrayList arrayList2;
        u77 u77Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            bm6Var = this.S;
            if (i3 >= size) {
                break;
            }
            z77 z77Var = (z77) arrayList.get(i3);
            if (z77Var.L2()) {
                u77 u77Var2 = (u77) bm6Var.f(z77Var.i1());
                if (u77Var2 == null) {
                    u77Var2 = new u77();
                    u77Var2.n = false;
                    long h1 = z77Var.h1();
                    u77Var2.a = h1;
                    bm6Var.k(h1, u77Var2);
                }
                ArrayList arrayList3 = u77Var2.d;
                if (u77Var2.e(z77Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(z77Var);
                            break;
                        } else if (((z77) arrayList3.get(i4)).j1() != z77Var.j1()) {
                            i4++;
                        }
                    }
                }
            } else if (z77Var.i1() != 0) {
                z77Var.k.grouped_id = 0L;
                z77Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < bm6Var.m(); i5++) {
            ((u77) bm6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.R;
            z77 z77Var2 = (z77) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                hc2 hc2Var3 = this.E0;
                if (hc2Var3 == null) {
                    hc2 hc2Var4 = new hc2(getContext(), this.c, true, null, this.b);
                    this.E0 = hc2Var4;
                    hc2Var = hc2Var4;
                } else {
                    hc2Var = hc2Var3;
                }
                hc2Var.l6 = false;
                hc2Var.n6 = false;
                hc2Var.o6 = false;
                hc2Var.p6 = false;
                hc2Var.q6 = false;
                u77 u77Var3 = (u77) bm6Var.f(z77Var2.h1());
                vb2 vb2Var = hc2Var.X0;
                vb2Var.s0 = true;
                vb2 vb2Var2 = hc2Var.I7;
                vb2Var2.s0 = true;
                ImageReceiver imageReceiver = hc2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = hc2Var.N7;
                imageReceiver2.s0 = true;
                if (u77Var3 != null) {
                    ArrayList arrayList5 = u77Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != u77Var3.f.size()) {
                            u77Var3.a();
                        }
                        hc2Var.we = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            z77 z77Var3 = (z77) arrayList5.get(i8);
                            r77 e = u77Var3.e(z77Var3);
                            if (e == null || (e.l & 4) == 0) {
                                u77 u77Var4 = u77Var3;
                                hc2Var2 = hc2Var;
                                arrayList2 = arrayList5;
                                u77Var = u77Var4;
                            } else {
                                hc2 hc2Var5 = hc2Var;
                                arrayList2 = arrayList5;
                                u77Var = u77Var3;
                                hc2Var5.N3(z77Var3, u77Var, false, false, false, false);
                                hc2Var2 = hc2Var5;
                                i2 += hc2Var2.j7;
                            }
                            i8++;
                            u77 u77Var5 = u77Var;
                            arrayList5 = arrayList2;
                            hc2Var = hc2Var2;
                            u77Var3 = u77Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                hc2Var.N3(z77Var2, u77Var3, false, false, false, false);
                vb2Var.s0 = false;
                vb2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                hc2Var.n4();
                i2 = hc2Var.j7;
            }
            this.R = Math.max(i7, i2);
            i6 = i + 1;
        }
        s97 s97Var = this.N;
        s97Var.getAdapter().f();
        int b = s97Var.getAdapter().b();
        this.P.h1(b > 10 ? b % 10 : 0, pm.M(12.0f), true);
    }

    public final bz1 s(bz1 bz1Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = bz1Var;
        n97 n97Var = new n97(this, getContext(), bz1Var.d, this.b, bz1Var, z);
        this.a0 = n97Var;
        n97Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        bz1 bz1Var2 = this.Z;
        n97 n97Var2 = this.a0;
        n97Var2.K = bz1Var2.K;
        n97Var2.w0 = bz1Var2.w0;
        n97Var2.i0.t(bz1Var2.i0.i, false, true);
        n97Var2.j0 = bz1Var2.j0;
        n97Var2.setEmoji(bz1Var2.n.f[0]);
        n97Var2.i(bz1Var2.x, bz1Var2.w, true);
        n97Var2.V.f(true, bz1Var2.V.c);
        n97Var2.I.f(true, bz1Var2.I.c);
        int i = bz1Var2.O;
        int i2 = bz1Var2.P;
        n97Var2.O = i;
        n97Var2.P = i2;
        float f = bz1Var2.S;
        float f2 = bz1Var2.T;
        n97Var2.S = f;
        n97Var2.T = f2;
        this.a0.V.f(true, bz1Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(bz1Var.getWidth(), bz1Var.getHeight()));
        bz1 bz1Var3 = this.Z;
        bz1Var.getHeight();
        this.b0 = bz1Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            rsa.f(true);
            super.show();
            final float alpha = this.Z.getAlpha();
            o(true, alpha);
            ny9.d(new rjf() { // from class: j97
                @Override // rjf
                public final void a(Object obj, Object obj2) {
                    w97 w97Var = w97.this;
                    w97Var.o(false, alpha);
                    w97Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    w97Var.h = paint;
                    Bitmap bitmap = w97Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    w97Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    w97Var.n = new Matrix();
                    f45 f45Var = w97Var.m0;
                    f45Var.b((Bitmap) obj2);
                    pm0.d(f45Var, w97Var.I);
                    ViewGroup viewGroup = w97Var.c0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            l97 l97Var = this.K;
            if (l97Var != null) {
                l97Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        fac facVar;
        mfc mfcVar;
        this.F0 = j > 0 ? new ore(n2b.j1(false, rf6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pm.o()) : null;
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
            z77 z77Var = (z77) arrayList.get(i);
            if (z77Var != null && (facVar = z77Var.k) != null && (mfcVar = facVar.media) != null) {
                mfcVar.spoiler = j > 0;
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
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(t43.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
