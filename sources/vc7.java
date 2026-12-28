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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class vc7 extends Dialog implements uv7 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public od2 E0;
    public qfe F0;
    public Paint G0;
    public float H;
    public final jc7 I;
    public final pc7 J;
    public final jc7 K;
    public long L;
    public an M;
    public final qc7 N;
    public final wm2 O;
    public final ea7 P;
    public final ArrayList Q;
    public int R;
    public final xo6 S;
    public od2 T;
    public int U;
    public uy1 V;
    public final Paint W;
    public d X;
    public lx1 Y;
    public e02 Z;
    public final Context a;
    public lc7 a0;
    public final wie b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public dx5 d;
    public final kc7 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public mc7 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final oxa l0;
    public final y65 m0;
    public Matrix n;
    public final kn0 n0;
    public RectF o0;
    public sm4 p0;
    public cz q0;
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
    public od2 y0;
    public float z0;

    public vc7(Context context, wie wieVar) {
        super(context, R.style.TransparentDialog);
        int i = b6f.w0;
        this.c = i;
        this.d = dx5.e;
        this.Q = new ArrayList();
        this.S = new xo6();
        final byte b = 1;
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        final byte b2 = 0;
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = wieVar;
        nm.T(getWindow());
        jc7 jc7Var = new jc7(this, context, b);
        this.I = jc7Var;
        this.l0 = oxa.d(1, jc7Var, jc7Var);
        jc7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic7
            public final /* synthetic */ vc7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vc7 vc7Var = this.b;
                switch (b3) {
                    case 0:
                        vc7Var.onBackPressed();
                        break;
                    default:
                        vc7Var.onBackPressed();
                        break;
                }
            }
        });
        jc7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, b));
        y65 y65Var = new y65();
        this.m0 = y65Var;
        kn0 kn0Var = new kn0(y65Var, y65Var, y65Var);
        this.n0 = kn0Var;
        kn0Var.h = new wff(jc7Var);
        kn0Var.i = jc7Var;
        pc7 pc7Var = new pc7(this, context, wieVar);
        this.J = pc7Var;
        pc7Var.setClipToPadding(false);
        jc7Var.addView(pc7Var, nqh.e(-1, -1, yv7.D1));
        bf3 bf3Var = new bf3((Object) this, (byte) 24);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(jc7Var, bf3Var);
        qc7 qc7Var = new qc7(this, context, wieVar);
        this.N = qc7Var;
        qc7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic7
            public final /* synthetic */ vc7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vc7 vc7Var = this.b;
                switch (b3) {
                    case 0:
                        vc7Var.onBackPressed();
                        break;
                    default:
                        vc7Var.onBackPressed();
                        break;
                }
            }
        });
        qc7Var.setOnItemClickListener(new dl4(this, (byte) 14));
        qc7Var.setOnScrollListener(new rc7(this, b2));
        qc7Var.setItemAnimator(new tc7(null, qc7Var, wieVar));
        ea7 ea7Var = new ea7(this, (byte) 2);
        this.P = ea7Var;
        ea7Var.O = new ts0(this, (byte) 12);
        qc7Var.setLayoutManager(ea7Var);
        qc7Var.i(new tj3((byte) 10));
        wm2 wm2Var = new wm2(this, context, wieVar, b);
        this.O = wm2Var;
        qc7Var.setAdapter(wm2Var);
        qc7Var.setVerticalScrollBarEnabled(false);
        qc7Var.setOverScrollMode(2);
        pc7Var.addView(qc7Var, nqh.c(-2.0f, -1));
        jc7 jc7Var2 = new jc7(this, context, b2);
        this.K = jc7Var2;
        jc7Var.addView(jc7Var2, nqh.c(-1.0f, -1));
        this.d0 = new kc7(this, jc7Var2, i);
    }

    public final void a(e eVar) {
        x63 x63Var;
        if (this.h0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        gj7.w1(i).G0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.g0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.g0.setClipToPadding(false);
        this.g0.setPadding(0, 0, 0, nm.M(24.0f));
        mc7 mc7Var = new mc7(5, this.c, this.b, getContext(), null);
        this.h0 = mc7Var;
        mc7Var.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setPadding(nm.M(4.0f), nm.M(22.0f), nm.M(4.0f), nm.M(22.0f));
        this.h0.setDelegate(new nc7(this, eVar));
        this.h0.setTop(false);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setVisibility(0);
        this.h0.setHint(ki6.M0(2131754436, null));
        this.h0.setBubbleOffset(nm.M(-25.0f));
        this.h0.setMiniBubblesOffset(nm.M(2.0f));
        this.J.addView(this.g0, nqh.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.g0.addView(this.h0, nqh.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.h0.setScaleY(0.4f);
        this.h0.setScaleX(0.4f);
        this.h0.setAlpha(0.0f);
        cad cadVar = gj7.w1(i).f5;
        if (cadVar == null || cadVar.effects.isEmpty()) {
            yv7.f(i).b(this, yv7.A3);
        } else {
            u();
        }
        mc7 mc7Var2 = this.h0;
        if (mc7Var2 != null && !mc7Var2.k1) {
            mc7Var2.k1 = true;
            mc7Var2.l1 = true;
            b73 b73Var = mc7Var2.B0;
            if (b73Var != null && (x63Var = b73Var.m) != null && !x63Var.P1) {
                x63Var.P1 = true;
                x63Var.Q1 = true;
                t8a t8aVar = x63Var.l0;
                if (t8aVar != null) {
                    t8aVar.invalidate();
                }
                j8a j8aVar = x63Var.m0;
                if (j8aVar != null) {
                    j8aVar.invalidate();
                }
            }
        }
        new n46(this.I, false, new gb7(this, (byte) 1));
    }

    public final void b(int[] iArr) {
        cz czVar = this.q0;
        if (czVar == null) {
            this.Z.getLocationOnScreen(iArr);
            iArr[0] = mq1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) czVar.c;
        nkf nkfVar = (nkf) czVar.d;
        if (!czVar.b || (!nkfVar.O3 && nkfVar.isAttachedToWindow() && !nkfVar.V1.isEmpty())) {
            int[] iArr3 = nkfVar.P3;
            RectF rectF = nkfVar.V1;
            nkfVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            czVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.r0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = nm.M(22.0f) + ((i - this.Z.l()) - nm.M(6.0f));
        iArr[1] = nm.M(22.0f) + (iArr4[1] - this.Z.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        mc7 mc7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            m8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        if (!z && (mc7Var = this.h0) != null && this.i0) {
            mc7Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-nm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new e40(this, z2, (byte) 6));
        this.C0.addListener(new w5(this, z, z2, runnable));
        this.C0.setInterpolator(h63.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(xa7 xa7Var) {
        ra7 j = j(xa7Var);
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cad cadVar;
        if (i != yv7.A3 || (cadVar = gj7.w1(this.c).f5) == null || cadVar.effects.isEmpty()) {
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
        lc7 lc7Var = this.a0;
        if (lc7Var != null) {
            lc7Var.invalidate();
        }
        e02 e02Var = this.Z;
        if (e02Var != null) {
            e02Var.invalidate();
        }
        c(new fc7(this, (byte) 2), false);
        this.I.invalidate();
        yv7.f(this.c).n(this, yv7.A3);
    }

    public final void e(xa7 xa7Var) {
        od2 od2Var;
        qc7 qc7Var = this.N;
        if (qc7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= qc7Var.getChildCount()) {
                od2Var = null;
                break;
            }
            View childAt = qc7Var.getChildAt(i2);
            if (childAt instanceof od2) {
                od2Var = (od2) childAt;
                if (od2Var.getMessageObject() == xa7Var) {
                    break;
                }
            }
            i2++;
        }
        od2 od2Var2 = od2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == xa7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (od2Var2 == null) {
            qc7Var.getAdapter().g(i3);
            return;
        }
        xa7Var.M1 = true;
        od2Var2.M3(xa7Var, od2Var2.getCurrentMessagesGroup(), od2Var2.V2(), od2Var2.W2(), od2Var2.M2());
        qc7Var.getAdapter().g(i3);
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
        oxa.f(false);
        oxa oxaVar = this.l0;
        if (oxaVar != null) {
            oxaVar.b(this.I);
        }
        super.dismiss();
        yv7.f(this.c).n(this, yv7.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = nm.M(28.0f) + this.F0.c;
        float M2 = nm.M(32.0f);
        RectF rectF = nm.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.G0);
        this.F0.c(f8 + nm.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        xa7 messageObject;
        if (this.t0 || this.h0 == null) {
            return 0L;
        }
        if (this.o0 != null) {
            this.t0 = true;
            return this.L;
        }
        od2 od2Var = this.T;
        if (od2Var == null || (messageObject = od2Var.getMessageObject()) == null) {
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

    public final ra7 j(xa7 xa7Var) {
        if (xa7Var.h1() == 0) {
            return null;
        }
        ra7 ra7Var = (ra7) this.S.f(xa7Var.h1());
        if (ra7Var == null || (ra7Var.d.size() > 1 && ra7Var.e(xa7Var) != null)) {
            return ra7Var;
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
        qc7 qc7Var = this.N;
        if (qc7Var == null || qc7Var.getAdapter() == null || (ea7Var = this.P) == null) {
            return;
        }
        int b = qc7Var.getAdapter().b();
        ea7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, nm.M(12.0f), z);
        this.D0 = z;
    }

    public final void o(boolean z, float f) {
        cz czVar = this.q0;
        if (czVar != null) {
            nkf nkfVar = (nkf) czVar.d;
            nkfVar.O3 = z;
            nkfVar.invalidate();
        } else {
            e02 e02Var = this.Z;
            if (e02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                e02Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.e0) {
            nm.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        mc7 mc7Var = this.h0;
        if (mc7Var == null || mc7Var.getReactionsWindow() == null) {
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
        jc7 jc7Var = this.I;
        setContentView(jc7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = yv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        jc7Var.setSystemUiVisibility(256);
        nm.o3(jc7Var, !aje.I.o());
    }

    public final void p(long j) {
        cqb b1;
        this.L = j;
        boolean i = this.S.i();
        ArrayList arrayList = this.Q;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        xa7 xa7Var = (size < 0 || size >= arrayList.size()) ? null : (xa7) arrayList.get(size);
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.h0 == null || (b1 = gj7.w1(this.c).b1(j)) == null) {
            return;
        }
        this.h0.setSelectedReactionAnimated(id9.d(b1));
    }

    public final void q(g16 g16Var) {
        int i = aje.y8;
        wie wieVar = this.b;
        g16Var.W(aje.q1(0.06f, aje.u0(i, wieVar)));
        g16Var.T(this.n0, ksg.k(wieVar), false);
        ViewGroup viewGroup = g16Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, nqh.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        xo6 xo6Var;
        od2 od2Var;
        int i;
        int i2;
        od2 od2Var2;
        ArrayList arrayList2;
        ra7 ra7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            xo6Var = this.S;
            if (i3 >= size) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList.get(i3);
            if (xa7Var.K2()) {
                ra7 ra7Var2 = (ra7) xo6Var.f(xa7Var.i1());
                if (ra7Var2 == null) {
                    ra7Var2 = new ra7();
                    ra7Var2.n = false;
                    long h1 = xa7Var.h1();
                    ra7Var2.a = h1;
                    xo6Var.k(h1, ra7Var2);
                }
                ArrayList arrayList3 = ra7Var2.d;
                if (ra7Var2.e(xa7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(xa7Var);
                            break;
                        } else if (((xa7) arrayList3.get(i4)).j1() != xa7Var.j1()) {
                            i4++;
                        }
                    }
                }
            } else if (xa7Var.i1() != 0) {
                xa7Var.k.grouped_id = 0L;
                xa7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < xo6Var.m(); i5++) {
            ((ra7) xo6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.R;
            xa7 xa7Var2 = (xa7) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                od2 od2Var3 = this.E0;
                if (od2Var3 == null) {
                    od2 od2Var4 = new od2(getContext(), this.c, true, null, this.b);
                    this.E0 = od2Var4;
                    od2Var = od2Var4;
                } else {
                    od2Var = od2Var3;
                }
                od2Var.l6 = false;
                od2Var.n6 = false;
                od2Var.o6 = false;
                od2Var.p6 = false;
                od2Var.q6 = false;
                ra7 ra7Var3 = (ra7) xo6Var.f(xa7Var2.h1());
                cd2 cd2Var = od2Var.X0;
                cd2Var.s0 = true;
                cd2 cd2Var2 = od2Var.I7;
                cd2Var2.s0 = true;
                ImageReceiver imageReceiver = od2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = od2Var.N7;
                imageReceiver2.s0 = true;
                if (ra7Var3 != null) {
                    ArrayList arrayList5 = ra7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != ra7Var3.f.size()) {
                            ra7Var3.a();
                        }
                        od2Var.ie = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            xa7 xa7Var3 = (xa7) arrayList5.get(i8);
                            oa7 e = ra7Var3.e(xa7Var3);
                            if (e == null || (e.l & 4) == 0) {
                                ra7 ra7Var4 = ra7Var3;
                                od2Var2 = od2Var;
                                arrayList2 = arrayList5;
                                ra7Var = ra7Var4;
                            } else {
                                od2 od2Var5 = od2Var;
                                arrayList2 = arrayList5;
                                ra7Var = ra7Var3;
                                od2Var5.L3(xa7Var3, ra7Var, false, false, false, false);
                                od2Var2 = od2Var5;
                                i2 += od2Var2.j7;
                            }
                            i8++;
                            ra7 ra7Var5 = ra7Var;
                            arrayList5 = arrayList2;
                            od2Var = od2Var2;
                            ra7Var3 = ra7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                od2Var.L3(xa7Var2, ra7Var3, false, false, false, false);
                cd2Var.s0 = false;
                cd2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                od2Var.j4();
                i2 = od2Var.j7;
            }
            this.R = Math.max(i7, i2);
            i6 = i + 1;
        }
        qc7 qc7Var = this.N;
        qc7Var.getAdapter().f();
        int b = qc7Var.getAdapter().b();
        this.P.h1(b > 10 ? b % 10 : 0, nm.M(12.0f), true);
    }

    public final e02 s(e02 e02Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = e02Var;
        lc7 lc7Var = new lc7(this, getContext(), e02Var.d, this.b, e02Var, z);
        this.a0 = lc7Var;
        lc7Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        e02 e02Var2 = this.Z;
        lc7 lc7Var2 = this.a0;
        lc7Var2.K = e02Var2.K;
        lc7Var2.w0 = e02Var2.w0;
        lc7Var2.i0.t(e02Var2.i0.i, false, true);
        lc7Var2.j0 = e02Var2.j0;
        lc7Var2.setEmoji(e02Var2.n.f[0]);
        lc7Var2.i(e02Var2.x, e02Var2.w, true);
        lc7Var2.V.f(true, e02Var2.V.c);
        lc7Var2.I.f(true, e02Var2.I.c);
        int i = e02Var2.O;
        int i2 = e02Var2.P;
        lc7Var2.O = i;
        lc7Var2.P = i2;
        float f = e02Var2.S;
        float f2 = e02Var2.T;
        lc7Var2.S = f;
        lc7Var2.T = f2;
        this.a0.V.f(true, e02Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(e02Var.getWidth(), e02Var.getHeight()));
        e02 e02Var3 = this.Z;
        e02Var.getHeight();
        this.b0 = e02Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (nm.O1(getContext())) {
            oxa.f(true);
            super.show();
            final float alpha = this.Z.getAlpha();
            o(true, alpha);
            q2a.d(new w7f() { // from class: hc7
                @Override // w7f
                public final void a(Object obj, Object obj2) {
                    vc7 vc7Var = vc7.this;
                    vc7Var.o(false, alpha);
                    vc7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    vc7Var.h = paint;
                    Bitmap bitmap = vc7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    vc7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    vc7Var.n = new Matrix();
                    y65 y65Var = vc7Var.m0;
                    y65Var.b((Bitmap) obj2);
                    vm0.d(y65Var, vc7Var.I);
                    ViewGroup viewGroup = vc7Var.c0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            jc7 jc7Var = this.K;
            if (jc7Var != null) {
                jc7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.F0 = j > 0 ? new qfe(s7b.j1(false, ki6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, nm.o()) : null;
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
            xa7 xa7Var = (xa7) arrayList.get(i);
            if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(h63.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
