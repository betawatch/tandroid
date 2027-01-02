// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class x72 extends FrameLayout implements s84, fq7, xue {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final zze J;
    public final ku1 K;
    public final xza[] L;
    public final md0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public xza R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final wn0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final u72 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final sga g0;
    public final ks1 h;
    public final ave h0;
    public boolean i0;
    public final cn j0;
    public final cn k0;
    public final u51 l0;
    public final q72 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final ks1 r;
    public boolean r0;
    public final xo s;
    public boolean s0;
    public String t0;
    public String u0;
    public Drawable v0;
    public final AtomicReference w;
    public Drawable w0;
    public final ImageView x;
    public Drawable x0;
    public final ImageView y;
    public boolean y0;
    public PorterDuffColorFilter z0;

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0104, code lost:
    
        if (r3 != 6) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x02cd, code lost:
    
        if (r0.z4 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00f6, code lost:
    
        if (r3.z4 != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x033e A[EDGE_INSN: B:65:0x033e->B:73:0x033e BREAK  A[LOOP:0: B:56:0x032c->B:62:0x0338], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d  */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x72(Context context, e eVar, boolean z, ave aveVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        jlb jlbVar;
        int i3;
        xza[] xzaVarArr;
        int i4;
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        xza[] xzaVarArr2 = new xza[6];
        this.L = xzaVarArr2;
        this.M = new md0((ave) null);
        this.N = yhf.w0;
        this.O = true;
        this.P = pm.M(8.0f);
        this.Q = 0;
        this.S = -1;
        this.T = -1;
        this.V = new boolean[1];
        this.W = new boolean[1];
        this.b0 = -1;
        this.e0 = -1;
        this.i0 = false;
        this.l0 = new u51(this);
        this.m0 = new q72(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = aveVar;
        boolean z3 = eVar instanceof ku1;
        if (z3) {
            this.K = (ku1) eVar;
        }
        ku1 ku1Var = this.K;
        boolean z4 = ku1Var != null && ((i4 = ku1Var.k4) == 0 || i4 == 8) && !hif.B(ku1Var.l()) && (this.K.l() == null || this.K.l().id != 489000);
        u72 u72Var = new u72(this, context, eVar, z4, aveVar);
        this.e = u72Var;
        if (z3 || (eVar instanceof n6f)) {
            ku1 ku1Var2 = this.K;
            if (ku1Var2 == null || ((i = ku1Var2.k4) != 5 && i != 9 && i != 6 && i != 8 && !hif.w(ku1Var2.f))) {
                this.g0 = new sga(eVar);
            }
            ku1 ku1Var3 = this.K;
            if (ku1Var3 != null) {
                if (ku1Var3.u8()) {
                    ku1 ku1Var4 = this.K;
                    if (ku1Var4.q4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        u72Var.setVisibility(8);
                    }
                }
                int i5 = this.K.k4;
                if (i5 != 2) {
                    if (i5 != 5) {
                        if (i5 != 9) {
                        }
                    }
                }
                z2 = true;
                this.f = z2;
                if (z2) {
                }
            }
            z2 = false;
            this.f = z2;
            if (z2) {
            }
        }
        u72Var.setContentDescription(md6.M0(2131754793, null));
        u72Var.setRoundRadius(pm.M(21.0f));
        addView(u72Var);
        if (z4) {
            ku1 ku1Var5 = this.K;
            jlb jlbVar2 = ku1Var5 != null ? ku1Var5.e : null;
            if (jlbVar2 != null && jlbVar2.linked_community_id != 0) {
                bai.b(u72Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            u72Var.setOnClickListener(new View.OnClickListener(this) { // from class: s72
                public final /* synthetic */ x72 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    x72 x72Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!x72Var.d()) {
                                x72Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            x72Var.e(false, false);
                            break;
                    }
                }
            });
        }
        ks1 ks1Var = new ks1(context, atomicReference);
        this.h = ks1Var;
        ks1Var.setEllipsizeByGradient(true);
        fwe.W(ks1Var, eve.u8, aveVar);
        ks1Var.setTextSize(18);
        ks1Var.setGravity(3);
        ks1Var.setTypeface(pm.o());
        ks1Var.setLeftDrawableTopPadding(-pm.M(1.3f));
        ks1Var.setCanHideRightDrawable(false);
        ks1Var.setRightDrawableOutside(true);
        ks1Var.setPadding(0, pm.M(6.0f), 0, pm.M(12.0f));
        addView(ks1Var);
        if (o()) {
            xo xoVar = new xo(context, true, true, true);
            this.s = xoVar;
            xoVar.b(0.3f, 320L, q33Var);
            xoVar.setEllipsizeByGradient(true);
            int i6 = eve.v8;
            fwe.U(xoVar, i6, aveVar);
            xoVar.setTag(Integer.valueOf(i6));
            xoVar.setTextSize(pm.M(14.0f));
            xoVar.setGravity(3);
            xoVar.setPadding(0, 0, pm.M(10.0f), 0);
            xoVar.setTranslationY(-pm.M(1.0f));
            addView(xoVar);
        } else {
            ks1 ks1Var2 = new ks1(context, atomicReference2);
            this.r = ks1Var2;
            ks1Var2.setEllipsizeByGradient(true);
            int i7 = eve.v8;
            fwe.W(ks1Var2, i7, aveVar);
            ks1Var2.setTag(Integer.valueOf(i7));
            ks1Var2.setTextSize(14);
            ks1Var2.setGravity(3);
            ks1Var2.setPadding(0, 0, pm.M(10.0f), 0);
            addView(ks1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new lm0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            zze zzeVar = new zze(context, aveVar);
            this.J = zzeVar;
            imageView2.setImageDrawable(zzeVar);
            zzeVar.k = true;
            zzeVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new mc1((Object) this, (Object) aveVar, (byte) 12));
            if (z) {
                imageView2.setContentDescription(md6.M0(2131745032, null));
            } else {
                imageView2.setContentDescription(md6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            fwe.s(imageView3, eve.m8, aveVar, PorterDuff.Mode.SRC_IN);
            imageView3.setAlpha(0.0f);
            imageView3.setVisibility(4);
            imageView3.setScaleY(0.0f);
            imageView3.setScaleX(0.0f);
            addView(imageView3);
            ImageView imageView4 = new ImageView(context);
            this.I = imageView4;
            imageView4.setImageResource(R.drawable.star_small_inner);
            imageView4.setAlpha(0.0f);
            imageView4.setVisibility(4);
            imageView4.setScaleY(0.0f);
            imageView4.setScaleX(0.0f);
            addView(imageView4);
        }
        ku1 ku1Var6 = this.K;
        if (ku1Var6 != null && ((i2 = ku1Var6.k4) == 0 || i2 == 8 || i2 == 3)) {
            if (ku1Var6.u8()) {
                ku1 ku1Var7 = this.K;
                if (!ku1Var7.B4) {
                }
            }
            if (!hif.B(this.K.l()) && (this.K.l() == null || this.K.l().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: s72
                    public final /* synthetic */ x72 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        x72 x72Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!x72Var.d()) {
                                    x72Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                x72Var.e(false, false);
                                break;
                        }
                    }
                });
                jlbVar = this.K.e;
                xzaVarArr2[0] = new xef(r7);
                xzaVarArr2[r7] = new ug2(r7);
                xzaVarArr2[2] = new h7a(r7);
                xzaVarArr2[3] = new fj8(aveVar, false);
                xzaVarArr2[4] = new pm9(r7);
                xzaVarArr2[5] = new ug2();
                i3 = 0;
                while (true) {
                    xzaVarArr = this.L;
                    if (i3 < xzaVarArr.length) {
                        break;
                    }
                    xzaVarArr[i3].c(jlbVar != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            jlbVar = this.K.e;
            xzaVarArr2[0] = new xef(r7);
            xzaVarArr2[r7] = new ug2(r7);
            xzaVarArr2[2] = new h7a(r7);
            xzaVarArr2[3] = new fj8(aveVar, false);
            xzaVarArr2[4] = new pm9(r7);
            xzaVarArr2[5] = new ug2();
            i3 = 0;
            while (true) {
                xzaVarArr = this.L;
                if (i3 < xzaVarArr.length) {
                }
                xzaVarArr[i3].c(jlbVar != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new cn(pm.M(24.0f), this.h);
        this.k0 = new cn(pm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        ku1 ku1Var = this.K;
        ks1 ks1Var = this.r;
        if (ks1Var != null) {
            int i = 0;
            xza[] xzaVarArr = this.L;
            if (!z) {
                this.R = null;
                ks1Var.setLeftDrawable((Drawable) null);
                ks1Var.g(null, null);
                while (i < xzaVarArr.length) {
                    xza xzaVar = xzaVarArr[i];
                    if (xzaVar != null) {
                        xzaVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = rd7.w1(this.N).H1(ku1Var.a(), ku1Var.w4).intValue();
                xza xzaVar2 = xzaVarArr[intValue];
                if (xzaVar2 != null) {
                    ave aveVar = this.h0;
                    if (intValue == 5) {
                        ks1Var.g(xzaVar2, "**oo**");
                        xzaVarArr[intValue].b(eve.u0(eve.ja, aveVar));
                        ks1Var.setLeftDrawable((Drawable) null);
                    } else {
                        ks1Var.g(null, null);
                        xzaVarArr[intValue].b(eve.u0(eve.ja, aveVar));
                        ks1Var.setLeftDrawable(xzaVarArr[intValue]);
                    }
                    this.R = xzaVarArr[intValue];
                    while (i < xzaVarArr.length) {
                        xza xzaVar3 = xzaVarArr[i];
                        if (xzaVar3 != null) {
                            if (i == intValue) {
                                xzaVar3.d();
                            } else {
                                xzaVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        ImageView imageView;
        if (i != 0 || (imageView = this.x) == null) {
            return;
        }
        imageView.setAlpha(f);
        float f3 = 0.85f * f;
        imageView.setScaleX(f3);
        imageView.setScaleY(f3);
        imageView.setVisibility(f > 0.0f ? 0 : 8);
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        w8d w8dVar;
        int M;
        ku1 ku1Var = this.K;
        if (ku1Var != null) {
            w8d l = ku1Var.l();
            jlb jlbVar = ku1Var.e;
            if (ku1Var.k4 == 3) {
                long o7 = ku1Var.o7();
                if (o7 >= 0) {
                    w8dVar = ku1Var.getMessagesController().b2(Long.valueOf(o7));
                    jlbVar = null;
                } else {
                    jlbVar = ku1Var.getMessagesController().O0(Long.valueOf(-o7));
                    w8dVar = null;
                }
            } else {
                w8dVar = l;
            }
            md0 md0Var = this.M;
            u72 u72Var = this.e;
            if (w8dVar == null) {
                if (!lc2.p0(jlbVar)) {
                    if (jlbVar != null) {
                        md0Var.p = 1.0f;
                        md0Var.o(jlbVar);
                        if (u72Var != null) {
                            u72Var.setAnimatedEmojiDrawable(null);
                            u72Var.h(jlbVar, md0Var);
                            if (jlbVar.forum) {
                                M = pm.M(rd7.w1(yhf.w0).S1().J(-jlbVar.id) ? 11.0f : 16.0f);
                            } else {
                                M = pm.M(21.0f);
                            }
                            u72Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long b = ku1Var.b();
                int i = this.N;
                if (!lc2.A(i, jlbVar, 24) || b == 0) {
                    u72Var.setAnimatedEmojiDrawable(null);
                    dp4.n(i, jlbVar, md0Var, u72Var);
                } else if (b > 0) {
                    w8d b2 = ku1Var.getMessagesController().b2(Long.valueOf(b));
                    md0Var.p(b2);
                    u72Var.setAnimatedEmojiDrawable(null);
                    u72Var.h(b2, md0Var);
                } else {
                    jlb O0 = ku1Var.getMessagesController().O0(Long.valueOf(-b));
                    md0Var.o(O0);
                    u72Var.setAnimatedEmojiDrawable(null);
                    u72Var.h(O0, md0Var);
                }
                u72Var.setRoundRadius(pm.M(21.0f));
                return;
            }
            md0Var.p(w8dVar);
            if (hif.B(w8dVar)) {
                md0Var.p = 0.8f;
                md0Var.f(12);
                if (u72Var != null) {
                    u72Var.setAnimatedEmojiDrawable(null);
                    u72Var.m(null, null, md0Var, w8dVar);
                    return;
                }
                return;
            }
            if (hif.u(w8dVar)) {
                md0Var.p = 0.8f;
                md0Var.f(21);
                if (u72Var != null) {
                    u72Var.setAnimatedEmojiDrawable(null);
                    u72Var.m(null, null, md0Var, w8dVar);
                    return;
                }
                return;
            }
            if (hif.D(w8dVar) && ku1Var.k4 == 3) {
                md0Var.p = 0.8f;
                md0Var.f(22);
                if (u72Var != null) {
                    u72Var.setAnimatedEmojiDrawable(null);
                    u72Var.m(null, null, md0Var, w8dVar);
                    return;
                }
                return;
            }
            if (!hif.D(w8dVar)) {
                md0Var.p = 1.0f;
                if (u72Var != null) {
                    u72Var.setAnimatedEmojiDrawable(null);
                    u72Var.a.T(w8dVar, md0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            md0Var.p = 0.8f;
            md0Var.f(1);
            if (u72Var != null) {
                u72Var.setAnimatedEmojiDrawable(null);
                u72Var.m(null, null, md0Var, w8dVar);
            }
        }
    }

    public final cn c(long j) {
        if (j == 0) {
            return null;
        }
        cn cnVar = this.k0;
        cnVar.j(j, false);
        cnVar.k(Integer.valueOf(eve.u0(eve.ii, this.h0)));
        int M = pm.M(1.0f);
        cnVar.M = 0;
        cnVar.N = M;
        return cnVar;
    }

    public boolean d() {
        return false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != jq7.r4) {
            if (i == jq7.m3) {
                n(true);
            }
        } else {
            ks1 ks1Var = this.h;
            if (ks1Var != null) {
                ks1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.l0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.o0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e) {
            boolean z = false;
            ImageView imageView = this.x;
            boolean z2 = imageView != null && imageView.getVisibility() == 0;
            ImageView imageView2 = this.y;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                z = true;
            }
            if (z2 || z) {
                RectF rectF = pm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-pm.M(3.0f), -pm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - pm.O(0.33f), imageView.getScaleX() * pm.O(12.0f), eve.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * pm.O(7.66f), eve.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r2.getImageReceiver().D() != false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z, boolean z2) {
        boolean z3;
        ku1 ku1Var;
        jlb jlbVar;
        ImageReceiver imageReceiver;
        String str;
        uo5 z4;
        long j;
        kz1 kz1Var;
        Drawable s;
        w8d b2;
        u72 u72Var = this.e;
        if (z) {
            if (!pm.S1()) {
                Point point = pm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            ku1Var = this.K;
            w8d l = ku1Var.l();
            jlbVar = ku1Var.e;
            boolean z5 = jlbVar == null && jlbVar.monoforum;
            if (jlbVar != null && jlbVar.monoforum) {
                jlbVar = ku1Var.getMessagesController().O0(Long.valueOf(jlbVar.linked_monoforum_id));
                if (jlbVar != null) {
                    return;
                }
                if (ku1Var.t7() != 0 && (b2 = ku1Var.getMessagesController().b2(Long.valueOf(ku1Var.t7()))) != null) {
                    jlbVar = null;
                    l = b2;
                }
            }
            imageReceiver = u72Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = uo5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof tn)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!ku1Var.z4) {
                if (jlbVar != null) {
                    ku1Var.presentFragment(ProfileActivity.m3(-jlbVar.id), z2);
                    return;
                }
                return;
            }
            sga sgaVar = this.g0;
            if (l == null) {
                boolean z6 = z3;
                if (jlbVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", jlbVar.id);
                    if (ku1Var.k4 == 3) {
                        bundle.putLong("topic_id", ku1Var.o7());
                    } else if (ku1Var.B4) {
                        bundle.putLong("topic_id", ku1Var.q4.j1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, sgaVar);
                    if (!z5) {
                        profileActivity.O3(ku1Var.y8);
                    }
                    profileActivity.V3(z6 ? 2 : 1);
                    ku1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (l.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (hif.D(l)) {
                    e eVar = sgaVar.x;
                    int[] iArr = sgaVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!sgaVar.f && (eVar == null || sgaVar.r != eVar.getUserConfig().e() || sgaVar.s != 0 || !eVar.getMessagesController().J1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", ku1Var.a());
                    if (ku1Var.k4 == 3) {
                        bundle2.putLong("topic_id", ku1Var.o7());
                    }
                    do6 do6Var = new do6(bundle2, sgaVar);
                    do6Var.c = ku1Var.y8;
                    ku1Var.presentFragment(do6Var, z2);
                    return;
                }
                if (ku1Var.k4 != 0 || z5 || hif.w(l)) {
                    j = 0;
                } else {
                    j = 0;
                    ws0 l0 = ws0.l0(ku1Var.getCurrentAccount(), l.id);
                    if (l0 != null) {
                        ku1Var.presentFragment(l0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (ku1Var.k4 == 3) {
                    long o7 = ku1Var.o7();
                    bundle2.putBoolean("saved", true);
                    if (o7 >= j) {
                        bundle2.putLong("user_id", o7);
                    } else {
                        bundle2.putLong("chat_id", -o7);
                    }
                } else {
                    bundle2.putLong("user_id", l.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", ku1Var.a());
                    }
                }
                if (hif.w(l)) {
                    bundle2.putLong("topic_id", ku1Var.b());
                }
                m7 m7Var = ku1Var.d2;
                bundle2.putBoolean("reportSpam", (m7Var == null || (kz1Var = ku1Var.f1) == null || !kz1Var.d(m7Var) || ku1Var.g2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", eve.u0(eve.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, sgaVar);
                if (!z5) {
                    profileActivity2.W3(ku1Var.z8, ku1Var.A8, ku1Var.B8);
                }
                profileActivity2.V3(z7 ? 2 : 1);
                ku1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        ku1Var = this.K;
        w8d l2 = ku1Var.l();
        jlbVar = ku1Var.e;
        if (jlbVar == null) {
        }
        if (jlbVar != null) {
            jlbVar = ku1Var.getMessagesController().O0(Long.valueOf(jlbVar.linked_monoforum_id));
            if (jlbVar != null) {
            }
        }
        imageReceiver = u72Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = uo5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!ku1Var.z4) {
        }
    }

    public final void g(int i, boolean z) {
        zze zzeVar = this.J;
        if (zzeVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                wn0 wn0Var = this.a;
                if (z2) {
                    wn0Var.a(false, z);
                } else {
                    wn0Var.a(true, z);
                    zzeVar.b(i);
                }
            }
        }
    }

    public vf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public sga getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        ks1 ks1Var = this.r;
        return ks1Var != null ? ks1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ks1 ks1Var = this.r;
        if (ks1Var != null) {
            return ks1Var;
        }
        xo xoVar = this.s;
        if (xoVar != null) {
            return xoVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public nka getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        ks1 ks1Var = this.h;
        float max = ks1Var != null ? Math.max(0.0f, ks1Var.getExactWidthIncludeDrawables()) : 0.0f;
        ks1 ks1Var2 = this.r;
        if (ks1Var2 != null) {
            max = Math.max(max, ks1Var2.getExactWidthIncludeDrawables());
        }
        u72 u72Var = this.e;
        return (int) (max + ((u72Var == null || u72Var.getVisibility() != 0) ? pm.M(34.0f) : pm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, xtb xtbVar, boolean z6) {
        if (charSequence != null) {
            charSequence = lw3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof tt9) || ((tt9) this.h.getRightDrawable2()).f != i) {
                tt9 tt9Var = new tt9(i);
                tt9Var.b(eve.u0(i == 2 ? eve.j7 : eve.v8, this.h0));
                this.h.j(tt9Var);
                this.u0 = md6.M0(i == 2 ? 2131744763 : 2131745391, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = eve.ii;
            ave aveVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            fwe.x(this, mutate, i2, aveVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            fwe.x(this, mutate2, eve.ji, this.h0, mode);
            this.h.j(new mm2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = md6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof tt9) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || pth.f(xtbVar) != 0) {
            if ((this.h.getRightDrawable() instanceof dn) && (((dn) this.h.getRightDrawable()).a instanceof en)) {
                ((en) ((dn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (pth.f(xtbVar) != 0) {
                this.j0.j(pth.f(xtbVar), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                fwe.x(this, mutate3, eve.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.i(this.v0, z6);
            } else {
                this.j0.i(null, z6);
            }
            this.j0.k(Integer.valueOf(eve.u0(eve.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = md6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.t0 = null;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(z6);
        }
    }

    public final void i(int i, int i2) {
        ks1 ks1Var = this.h;
        fwe.q(ks1Var);
        ks1 ks1Var2 = this.r;
        fwe.q(ks1Var2);
        ks1Var.setTextColor(i);
        ks1Var2.setTextColor(i2);
        ks1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ks1 ks1Var = this.h;
        ks1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = md6.M0(2131747433, null);
            } else {
                this.u0 = null;
            }
            ks1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(w8d w8dVar, boolean z) {
        md0 md0Var = this.M;
        md0Var.p(w8dVar);
        boolean B = hif.B(w8dVar);
        u72 u72Var = this.e;
        if (B) {
            md0Var.f(12);
            md0Var.p = 0.8f;
            if (u72Var != null) {
                u72Var.m(null, null, md0Var, w8dVar);
                return;
            }
            return;
        }
        if (hif.u(w8dVar)) {
            md0Var.f(21);
            md0Var.p = 0.8f;
            if (u72Var != null) {
                u72Var.m(null, null, md0Var, w8dVar);
                return;
            }
            return;
        }
        if (!hif.D(w8dVar) || z) {
            md0Var.p = 1.0f;
            if (u72Var != null) {
                u72Var.h(w8dVar, md0Var);
                return;
            }
            return;
        }
        md0Var.f(1);
        md0Var.p = 0.8f;
        if (u72Var != null) {
            u72Var.m(null, null, md0Var, w8dVar);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? md6.M0(2131742558, null) : i == 1 ? md6.M0(2131751732, null) : i == 5 ? md6.M0(2131743161, null) : i == 4 ? md6.M0(2131751730, null) : null;
        ave aveVar = this.h0;
        xo xoVar = this.s;
        ks1 ks1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (ks1Var != null) {
                    ks1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        ks1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            fwe.W(ks1Var, i2, aveVar);
                            ks1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (xoVar != null) {
                    xoVar.c(charSequence, !md6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        xoVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            fwe.U(xoVar, i3, aveVar);
                            xoVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (ks1Var != null) {
            if (this.d0 == null) {
                this.d0 = ks1Var.getText();
            }
            ks1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                ks1Var.setTextColor(num3.intValue());
            } else {
                int i4 = eve.v8;
                fwe.W(ks1Var, i4, aveVar);
                ks1Var.setTag(Integer.valueOf(i4));
            }
        } else if (xoVar != null) {
            if (this.d0 == null) {
                this.d0 = xoVar.getText();
            }
            xoVar.c(M0, !md6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                xoVar.setTextColor(num4.intValue());
            } else {
                int i5 = eve.v8;
                fwe.U(xoVar, i5, aveVar);
                xoVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        x9d x9dVar;
        boolean z;
        ku1 ku1Var = this.K;
        if (ku1Var != null) {
            this.b0 = 0;
            nlb nlbVar = ku1Var.y8;
            if (nlbVar != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(nlbVar instanceof rmb) && (!((z = nlbVar instanceof olb)) || nlbVar.participants_count > 200 || nlbVar.participants == null)) {
                    if (!z || nlbVar.participants_count <= 200) {
                        return;
                    }
                    this.b0 = nlbVar.online_count;
                    return;
                }
                for (int i2 = 0; i2 < nlbVar.participants.participants.size(); i2++) {
                    w8d b2 = rd7.w1(i).b2(Long.valueOf(nlbVar.participants.participants.get(i2).user_id));
                    if (b2 != null && (x9dVar = b2.status) != null && ((x9dVar.expires > currentTime || b2.id == yhf.h(i).e()) && b2.status.expires > 10000)) {
                        this.b0++;
                    }
                }
            }
        }
    }

    public final void n(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        String G;
        xnb xnbVar;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList m;
        int i6;
        ave aveVar = this.h0;
        boolean[] zArr = this.V;
        xo xoVar = this.s;
        ks1 ks1Var = this.r;
        ks1 ks1Var2 = this.h;
        int i7 = this.N;
        ku1 ku1Var = this.K;
        if (ku1Var != null) {
            if (ku1Var.k4 == 6) {
                String str = ku1Var.i4.link;
                r51[] r51VarArr = r51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            w8d l = ku1Var.l();
            jlb jlbVar = ku1Var.e;
            boolean z4 = hif.D(l) && ku1Var.k4 == 0 && ku1Var.getMessagesController().J1().c() >= 3 && (this.y0 || rd7.g1().getInt("savedmsgschatshint", 0) < 3);
            if (((hif.D(l) && !z4) || hif.B(l) || ((l != null && l.id == 489000) || ((i = ku1Var.k4) != 0 && i != 8))) && ku1Var.k4 != 3) {
                if (getSubtitleTextView().getVisibility() != 8) {
                    getSubtitleTextView().setVisibility(8);
                    return;
                }
                return;
            }
            if (z4) {
                if (getSubtitleTextView().getVisibility() != 0) {
                    i6 = 0;
                    getSubtitleTextView().setVisibility(0);
                } else {
                    i6 = 0;
                }
                if (!this.y0) {
                    rd7.g1().edit().putInt("savedmsgschatshint", rd7.g1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = rd7.w1(i7).G1(ku1Var.a(), ku1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (G1 != null && G1.length() != 0 && (!lc2.T(jlbVar) || jlbVar.megagroup)) {
                if (ku1Var.u8() && ks1Var2.getTag() != null) {
                    ks1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ks1Var2, (Property<ks1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new w72(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        ks1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = rd7.w1(i7).H1(ku1Var.a(), ku1Var.w4);
                charSequence = (H1 == null || H1.intValue() != 5) ? G1 : lw3.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (ku1Var.u8() && !ku1Var.B4) {
                    if (ks1Var2.getTag() == null) {
                        ks1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            ks1Var2.setTranslationY(pm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(ks1Var2, (Property<ks1, Float>) property2, pm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new w72(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = ku1Var.k4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        ht9 J1 = ku1Var.getMessagesController().J1();
                        long o7 = ku1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            gt9 gt9Var = (gt9) arrayList.get(i9);
                            if (gt9Var.a == o7) {
                                i5 = gt9Var.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = md6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (ku1Var.B4 && jlbVar != null) {
                            xvb g = rd7.w1(i7).m4.g(jlbVar.id, ku1Var.b());
                            if (g != null) {
                                i3 = 1;
                                i4 = g.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = md6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = jlbVar.title;
                                G = md6.a0(null, null, 2131743363, objArr2);
                            }
                        } else if (jlbVar != null) {
                            nlb nlbVar = ku1Var.y8;
                            int i10 = this.b0;
                            if (lc2.T(jlbVar)) {
                                if (nlbVar == null || (i2 = nlbVar.participants_count) == 0) {
                                    G = jlbVar.megagroup ? nlbVar == null ? md6.M0(2131748415, null).toLowerCase() : jlbVar.has_geo ? md6.M0(2131748248, null).toLowerCase() : lc2.t0(jlbVar) ? md6.M0(2131748244, null).toLowerCase() : md6.M0(2131748247, null).toLowerCase() : lc2.t0(jlbVar) ? md6.M0(2131752247, null).toLowerCase() : md6.M0(2131752258, null).toLowerCase();
                                } else if (jlbVar.megagroup) {
                                    G = i10 > 1 ? tm6.p(md6.G(i2, "Members", new Object[0]), ", ", md6.G(Math.min(i10, nlbVar.participants_count), "OnlineCount", new Object[0])) : md6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E1 = pm.E1();
                                    int i11 = nlbVar.participants_count;
                                    if (E1) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = md6.S(iArr, i11);
                                    }
                                    G = jlbVar.megagroup ? md6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : md6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (lc2.k0(jlbVar)) {
                                G = md6.M0(2131742076, null);
                            } else if (lc2.l0(jlbVar)) {
                                G = md6.M0(2131742082, null);
                            } else {
                                int i12 = jlbVar.participants_count;
                                if (nlbVar != null && (xnbVar = nlbVar.participants) != null) {
                                    i12 = xnbVar.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? md6.G(i12, "Members", new Object[0]) : tm6.p(md6.G(i12, "Members", new Object[0]), ", ", md6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (l != null) {
                                w8d b2 = rd7.w1(i7).b2(Long.valueOf(l.id));
                                if (b2 != null) {
                                    l = b2;
                                }
                                if (!hif.B(l)) {
                                    long j = l.id;
                                    if (j != 489000) {
                                        if (j == yhf.h(i7).e()) {
                                            charSequence = z5 ? pm.I2(md6.M0(2131745421, null), false) : md6.M0(2131752112, null);
                                        } else {
                                            long j2 = l.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = md6.M0(2131745084, null);
                                            } else if (rd7.O2(l)) {
                                                charSequence = md6.M0(2131743676, null);
                                            } else if (l.bot) {
                                                int i13 = l.bot_active_users;
                                                charSequence = i13 != 0 ? md6.H(',', "BotUsers", i13) : hif.e(l);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = md6.d0(i7, l, zArr, this.i0 ? this.W : null);
                                                z3 = zArr[0];
                                            }
                                        }
                                    }
                                }
                            } else {
                                z2 = false;
                            }
                            z3 = z2;
                        }
                        charSequence = G;
                    }
                    z3 = false;
                } else if (ku1Var.m4) {
                    charSequence = md6.M0(2131752143, null);
                    z3 = false;
                } else {
                    if (ku1Var.b() == 0) {
                        t5f t5fVar = ku1Var.getMessagesController().m4;
                        long j3 = -ku1Var.a();
                        int size = (!t5fVar.f(j3) || (m = t5fVar.m(j3)) == null) ? 0 : m.size();
                        G = size > 0 ? md6.H(',', "Chats", size) : md6.M0(2131752143, null);
                    } else {
                        xvb g2 = rd7.w1(i7).m4.g(jlbVar.id, ku1Var.b());
                        int i14 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i14 > 0 ? md6.G(i14, "messages", Integer.valueOf(i14)) : md6.a0(null, null, 2131743363, dp4.i(i7, jlbVar, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? eve.ja : eve.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (ks1Var != null) {
                ks1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    fwe.W(ks1Var, this.e0, aveVar);
                    ks1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    ks1Var.setTextColor(num.intValue());
                }
            } else {
                xoVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    fwe.U(xoVar, this.e0, aveVar);
                    xoVar.setTag(Integer.valueOf(this.e0));
                } else {
                    xoVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.D0;
            if (aVar != null) {
                aVar.q(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ku1 ku1Var = this.K;
        if (ku1Var != null) {
            int i = this.N;
            jq7.f(i).b(this, jq7.V1);
            jq7.e().b(this, jq7.r4);
            if (ku1Var.k4 == 3) {
                jq7.f(i).b(this, jq7.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        cn cnVar = this.j0;
        if (cnVar != null) {
            cnVar.a();
        }
        cn cnVar2 = this.k0;
        if (cnVar2 != null) {
            cnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ku1 ku1Var = this.K;
        if (ku1Var != null) {
            int i = this.N;
            jq7.f(i).n(this, jq7.V1);
            jq7.e().n(this, jq7.r4);
            if (ku1Var.k4 == 3) {
                jq7.f(i).n(this, jq7.m3);
            }
        }
        cn cnVar = this.j0;
        if (cnVar != null) {
            cnVar.b();
        }
        cn cnVar2 = this.k0;
        if (cnVar2 != null) {
            cnVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.t0 != null) {
            sb.append(", ");
            sb.append(this.t0);
        }
        if (this.u0 != null) {
            sb.append(", ");
            sb.append(this.u0);
        }
        sb.append("\n");
        ks1 ks1Var = this.r;
        if (ks1Var != null) {
            sb.append(ks1Var.getText());
        } else {
            xo xoVar = this.s;
            if (xoVar != null) {
                sb.append(xoVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, md6.M0(2131747318, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        u72 u72Var = this.e;
        int measuredHeight = (((currentActionBarHeight - u72Var.getMeasuredHeight()) - 2) / 2) + (this.O ? pm.m : 0);
        int M = pm.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        u72Var.layout(i5, i6, u72Var.getMeasuredWidth() + i5, u72Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = u72Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + pm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        nka nkaVar = (nka) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ks1 ks1Var = this.h;
        if (visibility2 != 8) {
            ks1Var.layout(M2, (pm.M(1.66f) + measuredHeight) - ks1Var.getPaddingTop(), ks1Var.getMeasuredWidth() + M2, ks1Var.getPaddingBottom() + ((pm.M(1.66f) + (ks1Var.getTextHeight() + measuredHeight)) - ks1Var.getPaddingTop()));
            if (nkaVar != null) {
                nkaVar.layout(M2, pm.M(1.66f) + measuredHeight, nkaVar.getMeasuredWidth() + M2, pm.M(1.66f) + nkaVar.getTextHeight() + measuredHeight);
            }
        } else {
            ks1Var.layout(M2, (pm.M(11.0f) + measuredHeight) - ks1Var.getPaddingTop(), ks1Var.getMeasuredWidth() + M2, ks1Var.getPaddingBottom() + ((pm.M(11.0f) + (ks1Var.getTextHeight() + measuredHeight)) - ks1Var.getPaddingTop()));
            if (nkaVar != null) {
                nkaVar.layout(M2, pm.M(10.0f) + measuredHeight, nkaVar.getMeasuredWidth() + M2, pm.M(10.0f) + nkaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(pm.M(29.0f) + this.P, pm.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + pm.M(29.0f) + this.P, imageView.getMeasuredHeight() + pm.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(pm.M(19.333f) + this.P, measuredHeight - pm.M(8.0f), imageView2.getMeasuredWidth() + pm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (measuredHeight - pm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(pm.M(28.0f) + this.P, pm.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + pm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + pm.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(pm.M(28.0f) + this.P, pm.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + pm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + pm.M(24.0f) + measuredHeight);
        }
        ks1 ks1Var2 = this.r;
        if (ks1Var2 != null) {
            ks1Var2.layout(M2, M, ks1Var2.getMeasuredWidth() + M2, ks1Var2.getTextHeight() + M);
        } else {
            xo xoVar = this.s;
            if (xoVar != null) {
                xoVar.layout(M2, M, xoVar.getMeasuredWidth() + M2, xoVar.getTextHeight() + M);
            }
        }
        nka nkaVar2 = (nka) this.w.get();
        if (nkaVar2 != null) {
            nkaVar2.layout(M2, M, nkaVar2.getMeasuredWidth() + M2, nkaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        u72 u72Var = this.e;
        int M = size - pm.M((u72Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        u72Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_31);
        ks1 ks1Var = this.h;
        ks1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        xo xoVar = this.s;
        ks1 ks1Var2 = this.r;
        if (ks1Var2 != null) {
            ks1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
        } else if (xoVar != null) {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(pm.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.S;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.T = i3;
            View view = (nka) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            nka nkaVar = new nka(getContext());
            atomicReference.set(nkaVar);
            int i4 = eve.u8;
            ave aveVar = this.h0;
            fwe.W(nkaVar, i4, aveVar);
            nkaVar.setTextSizePx(pm.M(this.p0 ? 17.5f : 18.0f));
            nkaVar.setGravity(3);
            nkaVar.setTypeface(pm.o());
            nkaVar.setLeftDrawableTopPadding(-pm.M(1.3f));
            nkaVar.i(ks1Var.getRightDrawable());
            nkaVar.j(ks1Var.getRightDrawable2());
            nkaVar.setRightDrawableOutside(ks1Var.getRightDrawableOutside());
            nkaVar.setLeftDrawable(ks1Var.getLeftDrawable());
            nkaVar.l(ks1Var.getText(), false);
            ViewPropertyAnimator duration = nkaVar.animate().alpha(0.0f).setDuration(350L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).withEndAction(new q72(this, (byte) 0)).start();
            addView(nkaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (nka) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            nka nkaVar2 = new nka(getContext());
            atomicReference2.set(nkaVar2);
            int i5 = eve.v8;
            fwe.W(nkaVar2, i5, aveVar);
            nkaVar2.setTag(Integer.valueOf(i5));
            nkaVar2.setTextSizePx(pm.M(this.p0 ? 13.5f : 14.0f));
            nkaVar2.setGravity(3);
            if (ks1Var2 != null) {
                nkaVar2.l(ks1Var2.getText(), false);
            } else if (xoVar != null) {
                nkaVar2.l(xoVar.getText(), false);
            }
            nkaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(q33Var).withEndAction(new q72(this, (byte) 1)).start();
            addView(nkaVar2);
            setClipChildren(false);
        }
        nka nkaVar3 = (nka) atomicReference.get();
        if (nkaVar3 != null) {
            nkaVar3.measure(qm8.g((u72Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        u51 u51Var = this.l0;
        q72 q72Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            u51Var.c(true);
            pm.r(q72Var);
            pm.i3(q72Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            u51Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            pm.r(q72Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(jlb jlbVar) {
        md0 md0Var = this.M;
        md0Var.o(jlbVar);
        u72 u72Var = this.e;
        if (u72Var != null) {
            u72Var.h(jlbVar, md0Var);
            u72Var.setRoundRadius(pm.M(lc2.c0(jlbVar) ? (jlbVar == null || !rd7.w1(yhf.w0).S1().J(-jlbVar.id)) ? 16.0f : 11.0f : 21.0f));
        }
    }

    public void setCommunityItemVisible(boolean z) {
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setVisibility((!z || this.f) ? 8 : 0);
        }
    }

    public void setLeftPadding(int i) {
        this.P = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.O = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.f0 = num;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.l0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.Q = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.d0 == null) {
            ks1 ks1Var = this.r;
            if (ks1Var != null) {
                ks1Var.k(charSequence);
            } else {
                xo xoVar = this.s;
                if (xoVar != null) {
                    xoVar.setText(charSequence);
                }
            }
        } else {
            this.d0 = charSequence;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(w8d w8dVar) {
        k(w8dVar, false);
    }

    @Override // xue
    public final void updateColors() {
        xza xzaVar = this.R;
        ave aveVar = this.h0;
        if (xzaVar != null) {
            xzaVar.b(eve.u0(eve.ja, aveVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = eve.u0(eve.ii, aveVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        cn cnVar = this.k0;
        if (cnVar != null) {
            cnVar.k(Integer.valueOf(eve.u0(eve.ii, aveVar)));
        }
        cn cnVar2 = this.j0;
        if (cnVar2 != null) {
            cnVar2.k(Integer.valueOf(eve.u0(eve.ii, aveVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = eve.u0(eve.ii, aveVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = eve.u0(eve.ji, aveVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        ks1 ks1Var = this.h;
        if (ks1Var != null) {
            try {
                if (ks1Var.getRightDrawable2() instanceof tt9) {
                    tt9 tt9Var = (tt9) ks1Var.getRightDrawable2();
                    tt9Var.b(eve.u0(tt9Var.f == 2 ? eve.j7 : eve.v8, aveVar));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
