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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class v92 extends FrameLayout implements lc4, ax7, rle {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final yqe J;
    public final yv1 K;
    public final xbb[] L;
    public final sd0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public xbb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final fo0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final s92 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final gsa g0;
    public final rt1 h;
    public final ule h0;
    public boolean i0;
    public final an j0;
    public final an k0;
    public final m61 l0;
    public final o92 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final rt1 r;
    public boolean r0;
    public final vo s;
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
    public v92(Context context, e eVar, boolean z, ule uleVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        bxb bxbVar;
        int i3;
        xbb[] xbbVarArr;
        int i4;
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        xbb[] xbbVarArr2 = new xbb[6];
        this.L = xbbVarArr2;
        this.M = new sd0((ule) null);
        this.N = t9f.w0;
        this.O = true;
        this.P = nm.M(8.0f);
        this.Q = 0;
        this.S = -1;
        this.T = -1;
        this.V = new boolean[1];
        this.W = new boolean[1];
        this.b0 = -1;
        this.e0 = -1;
        this.i0 = false;
        this.l0 = new m61(this);
        this.m0 = new o92(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = uleVar;
        boolean z3 = eVar instanceof yv1;
        if (z3) {
            this.K = (yv1) eVar;
        }
        yv1 yv1Var = this.K;
        boolean z4 = yv1Var != null && ((i4 = yv1Var.k4) == 0 || i4 == 8) && !faf.B(yv1Var.i()) && (this.K.i() == null || this.K.i().id != 489000);
        s92 s92Var = new s92(this, context, eVar, z4, uleVar);
        this.e = s92Var;
        if (z3 || (eVar instanceof xxe)) {
            yv1 yv1Var2 = this.K;
            if (yv1Var2 == null || ((i = yv1Var2.k4) != 5 && i != 9 && i != 6 && i != 8 && !faf.w(yv1Var2.f))) {
                this.g0 = new gsa(eVar);
            }
            yv1 yv1Var3 = this.K;
            if (yv1Var3 != null) {
                if (yv1Var3.u8()) {
                    yv1 yv1Var4 = this.K;
                    if (yv1Var4.q4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        s92Var.setVisibility(8);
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
        s92Var.setContentDescription(fj6.M0(2131754793, null));
        s92Var.setRoundRadius(nm.M(21.0f));
        addView(s92Var);
        if (z4) {
            yv1 yv1Var5 = this.K;
            bxb bxbVar2 = yv1Var5 != null ? yv1Var5.e : null;
            if (bxbVar2 != null && bxbVar2.linked_community_id != 0) {
                u0i.b(s92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            s92Var.setOnClickListener(new View.OnClickListener(this) { // from class: q92
                public final /* synthetic */ v92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    v92 v92Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!v92Var.d()) {
                                v92Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            v92Var.e(false, false);
                            break;
                    }
                }
            });
        }
        rt1 rt1Var = new rt1(context, atomicReference);
        this.h = rt1Var;
        rt1Var.setEllipsizeByGradient(true);
        ane.W(rt1Var, yle.u8, uleVar);
        rt1Var.setTextSize(18);
        rt1Var.setGravity(3);
        rt1Var.setTypeface(nm.o());
        rt1Var.setLeftDrawableTopPadding(-nm.M(1.3f));
        rt1Var.setCanHideRightDrawable(false);
        rt1Var.setRightDrawableOutside(true);
        rt1Var.setPadding(0, nm.M(6.0f), 0, nm.M(12.0f));
        addView(rt1Var);
        if (o()) {
            vo voVar = new vo(context, true, true, true);
            this.s = voVar;
            voVar.b(0.3f, 320L, i63Var);
            voVar.setEllipsizeByGradient(true);
            int i6 = yle.v8;
            ane.U(voVar, i6, uleVar);
            voVar.setTag(Integer.valueOf(i6));
            voVar.setTextSize(nm.M(14.0f));
            voVar.setGravity(3);
            voVar.setPadding(0, 0, nm.M(10.0f), 0);
            voVar.setTranslationY(-nm.M(1.0f));
            addView(voVar);
        } else {
            rt1 rt1Var2 = new rt1(context, atomicReference2);
            this.r = rt1Var2;
            rt1Var2.setEllipsizeByGradient(true);
            int i7 = yle.v8;
            ane.W(rt1Var2, i7, uleVar);
            rt1Var2.setTag(Integer.valueOf(i7));
            rt1Var2.setTextSize(14);
            rt1Var2.setGravity(3);
            rt1Var2.setPadding(0, 0, nm.M(10.0f), 0);
            addView(rt1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new um0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            yqe yqeVar = new yqe(context, uleVar);
            this.J = yqeVar;
            imageView2.setImageDrawable(yqeVar);
            yqeVar.k = true;
            yqeVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new hd1((Object) this, (Object) uleVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(fj6.M0(2131745032, null));
            } else {
                imageView2.setContentDescription(fj6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            ane.s(imageView3, yle.m8, uleVar, PorterDuff.Mode.SRC_IN);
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
        yv1 yv1Var6 = this.K;
        if (yv1Var6 != null && ((i2 = yv1Var6.k4) == 0 || i2 == 8 || i2 == 3)) {
            if (yv1Var6.u8()) {
                yv1 yv1Var7 = this.K;
                if (!yv1Var7.B4) {
                }
            }
            if (!faf.B(this.K.i()) && (this.K.i() == null || this.K.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: q92
                    public final /* synthetic */ v92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        v92 v92Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!v92Var.d()) {
                                    v92Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                v92Var.e(false, false);
                                break;
                        }
                    }
                });
                bxbVar = this.K.e;
                xbbVarArr2[0] = new t6f(r7);
                xbbVarArr2[r7] = new cj2(r7);
                xbbVarArr2[2] = new bia(r7);
                xbbVarArr2[3] = new tq8(uleVar, false);
                xbbVarArr2[4] = new vw9(r7);
                xbbVarArr2[5] = new cj2();
                i3 = 0;
                while (true) {
                    xbbVarArr = this.L;
                    if (i3 < xbbVarArr.length) {
                        break;
                    }
                    xbbVarArr[i3].c(bxbVar != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            bxbVar = this.K.e;
            xbbVarArr2[0] = new t6f(r7);
            xbbVarArr2[r7] = new cj2(r7);
            xbbVarArr2[2] = new bia(r7);
            xbbVarArr2[3] = new tq8(uleVar, false);
            xbbVarArr2[4] = new vw9(r7);
            xbbVarArr2[5] = new cj2();
            i3 = 0;
            while (true) {
                xbbVarArr = this.L;
                if (i3 < xbbVarArr.length) {
                }
                xbbVarArr[i3].c(bxbVar != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new an(nm.M(24.0f), this.h);
        this.k0 = new an(nm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        yv1 yv1Var = this.K;
        rt1 rt1Var = this.r;
        if (rt1Var != null) {
            int i = 0;
            xbb[] xbbVarArr = this.L;
            if (!z) {
                this.R = null;
                rt1Var.setLeftDrawable((Drawable) null);
                rt1Var.g(null, null);
                while (i < xbbVarArr.length) {
                    xbb xbbVar = xbbVarArr[i];
                    if (xbbVar != null) {
                        xbbVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = mk7.w1(this.N).H1(yv1Var.a(), yv1Var.w4).intValue();
                xbb xbbVar2 = xbbVarArr[intValue];
                if (xbbVar2 != null) {
                    ule uleVar = this.h0;
                    if (intValue == 5) {
                        rt1Var.g(xbbVar2, "**oo**");
                        xbbVarArr[intValue].b(yle.u0(yle.ja, uleVar));
                        rt1Var.setLeftDrawable((Drawable) null);
                    } else {
                        rt1Var.g(null, null);
                        xbbVarArr[intValue].b(yle.u0(yle.ja, uleVar));
                        rt1Var.setLeftDrawable(xbbVarArr[intValue]);
                    }
                    this.R = xbbVarArr[intValue];
                    while (i < xbbVarArr.length) {
                        xbb xbbVar3 = xbbVarArr[i];
                        if (xbbVar3 != null) {
                            if (i == intValue) {
                                xbbVar3.d();
                            } else {
                                xbbVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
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
        k2d k2dVar;
        int M;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            k2d i = yv1Var.i();
            bxb bxbVar = yv1Var.e;
            if (yv1Var.k4 == 3) {
                long o7 = yv1Var.o7();
                if (o7 >= 0) {
                    k2dVar = yv1Var.getMessagesController().b2(Long.valueOf(o7));
                    bxbVar = null;
                } else {
                    bxbVar = yv1Var.getMessagesController().O0(Long.valueOf(-o7));
                    k2dVar = null;
                }
            } else {
                k2dVar = i;
            }
            sd0 sd0Var = this.M;
            s92 s92Var = this.e;
            if (k2dVar == null) {
                if (!qe2.p0(bxbVar)) {
                    if (bxbVar != null) {
                        sd0Var.p = 1.0f;
                        sd0Var.o(bxbVar);
                        if (s92Var != null) {
                            s92Var.setAnimatedEmojiDrawable(null);
                            s92Var.g(bxbVar, sd0Var);
                            if (bxbVar.forum) {
                                M = nm.M(mk7.w1(t9f.w0).S1().J(-bxbVar.id) ? 11.0f : 16.0f);
                            } else {
                                M = nm.M(21.0f);
                            }
                            s92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long b = yv1Var.b();
                int i2 = this.N;
                if (!qe2.A(i2, bxbVar, 24) || b == 0) {
                    s92Var.setAnimatedEmojiDrawable(null);
                    lt4.n(i2, bxbVar, sd0Var, s92Var);
                } else if (b > 0) {
                    k2d b2 = yv1Var.getMessagesController().b2(Long.valueOf(b));
                    sd0Var.p(b2);
                    s92Var.setAnimatedEmojiDrawable(null);
                    s92Var.g(b2, sd0Var);
                } else {
                    bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-b));
                    sd0Var.o(O0);
                    s92Var.setAnimatedEmojiDrawable(null);
                    s92Var.g(O0, sd0Var);
                }
                s92Var.setRoundRadius(nm.M(21.0f));
                return;
            }
            sd0Var.p(k2dVar);
            if (faf.B(k2dVar)) {
                sd0Var.p = 0.8f;
                sd0Var.f(12);
                if (s92Var != null) {
                    s92Var.setAnimatedEmojiDrawable(null);
                    s92Var.m(null, null, sd0Var, k2dVar);
                    return;
                }
                return;
            }
            if (faf.u(k2dVar)) {
                sd0Var.p = 0.8f;
                sd0Var.f(21);
                if (s92Var != null) {
                    s92Var.setAnimatedEmojiDrawable(null);
                    s92Var.m(null, null, sd0Var, k2dVar);
                    return;
                }
                return;
            }
            if (faf.D(k2dVar) && yv1Var.k4 == 3) {
                sd0Var.p = 0.8f;
                sd0Var.f(22);
                if (s92Var != null) {
                    s92Var.setAnimatedEmojiDrawable(null);
                    s92Var.m(null, null, sd0Var, k2dVar);
                    return;
                }
                return;
            }
            if (!faf.D(k2dVar)) {
                sd0Var.p = 1.0f;
                if (s92Var != null) {
                    s92Var.setAnimatedEmojiDrawable(null);
                    s92Var.a.T(k2dVar, sd0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            sd0Var.p = 0.8f;
            sd0Var.f(1);
            if (s92Var != null) {
                s92Var.setAnimatedEmojiDrawable(null);
                s92Var.m(null, null, sd0Var, k2dVar);
            }
        }
    }

    public final an c(long j) {
        if (j == 0) {
            return null;
        }
        an anVar = this.k0;
        anVar.j(j, false);
        anVar.k(Integer.valueOf(yle.u0(yle.ii, this.h0)));
        int M = nm.M(1.0f);
        anVar.M = 0;
        anVar.N = M;
        return anVar;
    }

    public boolean d() {
        return false;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != ex7.r4) {
            if (i == ex7.m3) {
                n(true);
            }
        } else {
            rt1 rt1Var = this.h;
            if (rt1Var != null) {
                rt1Var.invalidate();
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
                RectF rectF = nm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-nm.M(3.0f), -nm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - nm.O(0.33f), imageView.getScaleX() * nm.O(12.0f), yle.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * nm.O(7.66f), yle.ym);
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
        yv1 yv1Var;
        bxb bxbVar;
        ImageReceiver imageReceiver;
        String str;
        zt5 z4;
        long j;
        b12 b12Var;
        Drawable s;
        k2d b2;
        s92 s92Var = this.e;
        if (z) {
            if (!nm.S1()) {
                Point point = nm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            yv1Var = this.K;
            k2d i = yv1Var.i();
            bxbVar = yv1Var.e;
            boolean z5 = bxbVar == null && bxbVar.monoforum;
            if (bxbVar != null && bxbVar.monoforum) {
                bxbVar = yv1Var.getMessagesController().O0(Long.valueOf(bxbVar.linked_monoforum_id));
                if (bxbVar != null) {
                    return;
                }
                if (yv1Var.t7() != 0 && (b2 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.t7()))) != null) {
                    bxbVar = null;
                    i = b2;
                }
            }
            imageReceiver = s92Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = zt5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof rn)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!yv1Var.z4) {
                if (bxbVar != null) {
                    yv1Var.presentFragment(ProfileActivity.m3(-bxbVar.id), z2);
                    return;
                }
                return;
            }
            gsa gsaVar = this.g0;
            if (i == null) {
                boolean z6 = z3;
                if (bxbVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", bxbVar.id);
                    if (yv1Var.k4 == 3) {
                        bundle.putLong("topic_id", yv1Var.o7());
                    } else if (yv1Var.B4) {
                        bundle.putLong("topic_id", yv1Var.q4.j1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, gsaVar);
                    if (!z5) {
                        profileActivity.O3(yv1Var.y8);
                    }
                    profileActivity.V3(z6 ? 2 : 1);
                    yv1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (faf.D(i)) {
                    e eVar = gsaVar.x;
                    int[] iArr = gsaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!gsaVar.f && (eVar == null || gsaVar.r != eVar.getUserConfig().e() || gsaVar.s != 0 || !eVar.getMessagesController().J1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", yv1Var.a());
                    if (yv1Var.k4 == 3) {
                        bundle2.putLong("topic_id", yv1Var.o7());
                    }
                    gu6 gu6Var = new gu6(bundle2, gsaVar);
                    gu6Var.c = yv1Var.y8;
                    yv1Var.presentFragment(gu6Var, z2);
                    return;
                }
                if (yv1Var.k4 != 0 || z5 || faf.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    kt0 n0 = kt0.n0(yv1Var.getCurrentAccount(), i.id);
                    if (n0 != null) {
                        yv1Var.presentFragment(n0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (yv1Var.k4 == 3) {
                    long o7 = yv1Var.o7();
                    bundle2.putBoolean("saved", true);
                    if (o7 >= j) {
                        bundle2.putLong("user_id", o7);
                    } else {
                        bundle2.putLong("chat_id", -o7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", yv1Var.a());
                    }
                }
                if (faf.w(i)) {
                    bundle2.putLong("topic_id", yv1Var.b());
                }
                k7 k7Var = yv1Var.d2;
                bundle2.putBoolean("reportSpam", (k7Var == null || (b12Var = yv1Var.f1) == null || !b12Var.d(k7Var) || yv1Var.g2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", yle.u0(yle.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, gsaVar);
                if (!z5) {
                    profileActivity2.W3(yv1Var.z8, yv1Var.A8, yv1Var.B8);
                }
                profileActivity2.V3(z7 ? 2 : 1);
                yv1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        yv1Var = this.K;
        k2d i3 = yv1Var.i();
        bxbVar = yv1Var.e;
        if (bxbVar == null) {
        }
        if (bxbVar != null) {
            bxbVar = yv1Var.getMessagesController().O0(Long.valueOf(bxbVar.linked_monoforum_id));
            if (bxbVar != null) {
            }
        }
        imageReceiver = s92Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = zt5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!yv1Var.z4) {
        }
    }

    public final void g(int i, boolean z) {
        yqe yqeVar = this.J;
        if (yqeVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                fo0 fo0Var = this.a;
                if (z2) {
                    fo0Var.a(false, z);
                } else {
                    fo0Var.a(true, z);
                    yqeVar.b(i);
                }
            }
        }
    }

    public cg0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public gsa getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        rt1 rt1Var = this.r;
        return rt1Var != null ? rt1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        rt1 rt1Var = this.r;
        if (rt1Var != null) {
            return rt1Var;
        }
        vo voVar = this.s;
        if (voVar != null) {
            return voVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public bwa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        rt1 rt1Var = this.h;
        float max = rt1Var != null ? Math.max(0.0f, rt1Var.getExactWidthIncludeDrawables()) : 0.0f;
        rt1 rt1Var2 = this.r;
        if (rt1Var2 != null) {
            max = Math.max(max, rt1Var2.getExactWidthIncludeDrawables());
        }
        s92 s92Var = this.e;
        return (int) (max + ((s92Var == null || s92Var.getVisibility() != 0) ? nm.M(34.0f) : nm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = oz3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof z3a) || ((z3a) this.h.getRightDrawable2()).f != i) {
                z3a z3aVar = new z3a(i);
                z3aVar.b(yle.u0(i == 2 ? yle.j7 : yle.v8, this.h0));
                this.h.j(z3aVar);
                this.u0 = fj6.M0(i == 2 ? 2131744766 : 2131745391, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = yle.ii;
            ule uleVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ane.x(this, mutate, i2, uleVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            ane.x(this, mutate2, yle.ji, this.h0, mode);
            this.h.j(new wo2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = fj6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof z3a) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || gj3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof bn) && (((bn) this.h.getRightDrawable()).a instanceof cn)) {
                ((cn) ((bn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (gj3.f(emojiStatus) != 0) {
                this.j0.j(gj3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                ane.x(this, mutate3, yle.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(yle.u0(yle.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = fj6.M0(2131754797, null);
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
        rt1 rt1Var = this.h;
        ane.q(rt1Var);
        rt1 rt1Var2 = this.r;
        ane.q(rt1Var2);
        rt1Var.setTextColor(i);
        rt1Var2.setTextColor(i2);
        rt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        rt1 rt1Var = this.h;
        rt1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = fj6.M0(2131747433, null);
            } else {
                this.u0 = null;
            }
            rt1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(k2d k2dVar, boolean z) {
        sd0 sd0Var = this.M;
        sd0Var.p(k2dVar);
        boolean B = faf.B(k2dVar);
        s92 s92Var = this.e;
        if (B) {
            sd0Var.f(12);
            sd0Var.p = 0.8f;
            if (s92Var != null) {
                s92Var.m(null, null, sd0Var, k2dVar);
                return;
            }
            return;
        }
        if (faf.u(k2dVar)) {
            sd0Var.f(21);
            sd0Var.p = 0.8f;
            if (s92Var != null) {
                s92Var.m(null, null, sd0Var, k2dVar);
                return;
            }
            return;
        }
        if (!faf.D(k2dVar) || z) {
            sd0Var.p = 1.0f;
            if (s92Var != null) {
                s92Var.g(k2dVar, sd0Var);
                return;
            }
            return;
        }
        sd0Var.f(1);
        sd0Var.p = 0.8f;
        if (s92Var != null) {
            s92Var.m(null, null, sd0Var, k2dVar);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? fj6.M0(2131742622, null) : i == 1 ? fj6.M0(2131751732, null) : i == 5 ? fj6.M0(2131743225, null) : i == 4 ? fj6.M0(2131751730, null) : null;
        ule uleVar = this.h0;
        vo voVar = this.s;
        rt1 rt1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (rt1Var != null) {
                    rt1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        rt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            ane.W(rt1Var, i2, uleVar);
                            rt1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (voVar != null) {
                    voVar.c(charSequence, !fj6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        voVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            ane.U(voVar, i3, uleVar);
                            voVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (rt1Var != null) {
            if (this.d0 == null) {
                this.d0 = rt1Var.getText();
            }
            rt1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                rt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = yle.v8;
                ane.W(rt1Var, i4, uleVar);
                rt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (voVar != null) {
            if (this.d0 == null) {
                this.d0 = voVar.getText();
            }
            voVar.c(M0, !fj6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                voVar.setTextColor(num4.intValue());
            } else {
                int i5 = yle.v8;
                ane.U(voVar, i5, uleVar);
                voVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        h3d h3dVar;
        boolean z;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            this.b0 = 0;
            dxb dxbVar = yv1Var.y8;
            if (dxbVar != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(dxbVar instanceof yxb) && (!((z = dxbVar instanceof exb)) || dxbVar.participants_count > 200 || dxbVar.participants == null)) {
                    if (!z || dxbVar.participants_count <= 200) {
                        return;
                    }
                    this.b0 = dxbVar.online_count;
                    return;
                }
                for (int i2 = 0; i2 < dxbVar.participants.participants.size(); i2++) {
                    k2d b2 = mk7.w1(i).b2(Long.valueOf(dxbVar.participants.participants.get(i2).user_id));
                    if (b2 != null && (h3dVar = b2.status) != null && ((h3dVar.expires > currentTime || b2.id == t9f.h(i).e()) && b2.status.expires > 10000)) {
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
        tyb tybVar;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList m;
        int i6;
        ule uleVar = this.h0;
        boolean[] zArr = this.V;
        vo voVar = this.s;
        rt1 rt1Var = this.r;
        rt1 rt1Var2 = this.h;
        int i7 = this.N;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            if (yv1Var.k4 == 6) {
                String str = yv1Var.i4.link;
                j61[] j61VarArr = j61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            k2d i8 = yv1Var.i();
            bxb bxbVar = yv1Var.e;
            boolean z4 = faf.D(i8) && yv1Var.k4 == 0 && yv1Var.getMessagesController().J1().c() >= 3 && (this.y0 || mk7.g1().getInt("savedmsgschatshint", 0) < 3);
            if (((faf.D(i8) && !z4) || faf.B(i8) || ((i8 != null && i8.id == 489000) || ((i = yv1Var.k4) != 0 && i != 8))) && yv1Var.k4 != 3) {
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
                    mk7.g1().edit().putInt("savedmsgschatshint", mk7.g1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = mk7.w1(i7).G1(yv1Var.a(), yv1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (G1 != null && G1.length() != 0 && (!qe2.T(bxbVar) || bxbVar.megagroup)) {
                if (yv1Var.u8() && rt1Var2.getTag() != null) {
                    rt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(rt1Var2, (Property<rt1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new u92(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        rt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = mk7.w1(i7).H1(yv1Var.a(), yv1Var.w4);
                charSequence = (H1 == null || H1.intValue() != 5) ? G1 : oz3.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (yv1Var.u8() && !yv1Var.B4) {
                    if (rt1Var2.getTag() == null) {
                        rt1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            rt1Var2.setTranslationY(nm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(rt1Var2, (Property<rt1, Float>) property2, nm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new u92(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = yv1Var.k4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        n3a J1 = yv1Var.getMessagesController().J1();
                        long o7 = yv1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            m3a m3aVar = (m3a) arrayList.get(i10);
                            if (m3aVar.a == o7) {
                                i5 = m3aVar.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = fj6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (yv1Var.B4 && bxbVar != null) {
                            TLRPC.TL_forumTopic g = mk7.w1(i7).m4.g(bxbVar.id, yv1Var.b());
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
                                G = fj6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = bxbVar.title;
                                G = fj6.a0(null, null, 2131743427, objArr2);
                            }
                        } else if (bxbVar != null) {
                            dxb dxbVar = yv1Var.y8;
                            int i11 = this.b0;
                            if (qe2.T(bxbVar)) {
                                if (dxbVar == null || (i2 = dxbVar.participants_count) == 0) {
                                    G = bxbVar.megagroup ? dxbVar == null ? fj6.M0(2131748415, null).toLowerCase() : bxbVar.has_geo ? fj6.M0(2131748248, null).toLowerCase() : qe2.t0(bxbVar) ? fj6.M0(2131748244, null).toLowerCase() : fj6.M0(2131748247, null).toLowerCase() : qe2.t0(bxbVar) ? fj6.M0(2131752247, null).toLowerCase() : fj6.M0(2131752258, null).toLowerCase();
                                } else if (bxbVar.megagroup) {
                                    G = i11 > 1 ? zt6.o(fj6.G(i2, "Members", new Object[0]), ", ", fj6.G(Math.min(i11, dxbVar.participants_count), "OnlineCount", new Object[0])) : fj6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E1 = nm.E1();
                                    int i12 = dxbVar.participants_count;
                                    if (E1) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = fj6.S(iArr, i12);
                                    }
                                    G = bxbVar.megagroup ? fj6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : fj6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (qe2.k0(bxbVar)) {
                                G = fj6.M0(2131742140, null);
                            } else if (qe2.l0(bxbVar)) {
                                G = fj6.M0(2131742146, null);
                            } else {
                                int i13 = bxbVar.participants_count;
                                if (dxbVar != null && (tybVar = dxbVar.participants) != null) {
                                    i13 = tybVar.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? fj6.G(i13, "Members", new Object[0]) : zt6.o(fj6.G(i13, "Members", new Object[0]), ", ", fj6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                k2d b2 = mk7.w1(i7).b2(Long.valueOf(i8.id));
                                if (b2 != null) {
                                    i8 = b2;
                                }
                                if (!faf.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == t9f.h(i7).e()) {
                                            charSequence = z5 ? nm.I2(fj6.M0(2131745421, null), false) : fj6.M0(2131752112, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = fj6.M0(2131745084, null);
                                            } else if (mk7.O2(i8)) {
                                                charSequence = fj6.M0(2131743740, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? fj6.H(',', "BotUsers", i14) : faf.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = fj6.d0(i7, i8, zArr, this.i0 ? this.W : null);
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
                } else if (yv1Var.m4) {
                    charSequence = fj6.M0(2131752143, null);
                    z3 = false;
                } else {
                    if (yv1Var.b() == 0) {
                        wwe wweVar = yv1Var.getMessagesController().m4;
                        long j3 = -yv1Var.a();
                        int size = (!wweVar.f(j3) || (m = wweVar.m(j3)) == null) ? 0 : m.size();
                        G = size > 0 ? fj6.H(',', "Chats", size) : fj6.M0(2131752143, null);
                    } else {
                        TLRPC.TL_forumTopic g2 = mk7.w1(i7).m4.g(bxbVar.id, yv1Var.b());
                        int i15 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i15 > 0 ? fj6.G(i15, "messages", Integer.valueOf(i15)) : fj6.a0(null, null, 2131743427, lt4.i(i7, bxbVar, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? yle.ja : yle.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (rt1Var != null) {
                rt1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    ane.W(rt1Var, this.e0, uleVar);
                    rt1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    rt1Var.setTextColor(num.intValue());
                }
            } else {
                voVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    ane.U(voVar, this.e0, uleVar);
                    voVar.setTag(Integer.valueOf(this.e0));
                } else {
                    voVar.setTextColor(num2.intValue());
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
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            int i = this.N;
            ex7.f(i).b(this, ex7.V1);
            ex7.e().b(this, ex7.r4);
            if (yv1Var.k4 == 3) {
                ex7.f(i).b(this, ex7.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        an anVar = this.j0;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = this.k0;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            int i = this.N;
            ex7.f(i).n(this, ex7.V1);
            ex7.e().n(this, ex7.r4);
            if (yv1Var.k4 == 3) {
                ex7.f(i).n(this, ex7.m3);
            }
        }
        an anVar = this.j0;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.k0;
        if (anVar2 != null) {
            anVar2.b();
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
        rt1 rt1Var = this.r;
        if (rt1Var != null) {
            sb.append(rt1Var.getText());
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                sb.append(voVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(2131747318, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        s92 s92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - s92Var.getMeasuredHeight()) - 2) / 2) + (this.O ? nm.m : 0);
        int M = nm.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        s92Var.layout(i5, i6, s92Var.getMeasuredWidth() + i5, s92Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = s92Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + nm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        bwa bwaVar = (bwa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        rt1 rt1Var = this.h;
        if (visibility2 != 8) {
            rt1Var.layout(M2, (nm.M(1.66f) + measuredHeight) - rt1Var.getPaddingTop(), rt1Var.getMeasuredWidth() + M2, rt1Var.getPaddingBottom() + ((nm.M(1.66f) + (rt1Var.getTextHeight() + measuredHeight)) - rt1Var.getPaddingTop()));
            if (bwaVar != null) {
                bwaVar.layout(M2, nm.M(1.66f) + measuredHeight, bwaVar.getMeasuredWidth() + M2, nm.M(1.66f) + bwaVar.getTextHeight() + measuredHeight);
            }
        } else {
            rt1Var.layout(M2, (nm.M(11.0f) + measuredHeight) - rt1Var.getPaddingTop(), rt1Var.getMeasuredWidth() + M2, rt1Var.getPaddingBottom() + ((nm.M(11.0f) + (rt1Var.getTextHeight() + measuredHeight)) - rt1Var.getPaddingTop()));
            if (bwaVar != null) {
                bwaVar.layout(M2, nm.M(10.0f) + measuredHeight, bwaVar.getMeasuredWidth() + M2, nm.M(10.0f) + bwaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(nm.M(29.0f) + this.P, nm.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + nm.M(29.0f) + this.P, imageView.getMeasuredHeight() + nm.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(nm.M(19.333f) + this.P, measuredHeight - nm.M(8.0f), imageView2.getMeasuredWidth() + nm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (measuredHeight - nm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(nm.M(28.0f) + this.P, nm.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + nm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + nm.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(nm.M(28.0f) + this.P, nm.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + nm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + nm.M(24.0f) + measuredHeight);
        }
        rt1 rt1Var2 = this.r;
        if (rt1Var2 != null) {
            rt1Var2.layout(M2, M, rt1Var2.getMeasuredWidth() + M2, rt1Var2.getTextHeight() + M);
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                voVar.layout(M2, M, voVar.getMeasuredWidth() + M2, voVar.getTextHeight() + M);
            }
        }
        bwa bwaVar2 = (bwa) this.w.get();
        if (bwaVar2 != null) {
            bwaVar2.layout(M2, M, bwaVar2.getMeasuredWidth() + M2, bwaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        s92 s92Var = this.e;
        int M = size - nm.M((s92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        s92Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_31);
        rt1 rt1Var = this.h;
        rt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        vo voVar = this.s;
        rt1 rt1Var2 = this.r;
        if (rt1Var2 != null) {
            rt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
        } else if (voVar != null) {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.S;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.T = i3;
            View view = (bwa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            bwa bwaVar = new bwa(getContext());
            atomicReference.set(bwaVar);
            int i4 = yle.u8;
            ule uleVar = this.h0;
            ane.W(bwaVar, i4, uleVar);
            bwaVar.setTextSizePx(nm.M(this.p0 ? 17.5f : 18.0f));
            bwaVar.setGravity(3);
            bwaVar.setTypeface(nm.o());
            bwaVar.setLeftDrawableTopPadding(-nm.M(1.3f));
            bwaVar.i(rt1Var.getRightDrawable());
            bwaVar.j(rt1Var.getRightDrawable2());
            bwaVar.setRightDrawableOutside(rt1Var.getRightDrawableOutside());
            bwaVar.setLeftDrawable(rt1Var.getLeftDrawable());
            bwaVar.l(rt1Var.getText(), false);
            ViewPropertyAnimator duration = bwaVar.animate().alpha(0.0f).setDuration(350L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).withEndAction(new o92(this, (byte) 0)).start();
            addView(bwaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (bwa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            bwa bwaVar2 = new bwa(getContext());
            atomicReference2.set(bwaVar2);
            int i5 = yle.v8;
            ane.W(bwaVar2, i5, uleVar);
            bwaVar2.setTag(Integer.valueOf(i5));
            bwaVar2.setTextSizePx(nm.M(this.p0 ? 13.5f : 14.0f));
            bwaVar2.setGravity(3);
            if (rt1Var2 != null) {
                bwaVar2.l(rt1Var2.getText(), false);
            } else if (voVar != null) {
                bwaVar2.l(voVar.getText(), false);
            }
            bwaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63Var).withEndAction(new o92(this, (byte) 1)).start();
            addView(bwaVar2);
            setClipChildren(false);
        }
        bwa bwaVar3 = (bwa) atomicReference.get();
        if (bwaVar3 != null) {
            bwaVar3.measure(nu8.g((s92Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        m61 m61Var = this.l0;
        o92 o92Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            m61Var.c(true);
            nm.r(o92Var);
            nm.i3(o92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            m61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            nm.r(o92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(bxb bxbVar) {
        sd0 sd0Var = this.M;
        sd0Var.o(bxbVar);
        s92 s92Var = this.e;
        if (s92Var != null) {
            s92Var.g(bxbVar, sd0Var);
            s92Var.setRoundRadius(nm.M(qe2.c0(bxbVar) ? (bxbVar == null || !mk7.w1(t9f.w0).S1().J(-bxbVar.id)) ? 16.0f : 11.0f : 21.0f));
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
            rt1 rt1Var = this.r;
            if (rt1Var != null) {
                rt1Var.k(charSequence);
            } else {
                vo voVar = this.s;
                if (voVar != null) {
                    voVar.setText(charSequence);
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

    public void setUserAvatar(k2d k2dVar) {
        k(k2dVar, false);
    }

    @Override // rle
    public final void updateColors() {
        xbb xbbVar = this.R;
        ule uleVar = this.h0;
        if (xbbVar != null) {
            xbbVar.b(yle.u0(yle.ja, uleVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = yle.u0(yle.ii, uleVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        an anVar = this.k0;
        if (anVar != null) {
            anVar.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
        }
        an anVar2 = this.j0;
        if (anVar2 != null) {
            anVar2.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = yle.u0(yle.ii, uleVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = yle.u0(yle.ji, uleVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        rt1 rt1Var = this.h;
        if (rt1Var != null) {
            try {
                if (rt1Var.getRightDrawable2() instanceof z3a) {
                    z3a z3aVar = (z3a) rt1Var.getRightDrawable2();
                    z3aVar.b(yle.u0(z3aVar.f == 2 ? yle.j7 : yle.v8, uleVar));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
