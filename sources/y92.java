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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class y92 extends FrameLayout implements wa4, ut7, kvb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final l0c G;
    public final gw1 H;
    public final s9b[] I;
    public final uc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public s9b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final in0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final gqa d0;
    public final u92 e;
    public final nvb e0;
    public final boolean f;
    public boolean f0;
    public final hm g0;
    public final tt1 h;
    public final hm h0;
    public final z51 i0;
    public final q92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final tt1 r;
    public String r0;
    public final ao s;
    public Drawable s0;
    public Drawable t0;
    public Drawable u0;
    public boolean v0;
    public final AtomicReference w;
    public PorterDuffColorFilter w0;
    public final ImageView x;
    public PorterDuffColorFilter x0;
    public final ImageView y;
    public int y0;
    public int z0;

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0104, code lost:
    
        if (r3 != 6) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x02cd, code lost:
    
        if (r0.v4 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00f6, code lost:
    
        if (r3.v4 != false) goto L41;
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
    public y92(Context context, e eVar, boolean z, nvb nvbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        s9b[] s9bVarArr;
        int i4;
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        s9b[] s9bVarArr2 = new s9b[6];
        this.I = s9bVarArr2;
        this.J = new uc0((nvb) null);
        this.K = uic.t0;
        this.L = true;
        this.M = ul.M(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new z51(this);
        this.j0 = new q92(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = nvbVar;
        boolean z3 = eVar instanceof gw1;
        if (z3) {
            this.H = (gw1) eVar;
        }
        gw1 gw1Var = this.H;
        boolean z4 = gw1Var != null && ((i4 = gw1Var.g4) == 0 || i4 == 8) && !ijc.B(gw1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        u92 u92Var = new u92(this, context, eVar, z4, nvbVar);
        this.e = u92Var;
        if (z3 || (eVar instanceof l7c)) {
            gw1 gw1Var2 = this.H;
            if (gw1Var2 == null || ((i = gw1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !ijc.w(gw1Var2.f))) {
                this.d0 = new gqa(eVar);
            }
            gw1 gw1Var3 = this.H;
            if (gw1Var3 != null) {
                if (gw1Var3.j8()) {
                    gw1 gw1Var4 = this.H;
                    if (gw1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        u92Var.setVisibility(8);
                    }
                }
                int i5 = this.H.g4;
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
        u92Var.setContentDescription(fg6.M0(2131754793, null));
        u92Var.setRoundRadius(ul.M(21.0f));
        addView(u92Var);
        if (z4) {
            gw1 gw1Var5 = this.H;
            TLRPC.Chat chat2 = gw1Var5 != null ? gw1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                b7f.b(u92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            u92Var.setOnClickListener(new View.OnClickListener(this) { // from class: s92
                public final /* synthetic */ y92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    y92 y92Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!y92Var.d()) {
                                y92Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            y92Var.e(false, false);
                            break;
                    }
                }
            });
        }
        tt1 tt1Var = new tt1(context, atomicReference);
        this.h = tt1Var;
        tt1Var.setEllipsizeByGradient(true);
        qwb.W(tt1Var, svb.A8, nvbVar);
        tt1Var.setTextSize(18);
        tt1Var.setGravity(3);
        tt1Var.setTypeface(ul.o());
        tt1Var.setLeftDrawableTopPadding(-ul.M(1.3f));
        tt1Var.setCanHideRightDrawable(false);
        tt1Var.setRightDrawableOutside(true);
        tt1Var.setPadding(0, ul.M(6.0f), 0, ul.M(12.0f));
        addView(tt1Var);
        if (o()) {
            ao aoVar = new ao(context, true, true, true);
            this.s = aoVar;
            aoVar.b(0.3f, 320L, n63Var);
            aoVar.setEllipsizeByGradient(true);
            int i6 = svb.B8;
            qwb.U(aoVar, i6, nvbVar);
            aoVar.setTag(Integer.valueOf(i6));
            aoVar.setTextSize(ul.M(14.0f));
            aoVar.setGravity(3);
            aoVar.setPadding(0, 0, ul.M(10.0f), 0);
            aoVar.setTranslationY(-ul.M(1.0f));
            addView(aoVar);
        } else {
            tt1 tt1Var2 = new tt1(context, atomicReference2);
            this.r = tt1Var2;
            tt1Var2.setEllipsizeByGradient(true);
            int i7 = svb.B8;
            qwb.W(tt1Var2, i7, nvbVar);
            tt1Var2.setTag(Integer.valueOf(i7));
            tt1Var2.setTextSize(14);
            tt1Var2.setGravity(3);
            tt1Var2.setPadding(0, 0, ul.M(10.0f), 0);
            addView(tt1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new xl0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            l0c l0cVar = new l0c(context, nvbVar);
            this.G = l0cVar;
            imageView2.setImageDrawable(l0cVar);
            l0cVar.k = true;
            l0cVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new xc1((Object) this, (Object) nvbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(fg6.M0(2131745182, null));
            } else {
                imageView2.setContentDescription(fg6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            qwb.s(imageView3, svb.s8, nvbVar, PorterDuff.Mode.SRC_IN);
            imageView3.setAlpha(0.0f);
            imageView3.setVisibility(4);
            imageView3.setScaleY(0.0f);
            imageView3.setScaleX(0.0f);
            addView(imageView3);
            ImageView imageView4 = new ImageView(context);
            this.F = imageView4;
            imageView4.setImageResource(R.drawable.star_small_inner);
            imageView4.setAlpha(0.0f);
            imageView4.setVisibility(4);
            imageView4.setScaleY(0.0f);
            imageView4.setScaleX(0.0f);
            addView(imageView4);
        }
        gw1 gw1Var6 = this.H;
        if (gw1Var6 != null && ((i2 = gw1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (gw1Var6.j8()) {
                gw1 gw1Var7 = this.H;
                if (!gw1Var7.x4) {
                }
            }
            if (!ijc.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: s92
                    public final /* synthetic */ y92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        y92 y92Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!y92Var.d()) {
                                    y92Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                y92Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                s9bVarArr2[0] = new wfc(r7);
                s9bVarArr2[r7] = new bj2(r7);
                s9bVarArr2[2] = new jfa(r7);
                s9bVarArr2[3] = new jn8(nvbVar, false);
                s9bVarArr2[4] = new eu9(r7);
                s9bVarArr2[5] = new bj2();
                i3 = 0;
                while (true) {
                    s9bVarArr = this.I;
                    if (i3 < s9bVarArr.length) {
                        break;
                    }
                    s9bVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            s9bVarArr2[0] = new wfc(r7);
            s9bVarArr2[r7] = new bj2(r7);
            s9bVarArr2[2] = new jfa(r7);
            s9bVarArr2[3] = new jn8(nvbVar, false);
            s9bVarArr2[4] = new eu9(r7);
            s9bVarArr2[5] = new bj2();
            i3 = 0;
            while (true) {
                s9bVarArr = this.I;
                if (i3 < s9bVarArr.length) {
                }
                s9bVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new hm(ul.M(24.0f), this.h);
        this.h0 = new hm(ul.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        gw1 gw1Var = this.H;
        tt1 tt1Var = this.r;
        if (tt1Var != null) {
            int i = 0;
            s9b[] s9bVarArr = this.I;
            if (!z) {
                this.O = null;
                tt1Var.setLeftDrawable((Drawable) null);
                tt1Var.g(null, null);
                while (i < s9bVarArr.length) {
                    s9b s9bVar = s9bVarArr[i];
                    if (s9bVar != null) {
                        s9bVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = qh7.s1(this.K).D1(gw1Var.a(), gw1Var.s4).intValue();
                s9b s9bVar2 = s9bVarArr[intValue];
                if (s9bVar2 != null) {
                    nvb nvbVar = this.e0;
                    if (intValue == 5) {
                        tt1Var.g(s9bVar2, "**oo**");
                        s9bVarArr[intValue].b(svb.w0(svb.pa, nvbVar));
                        tt1Var.setLeftDrawable((Drawable) null);
                    } else {
                        tt1Var.g(null, null);
                        s9bVarArr[intValue].b(svb.w0(svb.pa, nvbVar));
                        tt1Var.setLeftDrawable(s9bVarArr[intValue]);
                    }
                    this.O = s9bVarArr[intValue];
                    while (i < s9bVarArr.length) {
                        s9b s9bVar3 = s9bVarArr[i];
                        if (s9bVar3 != null) {
                            if (i == intValue) {
                                s9bVar3.d();
                            } else {
                                s9bVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            TLRPC.User i = gw1Var.i();
            TLRPC.Chat chat = gw1Var.e;
            if (gw1Var.g4 == 3) {
                long e7 = gw1Var.e7();
                if (e7 >= 0) {
                    user = gw1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = gw1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = i;
            }
            uc0 uc0Var = this.J;
            u92 u92Var = this.e;
            if (user == null) {
                if (!se2.p0(chat)) {
                    if (chat != null) {
                        uc0Var.p = 1.0f;
                        uc0Var.p(chat);
                        if (u92Var != null) {
                            u92Var.setAnimatedEmojiDrawable(null);
                            u92Var.g(chat, uc0Var);
                            if (chat.forum) {
                                M = ul.M(qh7.s1(uic.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = ul.M(21.0f);
                            }
                            u92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = gw1Var.c();
                int i2 = this.K;
                if (!se2.A(i2, chat, 24) || c == 0) {
                    u92Var.setAnimatedEmojiDrawable(null);
                    vr4.o(i2, chat, uc0Var, u92Var);
                } else if (c > 0) {
                    TLRPC.User X1 = gw1Var.getMessagesController().X1(Long.valueOf(c));
                    uc0Var.q(X1);
                    u92Var.setAnimatedEmojiDrawable(null);
                    u92Var.g(X1, uc0Var);
                } else {
                    TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-c));
                    uc0Var.p(M0);
                    u92Var.setAnimatedEmojiDrawable(null);
                    u92Var.g(M0, uc0Var);
                }
                u92Var.setRoundRadius(ul.M(21.0f));
                return;
            }
            uc0Var.q(user);
            if (ijc.B(user)) {
                uc0Var.p = 0.8f;
                uc0Var.f(12);
                if (u92Var != null) {
                    u92Var.setAnimatedEmojiDrawable(null);
                    u92Var.n(null, null, uc0Var, user);
                    return;
                }
                return;
            }
            if (ijc.u(user)) {
                uc0Var.p = 0.8f;
                uc0Var.f(21);
                if (u92Var != null) {
                    u92Var.setAnimatedEmojiDrawable(null);
                    u92Var.n(null, null, uc0Var, user);
                    return;
                }
                return;
            }
            if (ijc.D(user) && gw1Var.g4 == 3) {
                uc0Var.p = 0.8f;
                uc0Var.f(22);
                if (u92Var != null) {
                    u92Var.setAnimatedEmojiDrawable(null);
                    u92Var.n(null, null, uc0Var, user);
                    return;
                }
                return;
            }
            if (!ijc.D(user)) {
                uc0Var.p = 1.0f;
                if (u92Var != null) {
                    u92Var.setAnimatedEmojiDrawable(null);
                    u92Var.a.V(user, uc0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            uc0Var.p = 0.8f;
            uc0Var.f(1);
            if (u92Var != null) {
                u92Var.setAnimatedEmojiDrawable(null);
                u92Var.n(null, null, uc0Var, user);
            }
        }
    }

    public final hm c(long j) {
        if (j == 0) {
            return null;
        }
        hm hmVar = this.h0;
        hmVar.j(j, false);
        hmVar.k(Integer.valueOf(svb.w0(svb.oi, this.e0)));
        int M = ul.M(1.0f);
        hmVar.J = 0;
        hmVar.K = M;
        return hmVar;
    }

    public boolean d() {
        return false;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != yt7.n4) {
            if (i == yt7.j3) {
                n(true);
            }
        } else {
            tt1 tt1Var = this.h;
            if (tt1Var != null) {
                tt1Var.invalidate();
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
        float a = this.i0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.l0) {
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
                RectF rectF = ul.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-ul.M(3.0f), -ul.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - ul.O(0.33f), imageView.getScaleX() * ul.O(12.0f), svb.Em);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * ul.O(7.66f), svb.Em);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r2.getImageReceiver().E() != false) goto L11;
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
        gw1 gw1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        rr5 z4;
        long j;
        c12 c12Var;
        Drawable t;
        TLRPC.User X1;
        u92 u92Var = this.e;
        if (z) {
            if (!ul.Q1()) {
                Point point = ul.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            gw1Var = this.H;
            TLRPC.User i = gw1Var.i();
            chat = gw1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = gw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (gw1Var.j7() != 0 && (X1 = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.j7()))) != null) {
                    chat = null;
                    i = X1;
                }
            }
            imageReceiver = u92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = rr5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof ym)) {
                    z4.L((BitmapDrawable) t, str, false);
                }
            }
            if (!gw1Var.v4) {
                if (chat != null) {
                    gw1Var.presentFragment(ProfileActivity.a3(-chat.id), z2);
                    return;
                }
                return;
            }
            gqa gqaVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (gw1Var.g4 == 3) {
                        bundle.putLong("topic_id", gw1Var.e7());
                    } else if (gw1Var.x4) {
                        bundle.putLong("topic_id", gw1Var.m4.f1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, gqaVar);
                    if (!z5) {
                        profileActivity.B3(gw1Var.s8);
                    }
                    profileActivity.I3(z6 ? 2 : 1);
                    gw1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (ijc.D(i)) {
                    e eVar = gqaVar.x;
                    int[] iArr = gqaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!gqaVar.f && (eVar == null || gqaVar.r != eVar.getUserConfig().e() || gqaVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", gw1Var.a());
                    if (gw1Var.g4 == 3) {
                        bundle2.putLong("topic_id", gw1Var.e7());
                    }
                    vq6 vq6Var = new vq6(bundle2, gqaVar);
                    vq6Var.c = gw1Var.s8;
                    gw1Var.presentFragment(vq6Var, z2);
                    return;
                }
                if (gw1Var.g4 != 0 || z5 || ijc.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    us0 f0 = us0.f0(gw1Var.getCurrentAccount(), i.id);
                    if (f0 != null) {
                        gw1Var.presentFragment(f0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (gw1Var.g4 == 3) {
                    long e7 = gw1Var.e7();
                    bundle2.putBoolean("saved", true);
                    if (e7 >= j) {
                        bundle2.putLong("user_id", e7);
                    } else {
                        bundle2.putLong("chat_id", -e7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", gw1Var.a());
                    }
                }
                if (ijc.w(i)) {
                    bundle2.putLong("topic_id", gw1Var.c());
                }
                m7 m7Var = gw1Var.Z1;
                bundle2.putBoolean("reportSpam", (m7Var == null || (c12Var = gw1Var.b1) == null || !c12Var.d(m7Var) || gw1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", svb.w0(svb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, gqaVar);
                if (!z5) {
                    profileActivity2.J3(gw1Var.t8, gw1Var.u8, gw1Var.v8);
                }
                profileActivity2.I3(z7 ? 2 : 1);
                gw1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        gw1Var = this.H;
        TLRPC.User i3 = gw1Var.i();
        chat = gw1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = gw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = u92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = rr5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) t, str, false);
            }
        }
        if (!gw1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        l0c l0cVar = this.G;
        if (l0cVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                in0 in0Var = this.a;
                if (z2) {
                    in0Var.a(false, z);
                } else {
                    in0Var.a(true, z);
                    l0cVar.b(i);
                }
            }
        }
    }

    public gf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public gqa getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        tt1 tt1Var = this.r;
        return tt1Var != null ? tt1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        tt1 tt1Var = this.r;
        if (tt1Var != null) {
            return tt1Var;
        }
        ao aoVar = this.s;
        if (aoVar != null) {
            return aoVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public tta getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        tt1 tt1Var = this.h;
        float max = tt1Var != null ? Math.max(0.0f, tt1Var.getExactWidthIncludeDrawables()) : 0.0f;
        tt1 tt1Var2 = this.r;
        if (tt1Var2 != null) {
            max = Math.max(max, tt1Var2.getExactWidthIncludeDrawables());
        }
        u92 u92Var = this.e;
        return (int) (max + ((u92Var == null || u92Var.getVisibility() != 0) ? ul.M(34.0f) : ul.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = yx3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof a1a) || ((a1a) this.h.getRightDrawable2()).f != i) {
                a1a a1aVar = new a1a(i);
                a1aVar.b(svb.w0(i == 2 ? svb.p7 : svb.B8, this.e0));
                this.h.j(a1aVar);
                this.r0 = fg6.M0(i == 2 ? 2131744945 : 2131745535, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = svb.oi;
            nvb nvbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.x(this, mutate, i2, nvbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            qwb.x(this, mutate2, svb.pi, this.e0, mode);
            this.h.j(new uo2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = fg6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof a1a) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || ai3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof im) && (((im) this.h.getRightDrawable()).a instanceof jm)) {
                ((jm) ((im) this.h.getRightDrawable()).a).o(this.h);
            }
            if (ai3.f(emojiStatus) != 0) {
                this.g0.j(ai3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                qwb.x(this, mutate3, svb.oi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(svb.w0(svb.oi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = fg6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.q0 = null;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        tt1 tt1Var = this.h;
        qwb.q(tt1Var);
        tt1 tt1Var2 = this.r;
        qwb.q(tt1Var2);
        tt1Var.setTextColor(i);
        tt1Var2.setTextColor(i2);
        tt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        tt1 tt1Var = this.h;
        tt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = fg6.M0(2131747576, null);
            } else {
                this.r0 = null;
            }
            tt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        uc0 uc0Var = this.J;
        uc0Var.q(user);
        boolean B = ijc.B(user);
        u92 u92Var = this.e;
        if (B) {
            uc0Var.f(12);
            uc0Var.p = 0.8f;
            if (u92Var != null) {
                u92Var.n(null, null, uc0Var, user);
                return;
            }
            return;
        }
        if (ijc.u(user)) {
            uc0Var.f(21);
            uc0Var.p = 0.8f;
            if (u92Var != null) {
                u92Var.n(null, null, uc0Var, user);
                return;
            }
            return;
        }
        if (!ijc.D(user) || z) {
            uc0Var.p = 1.0f;
            if (u92Var != null) {
                u92Var.g(user, uc0Var);
                return;
            }
            return;
        }
        uc0Var.f(1);
        uc0Var.p = 0.8f;
        if (u92Var != null) {
            u92Var.n(null, null, uc0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? fg6.M0(2131742806, null) : i == 1 ? fg6.M0(2131751767, null) : i == 5 ? fg6.M0(2131743407, null) : i == 4 ? fg6.M0(2131751765, null) : null;
        nvb nvbVar = this.e0;
        ao aoVar = this.s;
        tt1 tt1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (tt1Var != null) {
                    tt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        tt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            qwb.W(tt1Var, i2, nvbVar);
                            tt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (aoVar != null) {
                    aoVar.c(charSequence, !fg6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        aoVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            qwb.U(aoVar, i3, nvbVar);
                            aoVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (tt1Var != null) {
            if (this.a0 == null) {
                this.a0 = tt1Var.getText();
            }
            tt1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                tt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = svb.B8;
                qwb.W(tt1Var, i4, nvbVar);
                tt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (aoVar != null) {
            if (this.a0 == null) {
                this.a0 = aoVar.getText();
            }
            aoVar.c(M0, !fg6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                aoVar.setTextColor(num4.intValue());
            } else {
                int i5 = svb.B8;
                qwb.U(aoVar, i5, nvbVar);
                aoVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = gw1Var.s8;
            if (chatFull != null) {
                int i = this.K;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (!z || chatFull.participants_count <= 200) {
                        return;
                    }
                    this.V = chatFull.online_count;
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == uic.h(i).e()) && X1.status.expires > 10000)) {
                        this.V++;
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
        TLRPC.ChatParticipants chatParticipants;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList l;
        int i6;
        nvb nvbVar = this.e0;
        boolean[] zArr = this.S;
        ao aoVar = this.s;
        tt1 tt1Var = this.r;
        tt1 tt1Var2 = this.h;
        int i7 = this.K;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            if (gw1Var.g4 == 6) {
                String str = gw1Var.e4.link;
                v51[] v51VarArr = v51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = gw1Var.i();
            TLRPC.Chat chat = gw1Var.e;
            boolean z4 = ijc.D(i8) && gw1Var.g4 == 0 && gw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || qh7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((ijc.D(i8) && !z4) || ijc.B(i8) || ((i8 != null && i8.id == 489000) || ((i = gw1Var.g4) != 0 && i != 8))) && gw1Var.g4 != 3) {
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
                if (!this.v0) {
                    qh7.e1().edit().putInt("savedmsgschatshint", qh7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = qh7.s1(i7).C1(gw1Var.a(), gw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!se2.T(chat) || chat.megagroup)) {
                if (gw1Var.j8() && tt1Var2.getTag() != null) {
                    tt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(tt1Var2, (Property<tt1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new x92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        tt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = qh7.s1(i7).D1(gw1Var.a(), gw1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : yx3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (gw1Var.j8() && !gw1Var.x4) {
                    if (tt1Var2.getTag() == null) {
                        tt1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            tt1Var2.setTranslationY(ul.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(tt1Var2, (Property<tt1, Float>) property2, ul.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new x92(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = gw1Var.g4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        p0a F1 = gw1Var.getMessagesController().F1();
                        long e7 = gw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            o0a o0aVar = (o0a) arrayList.get(i10);
                            if (o0aVar.a == e7) {
                                i5 = o0aVar.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = fg6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (gw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = qh7.s1(i7).j4.f(chat.id, gw1Var.c());
                            if (f != null) {
                                i3 = 1;
                                i4 = f.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = fg6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = fg6.a0(null, null, 2131743609, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = gw1Var.s8;
                            int i11 = this.V;
                            if (se2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? fg6.M0(2131748523, null).toLowerCase() : chat.has_geo ? fg6.M0(2131748386, null).toLowerCase() : se2.t0(chat) ? fg6.M0(2131748382, null).toLowerCase() : fg6.M0(2131748385, null).toLowerCase() : se2.t0(chat) ? fg6.M0(2131752281, null).toLowerCase() : fg6.M0(2131752292, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? xg4.y(fg6.G(i2, "Members", new Object[0]), ", ", fg6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : fg6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean C12 = ul.C1();
                                    int i12 = chatFull.participants_count;
                                    if (C12) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = fg6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? fg6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : fg6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (se2.k0(chat)) {
                                G = fg6.M0(2131742329, null);
                            } else if (se2.l0(chat)) {
                                G = fg6.M0(2131742335, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? fg6.G(i13, "Members", new Object[0]) : xg4.y(fg6.G(i13, "Members", new Object[0]), ", ", fg6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User X1 = qh7.s1(i7).X1(Long.valueOf(i8.id));
                                if (X1 != null) {
                                    i8 = X1;
                                }
                                if (!ijc.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == uic.h(i7).e()) {
                                            charSequence = z5 ? ul.F2(fg6.M0(2131745565, null), false) : fg6.M0(2131752147, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = fg6.M0(2131745234, null);
                                            } else if (qh7.K2(i8)) {
                                                charSequence = fg6.M0(2131743920, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? fg6.H(',', "BotUsers", i14) : ijc.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = fg6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (gw1Var.i4) {
                    charSequence = fg6.M0(2131752177, null);
                    z3 = false;
                } else {
                    if (gw1Var.c() == 0) {
                        l6c l6cVar = gw1Var.getMessagesController().j4;
                        long j3 = -gw1Var.a();
                        int size = (!l6cVar.e(j3) || (l = l6cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? fg6.H(',', "Chats", size) : fg6.M0(2131752177, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = qh7.s1(i7).j4.f(chat.id, gw1Var.c());
                        int i15 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i15 > 0 ? fg6.G(i15, "messages", Integer.valueOf(i15)) : fg6.a0(null, null, 2131743609, vr4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? svb.pa : svb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (tt1Var != null) {
                tt1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    qwb.W(tt1Var, this.b0, nvbVar);
                    tt1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    tt1Var.setTextColor(num.intValue());
                }
            } else {
                aoVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    qwb.U(aoVar, this.b0, nvbVar);
                    aoVar.setTag(Integer.valueOf(this.b0));
                } else {
                    aoVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.o(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            yt7.f(i).b(this, yt7.V1);
            yt7.e().b(this, yt7.n4);
            if (gw1Var.g4 == 3) {
                yt7.f(i).b(this, yt7.j3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        hm hmVar = this.g0;
        if (hmVar != null) {
            hmVar.a();
        }
        hm hmVar2 = this.h0;
        if (hmVar2 != null) {
            hmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            yt7.f(i).n(this, yt7.V1);
            yt7.e().n(this, yt7.n4);
            if (gw1Var.g4 == 3) {
                yt7.f(i).n(this, yt7.j3);
            }
        }
        hm hmVar = this.g0;
        if (hmVar != null) {
            hmVar.b();
        }
        hm hmVar2 = this.h0;
        if (hmVar2 != null) {
            hmVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.q0 != null) {
            sb.append(", ");
            sb.append(this.q0);
        }
        if (this.r0 != null) {
            sb.append(", ");
            sb.append(this.r0);
        }
        sb.append("\n");
        tt1 tt1Var = this.r;
        if (tt1Var != null) {
            sb.append(tt1Var.getText());
        } else {
            ao aoVar = this.s;
            if (aoVar != null) {
                sb.append(aoVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fg6.M0(2131747461, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        u92 u92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - u92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? ul.m : 0);
        int M = ul.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        u92Var.layout(i5, i6, u92Var.getMeasuredWidth() + i5, u92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = u92Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + ul.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        tta ttaVar = (tta) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        tt1 tt1Var = this.h;
        if (visibility2 != 8) {
            tt1Var.layout(M2, (ul.M(1.66f) + measuredHeight) - tt1Var.getPaddingTop(), tt1Var.getMeasuredWidth() + M2, tt1Var.getPaddingBottom() + ((ul.M(1.66f) + (tt1Var.getTextHeight() + measuredHeight)) - tt1Var.getPaddingTop()));
            if (ttaVar != null) {
                ttaVar.layout(M2, ul.M(1.66f) + measuredHeight, ttaVar.getMeasuredWidth() + M2, ul.M(1.66f) + ttaVar.getTextHeight() + measuredHeight);
            }
        } else {
            tt1Var.layout(M2, (ul.M(11.0f) + measuredHeight) - tt1Var.getPaddingTop(), tt1Var.getMeasuredWidth() + M2, tt1Var.getPaddingBottom() + ((ul.M(11.0f) + (tt1Var.getTextHeight() + measuredHeight)) - tt1Var.getPaddingTop()));
            if (ttaVar != null) {
                ttaVar.layout(M2, ul.M(10.0f) + measuredHeight, ttaVar.getMeasuredWidth() + M2, ul.M(10.0f) + ttaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(ul.M(29.0f) + this.M, ul.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + ul.M(29.0f) + this.M, imageView.getMeasuredHeight() + ul.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(ul.M(19.333f) + this.M, measuredHeight - ul.M(8.0f), imageView2.getMeasuredWidth() + ul.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - ul.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(ul.M(28.0f) + this.M, ul.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + ul.M(28.0f) + this.M, imageView3.getMeasuredHeight() + ul.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(ul.M(28.0f) + this.M, ul.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + ul.M(28.0f) + this.M, imageView4.getMeasuredHeight() + ul.M(24.0f) + measuredHeight);
        }
        tt1 tt1Var2 = this.r;
        if (tt1Var2 != null) {
            tt1Var2.layout(M2, M, tt1Var2.getMeasuredWidth() + M2, tt1Var2.getTextHeight() + M);
        } else {
            ao aoVar = this.s;
            if (aoVar != null) {
                aoVar.layout(M2, M, aoVar.getMeasuredWidth() + M2, aoVar.getTextHeight() + M);
            }
        }
        tta ttaVar2 = (tta) this.w.get();
        if (ttaVar2 != null) {
            ttaVar2.layout(M2, M, ttaVar2.getMeasuredWidth() + M2, ttaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        u92 u92Var = this.e;
        int M = size - ul.M((u92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        u92Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_31);
        tt1 tt1Var = this.h;
        tt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        ao aoVar = this.s;
        tt1 tt1Var2 = this.r;
        if (tt1Var2 != null) {
            tt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
        } else if (aoVar != null) {
            aoVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(ul.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(ul.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (tta) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            tta ttaVar = new tta(getContext());
            atomicReference.set(ttaVar);
            int i4 = svb.A8;
            nvb nvbVar = this.e0;
            qwb.W(ttaVar, i4, nvbVar);
            ttaVar.setTextSizePx(ul.M(this.m0 ? 17.5f : 18.0f));
            ttaVar.setGravity(3);
            ttaVar.setTypeface(ul.o());
            ttaVar.setLeftDrawableTopPadding(-ul.M(1.3f));
            ttaVar.i(tt1Var.getRightDrawable());
            ttaVar.j(tt1Var.getRightDrawable2());
            ttaVar.setRightDrawableOutside(tt1Var.getRightDrawableOutside());
            ttaVar.setLeftDrawable(tt1Var.getLeftDrawable());
            ttaVar.l(tt1Var.getText(), false);
            ViewPropertyAnimator duration = ttaVar.animate().alpha(0.0f).setDuration(350L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).withEndAction(new q92(this, (byte) 0)).start();
            addView(ttaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (tta) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            tta ttaVar2 = new tta(getContext());
            atomicReference2.set(ttaVar2);
            int i5 = svb.B8;
            qwb.W(ttaVar2, i5, nvbVar);
            ttaVar2.setTag(Integer.valueOf(i5));
            ttaVar2.setTextSizePx(ul.M(this.m0 ? 13.5f : 14.0f));
            ttaVar2.setGravity(3);
            if (tt1Var2 != null) {
                ttaVar2.l(tt1Var2.getText(), false);
            } else if (aoVar != null) {
                ttaVar2.l(aoVar.getText(), false);
            }
            ttaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).withEndAction(new q92(this, (byte) 1)).start();
            addView(ttaVar2);
            setClipChildren(false);
        }
        tta ttaVar3 = (tta) atomicReference.get();
        if (ttaVar3 != null) {
            ttaVar3.measure(er8.f((u92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        z51 z51Var = this.i0;
        q92 q92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            z51Var.c(true);
            ul.r(q92Var);
            ul.f3(q92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            z51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            ul.r(q92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        uc0 uc0Var = this.J;
        uc0Var.p(chat);
        u92 u92Var = this.e;
        if (u92Var != null) {
            u92Var.g(chat, uc0Var);
            u92Var.setRoundRadius(ul.M(se2.c0(chat) ? (chat == null || !qh7.s1(uic.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
        }
    }

    public void setCommunityItemVisible(boolean z) {
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setVisibility((!z || this.f) ? 8 : 0);
        }
    }

    public void setLeftPadding(int i) {
        this.M = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.L = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.c0 = num;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.i0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.N = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.a0 == null) {
            tt1 tt1Var = this.r;
            if (tt1Var != null) {
                tt1Var.k(charSequence);
            } else {
                ao aoVar = this.s;
                if (aoVar != null) {
                    aoVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // kvb
    public final void updateColors() {
        s9b s9bVar = this.O;
        nvb nvbVar = this.e0;
        if (s9bVar != null) {
            s9bVar.b(svb.w0(svb.pa, nvbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int w0 = svb.w0(svb.oi, nvbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || w0 != this.y0) {
                this.y0 = w0;
                porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        hm hmVar = this.h0;
        if (hmVar != null) {
            hmVar.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
        }
        hm hmVar2 = this.g0;
        if (hmVar2 != null) {
            hmVar2.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int w02 = svb.w0(svb.oi, nvbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || w02 != this.y0) {
                this.y0 = w02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int w03 = svb.w0(svb.pi, nvbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || w03 != this.z0) {
                this.z0 = w03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        tt1 tt1Var = this.h;
        if (tt1Var != null) {
            try {
                if (tt1Var.getRightDrawable2() instanceof a1a) {
                    a1a a1aVar = (a1a) tt1Var.getRightDrawable2();
                    a1aVar.b(svb.w0(a1aVar.f == 2 ? svb.p7 : svb.B8, nvbVar));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
