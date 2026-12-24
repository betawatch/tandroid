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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class z92 extends FrameLayout implements nb4, tw7, h0c {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final t5c G;
    public final zv1 H;
    public final wdb[] I;
    public final ad0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public wdb O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final mn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final cua d0;
    public final v92 e;
    public final k0c e0;
    public final boolean f;
    public boolean f0;
    public final om g0;
    public final nt1 h;
    public final om h0;
    public final b61 i0;
    public final r92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final nt1 r;
    public String r0;
    public final jo s;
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
    
        if (r0.w4 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00f6, code lost:
    
        if (r3.w4 != false) goto L41;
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
    public z92(Context context, e eVar, boolean z, k0c k0cVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        wdb[] wdbVarArr;
        int i4;
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        wdb[] wdbVarArr2 = new wdb[6];
        this.I = wdbVarArr2;
        this.J = new ad0((k0c) null);
        this.K = znc.t0;
        this.L = true;
        this.M = bm.M(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new b61(this);
        this.j0 = new r92(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = k0cVar;
        boolean z3 = eVar instanceof zv1;
        if (z3) {
            this.H = (zv1) eVar;
        }
        zv1 zv1Var = this.H;
        boolean z4 = zv1Var != null && ((i4 = zv1Var.h4) == 0 || i4 == 8) && !moc.B(zv1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        v92 v92Var = new v92(this, context, eVar, z4, k0cVar);
        this.e = v92Var;
        if (z3 || (eVar instanceof scc)) {
            zv1 zv1Var2 = this.H;
            if (zv1Var2 == null || ((i = zv1Var2.h4) != 5 && i != 9 && i != 6 && i != 8 && !moc.w(zv1Var2.f))) {
                this.d0 = new cua(eVar);
            }
            zv1 zv1Var3 = this.H;
            if (zv1Var3 != null) {
                if (zv1Var3.i8()) {
                    zv1 zv1Var4 = this.H;
                    if (zv1Var4.n4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        v92Var.setVisibility(8);
                    }
                }
                int i5 = this.H.h4;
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
        v92Var.setContentDescription(wi6.M0(2131754793, null));
        v92Var.setRoundRadius(bm.M(21.0f));
        addView(v92Var);
        if (z4) {
            zv1 zv1Var5 = this.H;
            TLRPC.Chat chat2 = zv1Var5 != null ? zv1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                cdf.b(v92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            v92Var.setOnClickListener(new View.OnClickListener(this) { // from class: t92
                public final /* synthetic */ z92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    z92 z92Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!z92Var.d()) {
                                z92Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            z92Var.e(false, false);
                            break;
                    }
                }
            });
        }
        nt1 nt1Var = new nt1(context, atomicReference);
        this.h = nt1Var;
        nt1Var.setEllipsizeByGradient(true);
        r1c.W(nt1Var, p0c.u8, k0cVar);
        nt1Var.setTextSize(18);
        nt1Var.setGravity(3);
        nt1Var.setTypeface(bm.o());
        nt1Var.setLeftDrawableTopPadding(-bm.M(1.3f));
        nt1Var.setCanHideRightDrawable(false);
        nt1Var.setRightDrawableOutside(true);
        nt1Var.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
        addView(nt1Var);
        if (o()) {
            jo joVar = new jo(context, true, true, true);
            this.s = joVar;
            joVar.b(0.3f, 320L, a73Var);
            joVar.setEllipsizeByGradient(true);
            int i6 = p0c.v8;
            r1c.U(joVar, i6, k0cVar);
            joVar.setTag(Integer.valueOf(i6));
            joVar.setTextSize(bm.M(14.0f));
            joVar.setGravity(3);
            joVar.setPadding(0, 0, bm.M(10.0f), 0);
            joVar.setTranslationY(-bm.M(1.0f));
            addView(joVar);
        } else {
            nt1 nt1Var2 = new nt1(context, atomicReference2);
            this.r = nt1Var2;
            nt1Var2.setEllipsizeByGradient(true);
            int i7 = p0c.v8;
            r1c.W(nt1Var2, i7, k0cVar);
            nt1Var2.setTag(Integer.valueOf(i7));
            nt1Var2.setTextSize(14);
            nt1Var2.setGravity(3);
            nt1Var2.setPadding(0, 0, bm.M(10.0f), 0);
            addView(nt1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new cm0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            t5c t5cVar = new t5c(context, k0cVar);
            this.G = t5cVar;
            imageView2.setImageDrawable(t5cVar);
            t5cVar.k = true;
            t5cVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new cd1((Object) this, (Object) k0cVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(wi6.M0(2131745093, null));
            } else {
                imageView2.setContentDescription(wi6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            r1c.s(imageView3, p0c.m8, k0cVar, PorterDuff.Mode.SRC_IN);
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
        zv1 zv1Var6 = this.H;
        if (zv1Var6 != null && ((i2 = zv1Var6.h4) == 0 || i2 == 8 || i2 == 3)) {
            if (zv1Var6.i8()) {
                zv1 zv1Var7 = this.H;
                if (!zv1Var7.y4) {
                }
            }
            if (!moc.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: t92
                    public final /* synthetic */ z92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        z92 z92Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z92Var.d()) {
                                    z92Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                z92Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                wdbVarArr2[0] = new wkc(r7);
                wdbVarArr2[r7] = new rj2(r7);
                wdbVarArr2[2] = new dja(r7);
                wdbVarArr2[3] = new cr8(k0cVar, false);
                wdbVarArr2[4] = new yx9(r7);
                wdbVarArr2[5] = new rj2();
                i3 = 0;
                while (true) {
                    wdbVarArr = this.I;
                    if (i3 < wdbVarArr.length) {
                        break;
                    }
                    wdbVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            wdbVarArr2[0] = new wkc(r7);
            wdbVarArr2[r7] = new rj2(r7);
            wdbVarArr2[2] = new dja(r7);
            wdbVarArr2[3] = new cr8(k0cVar, false);
            wdbVarArr2[4] = new yx9(r7);
            wdbVarArr2[5] = new rj2();
            i3 = 0;
            while (true) {
                wdbVarArr = this.I;
                if (i3 < wdbVarArr.length) {
                }
                wdbVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new om(bm.M(24.0f), this.h);
        this.h0 = new om(bm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        zv1 zv1Var = this.H;
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            int i = 0;
            wdb[] wdbVarArr = this.I;
            if (!z) {
                this.O = null;
                nt1Var.setLeftDrawable((Drawable) null);
                nt1Var.g(null, null);
                while (i < wdbVarArr.length) {
                    wdb wdbVar = wdbVarArr[i];
                    if (wdbVar != null) {
                        wdbVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = pk7.u1(this.K).F1(zv1Var.a(), zv1Var.t4).intValue();
                wdb wdbVar2 = wdbVarArr[intValue];
                if (wdbVar2 != null) {
                    k0c k0cVar = this.e0;
                    if (intValue == 5) {
                        nt1Var.g(wdbVar2, "**oo**");
                        wdbVarArr[intValue].b(p0c.u0(p0c.ja, k0cVar));
                        nt1Var.setLeftDrawable((Drawable) null);
                    } else {
                        nt1Var.g(null, null);
                        wdbVarArr[intValue].b(p0c.u0(p0c.ja, k0cVar));
                        nt1Var.setLeftDrawable(wdbVarArr[intValue]);
                    }
                    this.O = wdbVarArr[intValue];
                    while (i < wdbVarArr.length) {
                        wdb wdbVar3 = wdbVarArr[i];
                        if (wdbVar3 != null) {
                            if (i == intValue) {
                                wdbVar3.d();
                            } else {
                                wdbVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            TLRPC.User i = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            if (zv1Var.h4 == 3) {
                long d7 = zv1Var.d7();
                if (d7 >= 0) {
                    user = zv1Var.getMessagesController().Z1(Long.valueOf(d7));
                    chat = null;
                } else {
                    chat = zv1Var.getMessagesController().M0(Long.valueOf(-d7));
                    user = null;
                }
            } else {
                user = i;
            }
            ad0 ad0Var = this.J;
            v92 v92Var = this.e;
            if (user == null) {
                if (!bf2.p0(chat)) {
                    if (chat != null) {
                        ad0Var.p = 1.0f;
                        ad0Var.p(chat);
                        if (v92Var != null) {
                            v92Var.setAnimatedEmojiDrawable(null);
                            v92Var.g(chat, ad0Var);
                            if (chat.forum) {
                                M = bm.M(pk7.u1(znc.t0).Q1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = bm.M(21.0f);
                            }
                            v92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = zv1Var.c();
                int i2 = this.K;
                if (!bf2.A(i2, chat, 24) || c == 0) {
                    v92Var.setAnimatedEmojiDrawable(null);
                    ps4.n(i2, chat, ad0Var, v92Var);
                } else if (c > 0) {
                    TLRPC.User Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(c));
                    ad0Var.q(Z1);
                    v92Var.setAnimatedEmojiDrawable(null);
                    v92Var.g(Z1, ad0Var);
                } else {
                    TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(-c));
                    ad0Var.p(M0);
                    v92Var.setAnimatedEmojiDrawable(null);
                    v92Var.g(M0, ad0Var);
                }
                v92Var.setRoundRadius(bm.M(21.0f));
                return;
            }
            ad0Var.q(user);
            if (moc.B(user)) {
                ad0Var.p = 0.8f;
                ad0Var.f(12);
                if (v92Var != null) {
                    v92Var.setAnimatedEmojiDrawable(null);
                    v92Var.n(null, null, ad0Var, user);
                    return;
                }
                return;
            }
            if (moc.u(user)) {
                ad0Var.p = 0.8f;
                ad0Var.f(21);
                if (v92Var != null) {
                    v92Var.setAnimatedEmojiDrawable(null);
                    v92Var.n(null, null, ad0Var, user);
                    return;
                }
                return;
            }
            if (moc.D(user) && zv1Var.h4 == 3) {
                ad0Var.p = 0.8f;
                ad0Var.f(22);
                if (v92Var != null) {
                    v92Var.setAnimatedEmojiDrawable(null);
                    v92Var.n(null, null, ad0Var, user);
                    return;
                }
                return;
            }
            if (!moc.D(user)) {
                ad0Var.p = 1.0f;
                if (v92Var != null) {
                    v92Var.setAnimatedEmojiDrawable(null);
                    v92Var.a.T(user, ad0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            ad0Var.p = 0.8f;
            ad0Var.f(1);
            if (v92Var != null) {
                v92Var.setAnimatedEmojiDrawable(null);
                v92Var.n(null, null, ad0Var, user);
            }
        }
    }

    public final om c(long j) {
        if (j == 0) {
            return null;
        }
        om omVar = this.h0;
        omVar.j(j, false);
        omVar.k(Integer.valueOf(p0c.u0(p0c.ii, this.e0)));
        int M = bm.M(1.0f);
        omVar.J = 0;
        omVar.K = M;
        return omVar;
    }

    public boolean d() {
        return false;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != xw7.q4) {
            if (i == xw7.m3) {
                n(true);
            }
        } else {
            nt1 nt1Var = this.h;
            if (nt1Var != null) {
                nt1Var.invalidate();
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
                RectF rectF = bm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - bm.O(0.33f), imageView.getScaleX() * bm.O(12.0f), p0c.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * bm.O(7.66f), p0c.ym);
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
        zv1 zv1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        fu5 z4;
        long j;
        w02 w02Var;
        Drawable s;
        TLRPC.User Z1;
        v92 v92Var = this.e;
        if (z) {
            if (!bm.S1()) {
                Point point = bm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            zv1Var = this.H;
            TLRPC.User i = zv1Var.i();
            chat = zv1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = zv1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (zv1Var.i7() != 0 && (Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.i7()))) != null) {
                    chat = null;
                    i = Z1;
                }
            }
            imageReceiver = v92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = fu5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof fn)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!zv1Var.w4) {
                if (chat != null) {
                    zv1Var.presentFragment(ProfileActivity.d3(-chat.id), z2);
                    return;
                }
                return;
            }
            cua cuaVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (zv1Var.h4 == 3) {
                        bundle.putLong("topic_id", zv1Var.d7());
                    } else if (zv1Var.y4) {
                        bundle.putLong("topic_id", zv1Var.n4.i1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, cuaVar);
                    if (!z5) {
                        profileActivity.E3(zv1Var.u8);
                    }
                    profileActivity.L3(z6 ? 2 : 1);
                    zv1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (moc.D(i)) {
                    e eVar = cuaVar.x;
                    int[] iArr = cuaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!cuaVar.f && (eVar == null || cuaVar.r != eVar.getUserConfig().e() || cuaVar.s != 0 || !eVar.getMessagesController().H1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", zv1Var.a());
                    if (zv1Var.h4 == 3) {
                        bundle2.putLong("topic_id", zv1Var.d7());
                    }
                    bu6 bu6Var = new bu6(bundle2, cuaVar);
                    bu6Var.c = zv1Var.u8;
                    zv1Var.presentFragment(bu6Var, z2);
                    return;
                }
                if (zv1Var.h4 != 0 || z5 || moc.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    vs0 f0 = vs0.f0(zv1Var.getCurrentAccount(), i.id);
                    if (f0 != null) {
                        zv1Var.presentFragment(f0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (zv1Var.h4 == 3) {
                    long d7 = zv1Var.d7();
                    bundle2.putBoolean("saved", true);
                    if (d7 >= j) {
                        bundle2.putLong("user_id", d7);
                    } else {
                        bundle2.putLong("chat_id", -d7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", zv1Var.a());
                    }
                }
                if (moc.w(i)) {
                    bundle2.putLong("topic_id", zv1Var.c());
                }
                m7 m7Var = zv1Var.a2;
                bundle2.putBoolean("reportSpam", (m7Var == null || (w02Var = zv1Var.c1) == null || !w02Var.e(m7Var) || zv1Var.d2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", p0c.u0(p0c.m8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, cuaVar);
                if (!z5) {
                    profileActivity2.M3(zv1Var.v8, zv1Var.w8, zv1Var.x8);
                }
                profileActivity2.L3(z7 ? 2 : 1);
                zv1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        zv1Var = this.H;
        TLRPC.User i3 = zv1Var.i();
        chat = zv1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = zv1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = v92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = fu5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!zv1Var.w4) {
        }
    }

    public final void g(int i, boolean z) {
        t5c t5cVar = this.G;
        if (t5cVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                mn0 mn0Var = this.a;
                if (z2) {
                    mn0Var.a(false, z);
                } else {
                    mn0Var.a(true, z);
                    t5cVar.b(i);
                }
            }
        }
    }

    public mf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public cua getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        nt1 nt1Var = this.r;
        return nt1Var != null ? nt1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            return nt1Var;
        }
        jo joVar = this.s;
        if (joVar != null) {
            return joVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public xxa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        nt1 nt1Var = this.h;
        float max = nt1Var != null ? Math.max(0.0f, nt1Var.getExactWidthIncludeDrawables()) : 0.0f;
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            max = Math.max(max, nt1Var2.getExactWidthIncludeDrawables());
        }
        v92 v92Var = this.e;
        return (int) (max + ((v92Var == null || v92Var.getVisibility() != 0) ? bm.M(34.0f) : bm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = sy3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof s4a) || ((s4a) this.h.getRightDrawable2()).f != i) {
                s4a s4aVar = new s4a(i);
                s4aVar.b(p0c.u0(i == 2 ? p0c.j7 : p0c.v8, this.e0));
                this.h.j(s4aVar);
                this.r0 = wi6.M0(i == 2 ? 2131744827 : 2131745452, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = p0c.ii;
            k0c k0cVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.x(this, mutate, i2, k0cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            r1c.x(this, mutate2, p0c.ji, this.e0, mode);
            this.h.j(new jp2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = wi6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof s4a) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || qi3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof pm) && (((pm) this.h.getRightDrawable()).a instanceof qm)) {
                ((qm) ((pm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (qi3.f(emojiStatus) != 0) {
                this.g0.j(qi3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                r1c.x(this, mutate3, p0c.ii, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(p0c.u0(p0c.ii, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = wi6.M0(2131754797, null);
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
        nt1 nt1Var = this.h;
        r1c.q(nt1Var);
        nt1 nt1Var2 = this.r;
        r1c.q(nt1Var2);
        nt1Var.setTextColor(i);
        nt1Var2.setTextColor(i2);
        nt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        nt1 nt1Var = this.h;
        nt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = wi6.M0(2131747494, null);
            } else {
                this.r0 = null;
            }
            nt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        ad0 ad0Var = this.J;
        ad0Var.q(user);
        boolean B = moc.B(user);
        v92 v92Var = this.e;
        if (B) {
            ad0Var.f(12);
            ad0Var.p = 0.8f;
            if (v92Var != null) {
                v92Var.n(null, null, ad0Var, user);
                return;
            }
            return;
        }
        if (moc.u(user)) {
            ad0Var.f(21);
            ad0Var.p = 0.8f;
            if (v92Var != null) {
                v92Var.n(null, null, ad0Var, user);
                return;
            }
            return;
        }
        if (!moc.D(user) || z) {
            ad0Var.p = 1.0f;
            if (v92Var != null) {
                v92Var.g(user, ad0Var);
                return;
            }
            return;
        }
        ad0Var.f(1);
        ad0Var.p = 0.8f;
        if (v92Var != null) {
            v92Var.n(null, null, ad0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? wi6.M0(2131742685, null) : i == 1 ? wi6.M0(2131751765, null) : i == 5 ? wi6.M0(2131743287, null) : i == 4 ? wi6.M0(2131751763, null) : null;
        k0c k0cVar = this.e0;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (nt1Var != null) {
                    nt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        nt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            r1c.W(nt1Var, i2, k0cVar);
                            nt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (joVar != null) {
                    joVar.c(charSequence, !wi6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        joVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            r1c.U(joVar, i3, k0cVar);
                            joVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (nt1Var != null) {
            if (this.a0 == null) {
                this.a0 = nt1Var.getText();
            }
            nt1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                nt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = p0c.v8;
                r1c.W(nt1Var, i4, k0cVar);
                nt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (joVar != null) {
            if (this.a0 == null) {
                this.a0 = joVar.getText();
            }
            joVar.c(M0, !wi6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                joVar.setTextColor(num4.intValue());
            } else {
                int i5 = p0c.v8;
                r1c.U(joVar, i5, k0cVar);
                joVar.setTag(Integer.valueOf(i5));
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
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = zv1Var.u8;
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
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (Z1 != null && (userStatus = Z1.status) != null && ((userStatus.expires > currentTime || Z1.id == znc.h(i).e()) && Z1.status.expires > 10000)) {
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
        ArrayList m;
        int i6;
        k0c k0cVar = this.e0;
        boolean[] zArr = this.S;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        nt1 nt1Var2 = this.h;
        int i7 = this.K;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            if (zv1Var.h4 == 6) {
                String str = zv1Var.f4.link;
                x51[] x51VarArr = x51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            boolean z4 = moc.D(i8) && zv1Var.h4 == 0 && zv1Var.getMessagesController().H1().c() >= 3 && (this.v0 || pk7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((moc.D(i8) && !z4) || moc.B(i8) || ((i8 != null && i8.id == 489000) || ((i = zv1Var.h4) != 0 && i != 8))) && zv1Var.h4 != 3) {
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
                    pk7.e1().edit().putInt("savedmsgschatshint", pk7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence E1 = pk7.u1(i7).E1(zv1Var.a(), zv1Var.t4, false);
            CharSequence charSequence = "";
            if (E1 != null) {
                E1 = TextUtils.replace(E1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (E1 != null && E1.length() != 0 && (!bf2.T(chat) || chat.megagroup)) {
                if (zv1Var.i8() && nt1Var2.getTag() != null) {
                    nt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nt1Var2, (Property<nt1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new y92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        nt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer F1 = pk7.u1(i7).F1(zv1Var.a(), zv1Var.t4);
                charSequence = (F1 == null || F1.intValue() != 5) ? E1 : sy3.m(E1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (zv1Var.i8() && !zv1Var.y4) {
                    if (nt1Var2.getTag() == null) {
                        nt1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            nt1Var2.setTranslationY(bm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(nt1Var2, (Property<nt1, Float>) property2, bm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new y92(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = zv1Var.h4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        h4a H1 = zv1Var.getMessagesController().H1();
                        long d7 = zv1Var.d7();
                        ArrayList arrayList = H1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            g4a g4aVar = (g4a) arrayList.get(i10);
                            if (g4aVar.a == d7) {
                                i5 = g4aVar.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = wi6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (zv1Var.y4 && chat != null) {
                            TLRPC.TL_forumTopic g = pk7.u1(i7).j4.g(chat.id, zv1Var.c());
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
                                G = wi6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = wi6.a0(null, null, 2131743489, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = zv1Var.u8;
                            int i11 = this.V;
                            if (bf2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? wi6.M0(2131748448, null).toLowerCase() : chat.has_geo ? wi6.M0(2131748311, null).toLowerCase() : bf2.t0(chat) ? wi6.M0(2131748307, null).toLowerCase() : wi6.M0(2131748310, null).toLowerCase() : bf2.t0(chat) ? wi6.M0(2131752279, null).toLowerCase() : wi6.M0(2131752290, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? ho4.x(wi6.G(i2, "Members", new Object[0]), ", ", wi6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : wi6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E12 = bm.E1();
                                    int i12 = chatFull.participants_count;
                                    if (E12) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = wi6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? wi6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : wi6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (bf2.k0(chat)) {
                                G = wi6.M0(2131742203, null);
                            } else if (bf2.l0(chat)) {
                                G = wi6.M0(2131742209, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? wi6.G(i13, "Members", new Object[0]) : ho4.x(wi6.G(i13, "Members", new Object[0]), ", ", wi6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User Z1 = pk7.u1(i7).Z1(Long.valueOf(i8.id));
                                if (Z1 != null) {
                                    i8 = Z1;
                                }
                                if (!moc.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == znc.h(i7).e()) {
                                            charSequence = z5 ? bm.H2(wi6.M0(2131745482, null), false) : wi6.M0(2131752145, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = wi6.M0(2131745145, null);
                                            } else if (pk7.L2(i8)) {
                                                charSequence = wi6.M0(2131743802, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? wi6.H(',', "BotUsers", i14) : moc.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = wi6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (zv1Var.j4) {
                    charSequence = wi6.M0(2131752175, null);
                    z3 = false;
                } else {
                    if (zv1Var.c() == 0) {
                        sbc sbcVar = zv1Var.getMessagesController().j4;
                        long j3 = -zv1Var.a();
                        int size = (!sbcVar.f(j3) || (m = sbcVar.m(j3)) == null) ? 0 : m.size();
                        G = size > 0 ? wi6.H(',', "Chats", size) : wi6.M0(2131752175, null);
                    } else {
                        TLRPC.TL_forumTopic g2 = pk7.u1(i7).j4.g(chat.id, zv1Var.c());
                        int i15 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i15 > 0 ? wi6.G(i15, "messages", Integer.valueOf(i15)) : wi6.a0(null, null, 2131743489, ps4.i(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? p0c.ja : p0c.v8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (nt1Var != null) {
                nt1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    r1c.W(nt1Var, this.b0, k0cVar);
                    nt1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    nt1Var.setTextColor(num.intValue());
                }
            } else {
                joVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    r1c.U(joVar, this.b0, k0cVar);
                    joVar.setTag(Integer.valueOf(this.b0));
                } else {
                    joVar.setTextColor(num2.intValue());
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
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            xw7.f(i).b(this, xw7.V1);
            xw7.e().b(this, xw7.q4);
            if (zv1Var.h4 == 3) {
                xw7.f(i).b(this, xw7.m3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            xw7.f(i).n(this, xw7.V1);
            xw7.e().n(this, xw7.q4);
            if (zv1Var.h4 == 3) {
                xw7.f(i).n(this, xw7.m3);
            }
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.b();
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
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            sb.append(nt1Var.getText());
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                sb.append(joVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, wi6.M0(2131747379, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        v92 v92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - v92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? bm.m : 0);
        int M = bm.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        v92Var.layout(i5, i6, v92Var.getMeasuredWidth() + i5, v92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = v92Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + bm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        xxa xxaVar = (xxa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        nt1 nt1Var = this.h;
        if (visibility2 != 8) {
            nt1Var.layout(M2, (bm.M(1.66f) + measuredHeight) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + M2, nt1Var.getPaddingBottom() + ((bm.M(1.66f) + (nt1Var.getTextHeight() + measuredHeight)) - nt1Var.getPaddingTop()));
            if (xxaVar != null) {
                xxaVar.layout(M2, bm.M(1.66f) + measuredHeight, xxaVar.getMeasuredWidth() + M2, bm.M(1.66f) + xxaVar.getTextHeight() + measuredHeight);
            }
        } else {
            nt1Var.layout(M2, (bm.M(11.0f) + measuredHeight) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + M2, nt1Var.getPaddingBottom() + ((bm.M(11.0f) + (nt1Var.getTextHeight() + measuredHeight)) - nt1Var.getPaddingTop()));
            if (xxaVar != null) {
                xxaVar.layout(M2, bm.M(10.0f) + measuredHeight, xxaVar.getMeasuredWidth() + M2, bm.M(10.0f) + xxaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(bm.M(29.0f) + this.M, bm.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + bm.M(29.0f) + this.M, imageView.getMeasuredHeight() + bm.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(bm.M(19.333f) + this.M, measuredHeight - bm.M(8.0f), imageView2.getMeasuredWidth() + bm.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - bm.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView3.getMeasuredHeight() + bm.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView4.getMeasuredHeight() + bm.M(24.0f) + measuredHeight);
        }
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.layout(M2, M, nt1Var2.getMeasuredWidth() + M2, nt1Var2.getTextHeight() + M);
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                joVar.layout(M2, M, joVar.getMeasuredWidth() + M2, joVar.getTextHeight() + M);
            }
        }
        xxa xxaVar2 = (xxa) this.w.get();
        if (xxaVar2 != null) {
            xxaVar2.layout(M2, M, xxaVar2.getMeasuredWidth() + M2, xxaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        v92 v92Var = this.e;
        int M = size - bm.M((v92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        v92Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_31);
        nt1 nt1Var = this.h;
        nt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        jo joVar = this.s;
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        } else if (joVar != null) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (xxa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            xxa xxaVar = new xxa(getContext());
            atomicReference.set(xxaVar);
            int i4 = p0c.u8;
            k0c k0cVar = this.e0;
            r1c.W(xxaVar, i4, k0cVar);
            xxaVar.setTextSizePx(bm.M(this.m0 ? 17.5f : 18.0f));
            xxaVar.setGravity(3);
            xxaVar.setTypeface(bm.o());
            xxaVar.setLeftDrawableTopPadding(-bm.M(1.3f));
            xxaVar.i(nt1Var.getRightDrawable());
            xxaVar.j(nt1Var.getRightDrawable2());
            xxaVar.setRightDrawableOutside(nt1Var.getRightDrawableOutside());
            xxaVar.setLeftDrawable(nt1Var.getLeftDrawable());
            xxaVar.l(nt1Var.getText(), false);
            ViewPropertyAnimator duration = xxaVar.animate().alpha(0.0f).setDuration(350L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).withEndAction(new r92(this, (byte) 0)).start();
            addView(xxaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (xxa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            xxa xxaVar2 = new xxa(getContext());
            atomicReference2.set(xxaVar2);
            int i5 = p0c.v8;
            r1c.W(xxaVar2, i5, k0cVar);
            xxaVar2.setTag(Integer.valueOf(i5));
            xxaVar2.setTextSizePx(bm.M(this.m0 ? 13.5f : 14.0f));
            xxaVar2.setGravity(3);
            if (nt1Var2 != null) {
                xxaVar2.l(nt1Var2.getText(), false);
            } else if (joVar != null) {
                xxaVar2.l(joVar.getText(), false);
            }
            xxaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).withEndAction(new r92(this, (byte) 1)).start();
            addView(xxaVar2);
            setClipChildren(false);
        }
        xxa xxaVar3 = (xxa) atomicReference.get();
        if (xxaVar3 != null) {
            xxaVar3.measure(vu8.g((v92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        b61 b61Var = this.i0;
        r92 r92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            b61Var.c(true);
            bm.r(r92Var);
            bm.h3(r92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            b61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            bm.r(r92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        ad0 ad0Var = this.J;
        ad0Var.p(chat);
        v92 v92Var = this.e;
        if (v92Var != null) {
            v92Var.g(chat, ad0Var);
            v92Var.setRoundRadius(bm.M(bf2.c0(chat) ? (chat == null || !pk7.u1(znc.t0).Q1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            nt1 nt1Var = this.r;
            if (nt1Var != null) {
                nt1Var.k(charSequence);
            } else {
                jo joVar = this.s;
                if (joVar != null) {
                    joVar.setText(charSequence);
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

    @Override // h0c
    public final void updateColors() {
        wdb wdbVar = this.O;
        k0c k0cVar = this.e0;
        if (wdbVar != null) {
            wdbVar.b(p0c.u0(p0c.ja, k0cVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int u0 = p0c.u0(p0c.ii, k0cVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || u0 != this.y0) {
                this.y0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        om omVar = this.h0;
        if (omVar != null) {
            omVar.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
        }
        om omVar2 = this.g0;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int u02 = p0c.u0(p0c.ii, k0cVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || u02 != this.y0) {
                this.y0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int u03 = p0c.u0(p0c.ji, k0cVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || u03 != this.z0) {
                this.z0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        nt1 nt1Var = this.h;
        if (nt1Var != null) {
            try {
                if (nt1Var.getRightDrawable2() instanceof s4a) {
                    s4a s4aVar = (s4a) nt1Var.getRightDrawable2();
                    s4aVar.b(p0c.u0(s4aVar.f == 2 ? p0c.j7 : p0c.v8, k0cVar));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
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

    public void f() {
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
