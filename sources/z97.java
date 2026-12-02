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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class z97 extends Dialog implements kr7 {
    public boolean A0;
    public yc2 B0;
    public upb C0;
    public Paint D0;
    public float E;
    public final o97 F;
    public final u97 G;
    public final o97 H;
    public long I;
    public tl J;
    public final v97 K;
    public final fm2 L;
    public final g77 M;
    public final ArrayList N;
    public int O;
    public final fl6 P;
    public yc2 Q;
    public int R;
    public iy1 S;
    public final Paint T;
    public c U;
    public yw1 V;
    public pz1 W;
    public q97 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final p97 a0;
    public final atb b;
    public boolean b0;
    public final int c;
    public float c0;
    public kt5 d;
    public FrameLayout d0;
    public Bitmap e;
    public r97 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final lua i0;
    public final c25 j0;
    public final wl0 k0;
    public RectF l0;
    public wj4 m0;
    public Matrix n;
    public px n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public yc2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public z97(Context context, atb atbVar) {
        super(context, R.style.TransparentDialog);
        int i = dgc.t0;
        this.c = i;
        this.d = kt5.e;
        this.N = new ArrayList();
        this.P = new fl6();
        final byte b = 1;
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        final byte b2 = 0;
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = atbVar;
        gl.T(getWindow());
        o97 o97Var = new o97(this, context, b);
        this.F = o97Var;
        this.i0 = lua.d(1, o97Var, o97Var);
        o97Var.setOnClickListener(new View.OnClickListener(this) { // from class: n97
            public final /* synthetic */ z97 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                z97 z97Var = this.b;
                switch (b3) {
                    case 0:
                        z97Var.onBackPressed();
                        break;
                    default:
                        z97Var.onBackPressed();
                        break;
                }
            }
        });
        o97Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new q82(this, b));
        c25 c25Var = new c25();
        this.j0 = c25Var;
        wl0 wl0Var = new wl0(c25Var, c25Var, c25Var);
        this.k0 = wl0Var;
        wl0Var.h = new eoc(o97Var);
        wl0Var.i = o97Var;
        u97 u97Var = new u97(this, context, atbVar);
        this.G = u97Var;
        u97Var.setClipToPadding(false);
        o97Var.addView(u97Var, vxe.e(-1, -1, or7.D1));
        eo3 eo3Var = new eo3((Object) this, (byte) 20);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(o97Var, eo3Var);
        v97 v97Var = new v97(this, context, atbVar);
        this.K = v97Var;
        v97Var.setOnClickListener(new View.OnClickListener(this) { // from class: n97
            public final /* synthetic */ z97 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z97 z97Var = this.b;
                switch (b3) {
                    case 0:
                        z97Var.onBackPressed();
                        break;
                    default:
                        z97Var.onBackPressed();
                        break;
                }
            }
        });
        v97Var.setOnItemClickListener(new aj4(this, (byte) 12));
        v97Var.setOnScrollListener(new tp2(this, (byte) 27));
        v97Var.setItemAnimator(new x97(null, v97Var, atbVar));
        g77 g77Var = new g77(this, (byte) 2);
        this.M = g77Var;
        byte b3 = 10;
        g77Var.O = new nr1(this, b3);
        v97Var.setLayoutManager(g77Var);
        v97Var.i(new or1(b3));
        fm2 fm2Var = new fm2(this, context, atbVar, b);
        this.L = fm2Var;
        v97Var.setAdapter(fm2Var);
        v97Var.setVerticalScrollBarEnabled(false);
        v97Var.setOverScrollMode(2);
        u97Var.addView(v97Var, vxe.c(-2.0f, -1));
        o97 o97Var2 = new o97(this, context, b2);
        this.H = o97Var2;
        o97Var.addView(o97Var2, vxe.c(-1.0f, -1));
        this.a0 = new p97(this, o97Var2, i);
    }

    public final void a(e eVar) {
        g63 g63Var;
        if (this.e0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        fg7.s1(i).E0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.d0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.d0.setPadding(0, 0, 0, gl.M(24.0f));
        r97 r97Var = new r97(5, this.c, this.b, getContext(), null);
        this.e0 = r97Var;
        r97Var.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setPadding(gl.M(4.0f), gl.M(22.0f), gl.M(4.0f), gl.M(22.0f));
        this.e0.setDelegate(new s97(this, eVar));
        this.e0.setTop(false);
        this.e0.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setVisibility(0);
        this.e0.setHint(ue6.M0(2131754436, null));
        this.e0.setBubbleOffset(gl.M(-25.0f));
        this.e0.setMiniBubblesOffset(gl.M(2.0f));
        this.G.addView(this.d0, vxe.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d0.addView(this.e0, vxe.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.setScaleY(0.4f);
        this.e0.setScaleX(0.4f);
        this.e0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = fg7.s1(i).X4;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            or7.f(i).b(this, or7.v3);
        } else {
            u();
        }
        r97 r97Var2 = this.e0;
        if (r97Var2 != null && !r97Var2.h1) {
            r97Var2.h1 = true;
            r97Var2.i1 = true;
            k63 k63Var = r97Var2.y0;
            if (k63Var != null && (g63Var = k63Var.m) != null && !g63Var.M1) {
                g63Var.M1 = true;
                g63Var.N1 = true;
                f5a f5aVar = g63Var.i0;
                if (f5aVar != null) {
                    f5aVar.invalidate();
                }
                v4a v4aVar = g63Var.j0;
                if (v4aVar != null) {
                    v4aVar.invalidate();
                }
            }
        }
        new s06(this.F, false, new dl3(this, (byte) 29));
    }

    public final void b(int[] iArr) {
        px pxVar = this.n0;
        if (pxVar == null) {
            this.W.getLocationOnScreen(iArr);
            iArr[0] = m00.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) pxVar.c;
        tsc tscVar = (tsc) pxVar.d;
        if (!pxVar.b || (!tscVar.H3 && tscVar.isAttachedToWindow() && !tscVar.l0.isEmpty())) {
            int[] iArr3 = tscVar.I3;
            RectF rectF = tscVar.l0;
            tscVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            pxVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.o0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = gl.M(22.0f) + ((i - this.W.l()) - gl.M(6.0f));
        iArr[1] = gl.M(22.0f) + (iArr4[1] - this.W.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        r97 r97Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            m8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        if (!z && (r97Var = this.e0) != null && this.f0) {
            r97Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-gl.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new n20((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(q53.h);
        this.z0.setDuration(350L);
        this.z0.start();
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != or7.v3 || (messages_availableeffects = fg7.s1(this.c).X4) == null || messages_availableeffects.effects.isEmpty()) {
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
        q97 q97Var = this.X;
        if (q97Var != null) {
            q97Var.invalidate();
        }
        pz1 pz1Var = this.W;
        if (pz1Var != null) {
            pz1Var.invalidate();
        }
        c(new k97(this, (byte) 2), false);
        this.F.invalidate();
        or7.f(this.c).n(this, or7.v3);
    }

    public final void e(z77 z77Var) {
        yc2 yc2Var;
        v97 v97Var = this.K;
        if (v97Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= v97Var.getChildCount()) {
                yc2Var = null;
                break;
            }
            View childAt = v97Var.getChildAt(i2);
            if (childAt instanceof yc2) {
                yc2Var = (yc2) childAt;
                if (yc2Var.getMessageObject() == z77Var) {
                    break;
                }
            }
            i2++;
        }
        yc2 yc2Var2 = yc2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == z77Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yc2Var2 == null) {
            v97Var.getAdapter().g(i3);
            return;
        }
        z77Var.M1 = true;
        yc2Var2.z3(z77Var, yc2Var2.getCurrentMessagesGroup(), yc2Var2.K2(), yc2Var2.L2(), yc2Var2.C2(), false);
        v97Var.getAdapter().g(i3);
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
        lua.f(false);
        lua luaVar = this.i0;
        if (luaVar != null) {
            luaVar.b(this.F);
        }
        super.dismiss();
        or7.f(this.c).n(this, or7.v3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 == null || this.D0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = gl.M(28.0f) + this.C0.c;
        float M2 = gl.M(32.0f);
        RectF rectF = gl.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.D0);
        this.C0.c(f8 + gl.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        z77 messageObject;
        if (this.q0 || this.e0 == null) {
            return 0L;
        }
        if (this.l0 != null) {
            this.q0 = true;
            return this.I;
        }
        yc2 yc2Var = this.Q;
        if (yc2Var == null || (messageObject = yc2Var.getMessageObject()) == null) {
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

    public final u77 j(z77 z77Var) {
        if (z77Var.c1() == 0) {
            return null;
        }
        u77 u77Var = (u77) this.P.f(z77Var.c1());
        if (u77Var == null || (u77Var.d.size() > 1 && u77Var.d(z77Var) != null)) {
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
        g77 g77Var;
        v97 v97Var = this.K;
        if (v97Var == null || v97Var.getAdapter() == null || (g77Var = this.M) == null) {
            return;
        }
        int b = v97Var.getAdapter().b();
        g77Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, gl.M(12.0f), z);
        this.A0 = z;
    }

    public final void o(boolean z, float f) {
        px pxVar = this.n0;
        if (pxVar != null) {
            tsc tscVar = (tsc) pxVar.d;
            tscVar.H3 = z;
            tscVar.invalidate();
        } else {
            pz1 pz1Var = this.W;
            if (pz1Var != null) {
                if (z) {
                    f = 0.0f;
                }
                pz1Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.b0) {
            gl.u1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        r97 r97Var = this.e0;
        if (r97Var == null || r97Var.getReactionsWindow() == null) {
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
        o97 o97Var = this.F;
        setContentView(o97Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = or7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        o97Var.setSystemUiVisibility(256);
        gl.k3(o97Var, !etb.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i = this.P.i();
        ArrayList arrayList = this.N;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        z77 z77Var = (size < 0 || size >= arrayList.size()) ? null : (z77) arrayList.get(size);
        if (z77Var != null) {
            TLRPC.Message message = z77Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 == null || (Z0 = fg7.s1(this.c).Z0(j)) == null) {
            return;
        }
        this.e0.setSelectedReactionAnimated(o99.e(Z0));
    }

    public final void q(hx5 hx5Var) {
        int i = etb.E8;
        atb atbVar = this.b;
        hx5Var.W(etb.p1(0.06f, etb.v0(i, atbVar)));
        hx5Var.T(this.k0, izd.k(atbVar), false);
        ViewGroup viewGroup = hx5Var.F;
        this.Z = viewGroup;
        this.G.addView(viewGroup, vxe.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        fl6 fl6Var;
        yc2 yc2Var;
        int i;
        int i2;
        yc2 yc2Var2;
        ArrayList arrayList2;
        u77 u77Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            fl6Var = this.P;
            if (i3 >= size) {
                break;
            }
            z77 z77Var = (z77) arrayList.get(i3);
            if (z77Var.z2()) {
                u77 u77Var2 = (u77) fl6Var.f(z77Var.d1());
                if (u77Var2 == null) {
                    u77Var2 = new u77();
                    u77Var2.n = false;
                    long c1 = z77Var.c1();
                    u77Var2.a = c1;
                    fl6Var.k(c1, u77Var2);
                }
                ArrayList arrayList3 = u77Var2.d;
                if (u77Var2.d(z77Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(z77Var);
                            break;
                        } else if (((z77) arrayList3.get(i4)).e1() != z77Var.e1()) {
                            i4++;
                        }
                    }
                }
            } else if (z77Var.d1() != 0) {
                z77Var.k.grouped_id = 0L;
                z77Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < fl6Var.m(); i5++) {
            ((u77) fl6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.O;
            z77 z77Var2 = (z77) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                yc2 yc2Var3 = this.B0;
                if (yc2Var3 == null) {
                    yc2 yc2Var4 = new yc2(getContext(), this.c, true, null, this.b);
                    this.B0 = yc2Var4;
                    yc2Var = yc2Var4;
                } else {
                    yc2Var = yc2Var3;
                }
                yc2Var.f6 = false;
                yc2Var.h6 = false;
                yc2Var.i6 = false;
                yc2Var.j6 = false;
                yc2Var.k6 = false;
                u77 u77Var3 = (u77) fl6Var.f(z77Var2.c1());
                ml mlVar = yc2Var.U0;
                mlVar.p0 = true;
                ImageReceiver imageReceiver = yc2Var.A7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yc2Var.T7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yc2Var.F7;
                imageReceiver3.p0 = true;
                if (u77Var3 != null) {
                    ArrayList arrayList5 = u77Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != u77Var3.f.size()) {
                            u77Var3.a();
                        }
                        yc2Var.ud = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            z77 z77Var3 = (z77) arrayList5.get(i8);
                            r77 d = u77Var3.d(z77Var3);
                            if (d == null || (d.l & 4) == 0) {
                                u77 u77Var4 = u77Var3;
                                yc2Var2 = yc2Var;
                                arrayList2 = arrayList5;
                                u77Var = u77Var4;
                            } else {
                                yc2 yc2Var5 = yc2Var;
                                arrayList2 = arrayList5;
                                u77Var = u77Var3;
                                yc2Var5.y3(z77Var3, u77Var, false, false, false, false);
                                yc2Var2 = yc2Var5;
                                i2 += yc2Var2.b7;
                            }
                            i8++;
                            u77 u77Var5 = u77Var;
                            arrayList5 = arrayList2;
                            yc2Var = yc2Var2;
                            u77Var3 = u77Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                yc2Var.y3(z77Var2, u77Var3, false, false, false, false);
                mlVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yc2Var.S3();
                i2 = yc2Var.b7;
            }
            this.O = Math.max(i7, i2);
            i6 = i + 1;
        }
        v97 v97Var = this.K;
        v97Var.getAdapter().f();
        int b = v97Var.getAdapter().b();
        this.M.h1(b > 10 ? b % 10 : 0, gl.M(12.0f), true);
    }

    public final pz1 s(pz1 pz1Var, boolean z, View.OnClickListener onClickListener) {
        this.W = pz1Var;
        q97 q97Var = new q97(this, getContext(), pz1Var.d, this.b, pz1Var, z);
        this.X = q97Var;
        q97Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        pz1 pz1Var2 = this.W;
        q97 q97Var2 = this.X;
        q97Var2.H = pz1Var2.H;
        q97Var2.t0 = pz1Var2.t0;
        q97Var2.f0.t(pz1Var2.f0.i, false, true);
        q97Var2.g0 = pz1Var2.g0;
        q97Var2.setEmoji(pz1Var2.n.f[0]);
        q97Var2.i(pz1Var2.x, pz1Var2.w, true);
        q97Var2.S.e(true, pz1Var2.S.c);
        q97Var2.F.e(true, pz1Var2.F.c);
        int i = pz1Var2.L;
        int i2 = pz1Var2.M;
        q97Var2.L = i;
        q97Var2.M = i2;
        float f = pz1Var2.P;
        float f2 = pz1Var2.Q;
        q97Var2.P = f;
        q97Var2.Q = f2;
        this.X.S.e(true, pz1Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(pz1Var.getWidth(), pz1Var.getHeight()));
        pz1 pz1Var3 = this.W;
        pz1Var.getHeight();
        this.Y = pz1Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            lua.f(true);
            super.show();
            final float alpha = this.W.getAlpha();
            o(true, alpha);
            gz9.d(new ohc() { // from class: m97
                @Override // ohc
                public final void a(Object obj, Object obj2) {
                    z97 z97Var = z97.this;
                    z97Var.o(false, alpha);
                    z97Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    z97Var.h = paint;
                    Bitmap bitmap = z97Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    z97Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    z97Var.n = new Matrix();
                    c25 c25Var = z97Var.j0;
                    c25Var.a((Bitmap) obj2);
                    fl0.d(c25Var, z97Var.F);
                    ViewGroup viewGroup = z97Var.Z;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            o97 o97Var = this.H;
            if (o97Var != null) {
                o97Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.C0 = j > 0 ? new upb(m4b.b1(false, ue6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, gl.o()) : null;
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
            z77 z77Var = (z77) arrayList.get(i);
            if (z77Var != null && (message = z77Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(q53.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
