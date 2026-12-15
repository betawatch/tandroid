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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class yc7 extends Dialog implements kv7 {
    public boolean A0;
    public yd2 B0;
    public mub C0;
    public Paint D0;
    public float E;
    public final nc7 F;
    public final tc7 G;
    public final nc7 H;
    public long I;
    public om J;
    public final uc7 K;
    public final on2 L;
    public final ea7 M;
    public final ArrayList N;
    public int O;
    public final ro6 P;
    public yd2 Q;
    public int R;
    public az1 S;
    public final Paint T;
    public c U;
    public qx1 V;
    public i02 W;
    public pc7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final oc7 a0;
    public final rxb b;
    public boolean b0;
    public final int c;
    public float c0;
    public sw5 d;
    public FrameLayout d0;
    public Bitmap e;
    public qc7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final yya i0;
    public final f55 j0;
    public final tm0 k0;
    public RectF l0;
    public tl4 m0;
    public Matrix n;
    public oy n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public yd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public yc7(Context context, rxb rxbVar) {
        super(context, R.style.TransparentDialog);
        int i = wkc.t0;
        this.c = i;
        this.d = sw5.e;
        this.N = new ArrayList();
        this.P = new ro6();
        final byte b = 1;
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        final byte b2 = 0;
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = rxbVar;
        bm.T(getWindow());
        nc7 nc7Var = new nc7(this, context, b);
        this.F = nc7Var;
        this.i0 = yya.d(1, nc7Var, nc7Var);
        nc7Var.setOnClickListener(new View.OnClickListener(this) { // from class: mc7
            public final /* synthetic */ yc7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yc7 yc7Var = this.b;
                switch (b3) {
                    case 0:
                        yc7Var.onBackPressed();
                        break;
                    default:
                        yc7Var.onBackPressed();
                        break;
                }
            }
        });
        nc7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, b));
        f55 f55Var = new f55();
        this.j0 = f55Var;
        tm0 tm0Var = new tm0(f55Var, f55Var, f55Var);
        this.k0 = tm0Var;
        tm0Var.h = new ysc(nc7Var);
        tm0Var.i = nc7Var;
        tc7 tc7Var = new tc7(this, context, rxbVar);
        this.G = tc7Var;
        tc7Var.setClipToPadding(false);
        nc7Var.addView(tc7Var, x2f.e(-1, -1, ov7.D1));
        t64 t64Var = new t64(this);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(nc7Var, t64Var);
        uc7 uc7Var = new uc7(this, context, rxbVar);
        this.K = uc7Var;
        uc7Var.setOnClickListener(new View.OnClickListener(this) { // from class: mc7
            public final /* synthetic */ yc7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yc7 yc7Var = this.b;
                switch (b3) {
                    case 0:
                        yc7Var.onBackPressed();
                        break;
                    default:
                        yc7Var.onBackPressed();
                        break;
                }
            }
        });
        uc7Var.setOnItemClickListener(new xk4(this, (byte) 13));
        uc7Var.setOnScrollListener(new br2(this, (byte) 28));
        uc7Var.setItemAnimator(new wc7(null, uc7Var, rxbVar));
        ea7 ea7Var = new ea7(this, (byte) 2);
        this.M = ea7Var;
        byte b3 = 10;
        ea7Var.O = new is1(this, b3);
        uc7Var.setLayoutManager(ea7Var);
        uc7Var.i(new js1(b3));
        on2 on2Var = new on2(this, context, rxbVar, b);
        this.L = on2Var;
        uc7Var.setAdapter(on2Var);
        uc7Var.setVerticalScrollBarEnabled(false);
        uc7Var.setOverScrollMode(2);
        tc7Var.addView(uc7Var, x2f.c(-2.0f, -1));
        nc7 nc7Var2 = new nc7(this, context, b2);
        this.H = nc7Var2;
        nc7Var.addView(nc7Var2, x2f.c(-1.0f, -1));
        this.a0 = new oc7(this, nc7Var2, i);
    }

    public final void a(e eVar) {
        v73 v73Var;
        if (this.e0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        ij7.s1(i).E0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.d0 = frameLayout;
        byte b = 0;
        frameLayout.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.d0.setPadding(0, 0, 0, bm.M(24.0f));
        qc7 qc7Var = new qc7(5, this.c, this.b, getContext(), null);
        this.e0 = qc7Var;
        qc7Var.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setPadding(bm.M(4.0f), bm.M(22.0f), bm.M(4.0f), bm.M(22.0f));
        this.e0.setDelegate(new rc7(this, eVar));
        this.e0.setTop(false);
        this.e0.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setVisibility(0);
        this.e0.setHint(fi6.M0(2131754436, null));
        this.e0.setBubbleOffset(bm.M(-25.0f));
        this.e0.setMiniBubblesOffset(bm.M(2.0f));
        this.G.addView(this.d0, x2f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d0.addView(this.e0, x2f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.setScaleY(0.4f);
        this.e0.setScaleX(0.4f);
        this.e0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = ij7.s1(i).b5;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            ov7.f(i).b(this, ov7.x3);
        } else {
            u();
        }
        qc7 qc7Var2 = this.e0;
        if (qc7Var2 != null && !qc7Var2.h1) {
            qc7Var2.h1 = true;
            qc7Var2.i1 = true;
            z73 z73Var = qc7Var2.y0;
            if (z73Var != null && (v73Var = z73Var.m) != null && !v73Var.M1) {
                v73Var.M1 = true;
                v73Var.N1 = true;
                f9a f9aVar = v73Var.i0;
                if (f9aVar != null) {
                    f9aVar.invalidate();
                }
                v8a v8aVar = v73Var.j0;
                if (v8aVar != null) {
                    v8aVar.invalidate();
                }
            }
        }
        new b46(this.F, false, new lc7(this, b));
    }

    public final void b(int[] iArr) {
        oy oyVar = this.n0;
        if (oyVar == null) {
            this.W.getLocationOnScreen(iArr);
            iArr[0] = ds1.k(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) oyVar.c;
        nxc nxcVar = (nxc) oyVar.d;
        if (!oyVar.b || (!nxcVar.L3 && nxcVar.isAttachedToWindow() && !nxcVar.S1.isEmpty())) {
            int[] iArr3 = nxcVar.M3;
            RectF rectF = nxcVar.S1;
            nxcVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            oyVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.o0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = bm.M(22.0f) + ((i - this.W.l()) - bm.M(6.0f));
        iArr[1] = bm.M(22.0f) + (iArr4[1] - this.W.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        qc7 qc7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        if (!z && (qc7Var = this.e0) != null && this.f0) {
            qc7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new k30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(f73.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(xa7 xa7Var) {
        sa7 j = j(xa7Var);
        if (j == null) {
            e(xa7Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((xa7) obj);
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != ov7.x3 || (messages_availableeffects = ij7.s1(this.c).b5) == null || messages_availableeffects.effects.isEmpty()) {
            return;
        }
        u();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        pc7 pc7Var = this.X;
        if (pc7Var != null) {
            pc7Var.invalidate();
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            i02Var.invalidate();
        }
        c(new ic7(this, (byte) 2), false);
        this.F.invalidate();
        ov7.f(this.c).n(this, ov7.x3);
    }

    public final void e(xa7 xa7Var) {
        yd2 yd2Var;
        uc7 uc7Var = this.K;
        if (uc7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= uc7Var.getChildCount()) {
                yd2Var = null;
                break;
            }
            View childAt = uc7Var.getChildAt(i2);
            if (childAt instanceof yd2) {
                yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == xa7Var) {
                    break;
                }
            }
            i2++;
        }
        yd2 yd2Var2 = yd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == xa7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yd2Var2 == null) {
            uc7Var.getAdapter().g(i3);
            return;
        }
        xa7Var.M1 = true;
        yd2Var2.A3(xa7Var, yd2Var2.getCurrentMessagesGroup(), yd2Var2.K2(), yd2Var2.L2(), yd2Var2.B2(), false);
        uc7Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        yya.f(false);
        yya yyaVar = this.i0;
        if (yyaVar != null) {
            yyaVar.b(this.F);
        }
        super.dismiss();
        ov7.f(this.c).n(this, ov7.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 == null || this.D0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = bm.M(28.0f) + this.C0.c;
        float M2 = bm.M(32.0f);
        RectF rectF = bm.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.D0);
        this.C0.c(f8 + bm.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        xa7 messageObject;
        if (this.q0 || this.e0 == null) {
            return 0L;
        }
        if (this.l0 != null) {
            this.q0 = true;
            return this.I;
        }
        yd2 yd2Var = this.Q;
        if (yd2Var == null || (messageObject = yd2Var.getMessageObject()) == null) {
            return 0L;
        }
        TLRPC.Message message = messageObject.k;
        if ((message.flags2 & 4) == 0) {
            return 0L;
        }
        this.q0 = true;
        return message.effect;
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.u0;
    }

    public final sa7 j(xa7 xa7Var) {
        if (xa7Var.d1() == 0) {
            return null;
        }
        sa7 sa7Var = (sa7) this.P.f(xa7Var.d1());
        if (sa7Var == null || (sa7Var.d.size() > 1 && sa7Var.d(xa7Var) != null)) {
            return sa7Var;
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
        ea7 ea7Var;
        uc7 uc7Var = this.K;
        if (uc7Var == null || uc7Var.getAdapter() == null || (ea7Var = this.M) == null) {
            return;
        }
        int b = uc7Var.getAdapter().b();
        ea7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, bm.M(12.0f), z);
        this.A0 = z;
    }

    public final void o(boolean z, float f) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            nxc nxcVar = (nxc) oyVar.d;
            nxcVar.L3 = z;
            nxcVar.invalidate();
        } else {
            i02 i02Var = this.W;
            if (i02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                i02Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.b0) {
            bm.w1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        qc7 qc7Var = this.e0;
        if (qc7Var == null || qc7Var.getReactionsWindow() == null) {
            this.q0 = true;
            super.onBackPressed();
        } else {
            if (this.e0.getReactionsWindow().D) {
                return;
            }
            this.e0.getReactionsWindow().d();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        nc7 nc7Var = this.F;
        setContentView(nc7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ov7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        nc7Var.setSystemUiVisibility(256);
        bm.m3(nc7Var, !vxb.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i = this.P.i();
        ArrayList arrayList = this.N;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        xa7 xa7Var = (size < 0 || size >= arrayList.size()) ? null : (xa7) arrayList.get(size);
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 == null || (Z0 = ij7.s1(this.c).Z0(j)) == null) {
            return;
        }
        this.e0.setSelectedReactionAnimated(ud9.e(Z0));
    }

    public final void q(q06 q06Var) {
        int i = vxb.y8;
        rxb rxbVar = this.b;
        q06Var.W(vxb.p1(0.06f, vxb.u0(i, rxbVar)));
        q06Var.T(this.k0, g4e.k(rxbVar), false);
        ViewGroup viewGroup = q06Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, x2f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        ro6 ro6Var;
        yd2 yd2Var;
        int i;
        int i2;
        yd2 yd2Var2;
        ArrayList arrayList2;
        sa7 sa7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            ro6Var = this.P;
            if (i3 >= size) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList.get(i3);
            if (xa7Var.B2()) {
                sa7 sa7Var2 = (sa7) ro6Var.f(xa7Var.e1());
                if (sa7Var2 == null) {
                    sa7Var2 = new sa7();
                    sa7Var2.n = false;
                    long d1 = xa7Var.d1();
                    sa7Var2.a = d1;
                    ro6Var.k(d1, sa7Var2);
                }
                ArrayList arrayList3 = sa7Var2.d;
                if (sa7Var2.d(xa7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(xa7Var);
                            break;
                        } else if (((xa7) arrayList3.get(i4)).f1() != xa7Var.f1()) {
                            i4++;
                        }
                    }
                }
            } else if (xa7Var.e1() != 0) {
                xa7Var.k.grouped_id = 0L;
                xa7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < ro6Var.m(); i5++) {
            ((sa7) ro6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.O;
            xa7 xa7Var2 = (xa7) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                yd2 yd2Var3 = this.B0;
                if (yd2Var3 == null) {
                    yd2 yd2Var4 = new yd2(getContext(), this.c, true, null, this.b);
                    this.B0 = yd2Var4;
                    yd2Var = yd2Var4;
                } else {
                    yd2Var = yd2Var3;
                }
                yd2Var.i6 = false;
                yd2Var.k6 = false;
                yd2Var.l6 = false;
                yd2Var.m6 = false;
                yd2Var.n6 = false;
                sa7 sa7Var3 = (sa7) ro6Var.f(xa7Var2.d1());
                hm hmVar = yd2Var.U0;
                hmVar.p0 = true;
                ImageReceiver imageReceiver = yd2Var.F7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yd2Var.Y7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yd2Var.K7;
                imageReceiver3.p0 = true;
                if (sa7Var3 != null) {
                    ArrayList arrayList5 = sa7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != sa7Var3.f.size()) {
                            sa7Var3.a();
                        }
                        yd2Var.Rd = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            xa7 xa7Var3 = (xa7) arrayList5.get(i8);
                            pa7 d = sa7Var3.d(xa7Var3);
                            if (d == null || (d.l & 4) == 0) {
                                sa7 sa7Var4 = sa7Var3;
                                yd2Var2 = yd2Var;
                                arrayList2 = arrayList5;
                                sa7Var = sa7Var4;
                            } else {
                                yd2 yd2Var5 = yd2Var;
                                arrayList2 = arrayList5;
                                sa7Var = sa7Var3;
                                yd2Var5.z3(xa7Var3, sa7Var, false, false, false, false);
                                yd2Var2 = yd2Var5;
                                i2 += yd2Var2.g7;
                            }
                            i8++;
                            sa7 sa7Var5 = sa7Var;
                            arrayList5 = arrayList2;
                            yd2Var = yd2Var2;
                            sa7Var3 = sa7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                yd2Var.z3(xa7Var2, sa7Var3, false, false, false, false);
                hmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yd2Var.W3();
                i2 = yd2Var.g7;
            }
            this.O = Math.max(i7, i2);
            i6 = i + 1;
        }
        uc7 uc7Var = this.K;
        uc7Var.getAdapter().f();
        int b = uc7Var.getAdapter().b();
        this.M.h1(b > 10 ? b % 10 : 0, bm.M(12.0f), true);
    }

    public final i02 s(i02 i02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = i02Var;
        pc7 pc7Var = new pc7(this, getContext(), i02Var.d, this.b, i02Var, z);
        this.X = pc7Var;
        pc7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        i02 i02Var2 = this.W;
        pc7 pc7Var2 = this.X;
        pc7Var2.H = i02Var2.H;
        pc7Var2.t0 = i02Var2.t0;
        pc7Var2.f0.t(i02Var2.f0.i, false, true);
        pc7Var2.g0 = i02Var2.g0;
        pc7Var2.setEmoji(i02Var2.n.f[0]);
        pc7Var2.i(i02Var2.x, i02Var2.w, true);
        pc7Var2.S.e(true, i02Var2.S.c);
        pc7Var2.F.e(true, i02Var2.F.c);
        int i = i02Var2.L;
        int i2 = i02Var2.M;
        pc7Var2.L = i;
        pc7Var2.M = i2;
        float f = i02Var2.P;
        float f2 = i02Var2.Q;
        pc7Var2.P = f;
        pc7Var2.Q = f2;
        this.X.S.e(true, i02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(i02Var.getWidth(), i02Var.getHeight()));
        i02 i02Var3 = this.W;
        i02Var.getHeight();
        this.Y = i02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            yya.f(true);
            super.show();
            final float alpha = this.W.getAlpha();
            o(true, alpha);
            g3a.d(new jmc() { // from class: kc7
                @Override // jmc
                public final void a(Object obj, Object obj2) {
                    yc7 yc7Var = yc7.this;
                    yc7Var.o(false, alpha);
                    yc7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    yc7Var.h = paint;
                    Bitmap bitmap = yc7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    yc7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    yc7Var.n = new Matrix();
                    f55 f55Var = yc7Var.j0;
                    f55Var.c((Bitmap) obj2);
                    em0.d(f55Var, yc7Var.F);
                    ViewGroup viewGroup = yc7Var.Z;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            nc7 nc7Var = this.H;
            if (nc7Var != null) {
                nc7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.C0 = j > 0 ? new mub(g9b.c1(false, fi6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o()) : null;
        if (this.D0 == null) {
            Paint paint = new Paint(1);
            this.D0 = paint;
            paint.setColor(TLObject.FLAG_30);
        }
        this.K.invalidate();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                this.L.f();
                return;
            }
            xa7 xa7Var = (xa7) arrayList.get(i);
            if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.spoiler = j > 0;
            }
            i++;
        }
    }

    public final void u() {
        if (this.f0) {
            return;
        }
        this.g0 = false;
        this.f0 = true;
        this.e0.m(null, null, true);
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(f73.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
