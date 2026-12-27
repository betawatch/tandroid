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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vb2 extends FrameLayout implements zf4, m28, ypd {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final ivd J;
    public final qx1 K;
    public final mkb[] L;
    public final je0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public mkb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final bp0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final rb2 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final l0b g0;
    public final cv1 h;
    public final bqd h0;
    public boolean i0;
    public final nn j0;
    public final nn k0;
    public final o71 l0;
    public final nb2 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final cv1 r;
    public boolean r0;
    public final ip s;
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
    public vb2(Context context, e eVar, boolean z, bqd bqdVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        mkb[] mkbVarArr;
        int i4;
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        mkb[] mkbVarArr2 = new mkb[6];
        this.L = mkbVarArr2;
        this.M = new je0((bqd) null);
        this.N = aee.w0;
        this.O = true;
        this.P = an.M(8.0f);
        this.Q = 0;
        this.S = -1;
        this.T = -1;
        this.V = new boolean[1];
        this.W = new boolean[1];
        this.b0 = -1;
        this.e0 = -1;
        this.i0 = false;
        this.l0 = new o71(this);
        this.m0 = new nb2(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = bqdVar;
        boolean z3 = eVar instanceof qx1;
        if (z3) {
            this.K = (qx1) eVar;
        }
        qx1 qx1Var = this.K;
        boolean z4 = qx1Var != null && ((i4 = qx1Var.k4) == 0 || i4 == 8) && !nee.B(qx1Var.j()) && (this.K.j() == null || this.K.j().id != 489000);
        rb2 rb2Var = new rb2(this, context, eVar, z4, bqdVar);
        this.e = rb2Var;
        if (z3 || (eVar instanceof h2e)) {
            qx1 qx1Var2 = this.K;
            if (qx1Var2 == null || ((i = qx1Var2.k4) != 5 && i != 9 && i != 6 && i != 8 && !nee.w(qx1Var2.f))) {
                this.g0 = new l0b(eVar);
            }
            qx1 qx1Var3 = this.K;
            if (qx1Var3 != null) {
                if (qx1Var3.u8()) {
                    qx1 qx1Var4 = this.K;
                    if (qx1Var4.q4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        rb2Var.setVisibility(8);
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
        rb2Var.setContentDescription(oo6.M0(2131754793, null));
        rb2Var.setRoundRadius(an.M(21.0f));
        addView(rb2Var);
        if (z4) {
            qx1 qx1Var5 = this.K;
            TLRPC.Chat chat2 = qx1Var5 != null ? qx1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                y4h.b(rb2Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            rb2Var.setOnClickListener(new View.OnClickListener(this) { // from class: pb2
                public final /* synthetic */ vb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    vb2 vb2Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!vb2Var.d()) {
                                vb2Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            vb2Var.e(false, false);
                            break;
                    }
                }
            });
        }
        cv1 cv1Var = new cv1(context, atomicReference);
        this.h = cv1Var;
        cv1Var.setEllipsizeByGradient(true);
        hrd.W(cv1Var, fqd.u8, bqdVar);
        cv1Var.setTextSize(18);
        cv1Var.setGravity(3);
        cv1Var.setTypeface(an.o());
        cv1Var.setLeftDrawableTopPadding(-an.M(1.3f));
        cv1Var.setCanHideRightDrawable(false);
        cv1Var.setRightDrawableOutside(true);
        cv1Var.setPadding(0, an.M(6.0f), 0, an.M(12.0f));
        addView(cv1Var);
        if (o()) {
            ip ipVar = new ip(context, true, true, true);
            this.s = ipVar;
            ipVar.b(0.3f, 320L, c93Var);
            ipVar.setEllipsizeByGradient(true);
            int i6 = fqd.v8;
            hrd.U(ipVar, i6, bqdVar);
            ipVar.setTag(Integer.valueOf(i6));
            ipVar.setTextSize(an.M(14.0f));
            ipVar.setGravity(3);
            ipVar.setPadding(0, 0, an.M(10.0f), 0);
            ipVar.setTranslationY(-an.M(1.0f));
            addView(ipVar);
        } else {
            cv1 cv1Var2 = new cv1(context, atomicReference2);
            this.r = cv1Var2;
            cv1Var2.setEllipsizeByGradient(true);
            int i7 = fqd.v8;
            hrd.W(cv1Var2, i7, bqdVar);
            cv1Var2.setTag(Integer.valueOf(i7));
            cv1Var2.setTextSize(14);
            cv1Var2.setGravity(3);
            cv1Var2.setPadding(0, 0, an.M(10.0f), 0);
            addView(cv1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new qn0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            ivd ivdVar = new ivd(context, bqdVar);
            this.J = ivdVar;
            imageView2.setImageDrawable(ivdVar);
            ivdVar.k = true;
            ivdVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new oe1((Object) this, (Object) bqdVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(oo6.M0(2131745065, null));
            } else {
                imageView2.setContentDescription(oo6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            hrd.s(imageView3, fqd.m8, bqdVar, PorterDuff.Mode.SRC_IN);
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
        qx1 qx1Var6 = this.K;
        if (qx1Var6 != null && ((i2 = qx1Var6.k4) == 0 || i2 == 8 || i2 == 3)) {
            if (qx1Var6.u8()) {
                qx1 qx1Var7 = this.K;
                if (!qx1Var7.B4) {
                }
            }
            if (!nee.B(this.K.j()) && (this.K.j() == null || this.K.j().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: pb2
                    public final /* synthetic */ vb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        vb2 vb2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!vb2Var.d()) {
                                    vb2Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                vb2Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.K.e;
                mkbVarArr2[0] = new xae(r7);
                mkbVarArr2[r7] = new nl2(r7);
                mkbVarArr2[2] = new lpa(r7);
                mkbVarArr2[3] = new lw8(bqdVar, false);
                mkbVarArr2[4] = new k3a(r7);
                mkbVarArr2[5] = new nl2();
                i3 = 0;
                while (true) {
                    mkbVarArr = this.L;
                    if (i3 < mkbVarArr.length) {
                        break;
                    }
                    mkbVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.K.e;
            mkbVarArr2[0] = new xae(r7);
            mkbVarArr2[r7] = new nl2(r7);
            mkbVarArr2[2] = new lpa(r7);
            mkbVarArr2[3] = new lw8(bqdVar, false);
            mkbVarArr2[4] = new k3a(r7);
            mkbVarArr2[5] = new nl2();
            i3 = 0;
            while (true) {
                mkbVarArr = this.L;
                if (i3 < mkbVarArr.length) {
                }
                mkbVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new nn(an.M(24.0f), this.h);
        this.k0 = new nn(an.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        qx1 qx1Var = this.K;
        cv1 cv1Var = this.r;
        if (cv1Var != null) {
            int i = 0;
            mkb[] mkbVarArr = this.L;
            if (!z) {
                this.R = null;
                cv1Var.setLeftDrawable((Drawable) null);
                cv1Var.g(null, null);
                while (i < mkbVarArr.length) {
                    mkb mkbVar = mkbVarArr[i];
                    if (mkbVar != null) {
                        mkbVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = wp7.w1(this.N).H1(qx1Var.a(), qx1Var.w4).intValue();
                mkb mkbVar2 = mkbVarArr[intValue];
                if (mkbVar2 != null) {
                    bqd bqdVar = this.h0;
                    if (intValue == 5) {
                        cv1Var.g(mkbVar2, "**oo**");
                        mkbVarArr[intValue].b(fqd.u0(fqd.ja, bqdVar));
                        cv1Var.setLeftDrawable((Drawable) null);
                    } else {
                        cv1Var.g(null, null);
                        mkbVarArr[intValue].b(fqd.u0(fqd.ja, bqdVar));
                        cv1Var.setLeftDrawable(mkbVarArr[intValue]);
                    }
                    this.R = mkbVarArr[intValue];
                    while (i < mkbVarArr.length) {
                        mkb mkbVar3 = mkbVarArr[i];
                        if (mkbVar3 != null) {
                            if (i == intValue) {
                                mkbVar3.d();
                            } else {
                                mkbVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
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
        TLRPC.User user;
        int M;
        qx1 qx1Var = this.K;
        if (qx1Var != null) {
            TLRPC.User j = qx1Var.j();
            TLRPC.Chat chat = qx1Var.e;
            if (qx1Var.k4 == 3) {
                long o7 = qx1Var.o7();
                if (o7 >= 0) {
                    user = qx1Var.getMessagesController().b2(Long.valueOf(o7));
                    chat = null;
                } else {
                    chat = qx1Var.getMessagesController().O0(Long.valueOf(-o7));
                    user = null;
                }
            } else {
                user = j;
            }
            je0 je0Var = this.M;
            rb2 rb2Var = this.e;
            if (user == null) {
                if (!xg2.p0(chat)) {
                    if (chat != null) {
                        je0Var.p = 1.0f;
                        je0Var.p(chat);
                        if (rb2Var != null) {
                            rb2Var.setAnimatedEmojiDrawable(null);
                            rb2Var.g(chat, je0Var);
                            if (chat.forum) {
                                M = an.M(wp7.w1(aee.w0).S1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = an.M(21.0f);
                            }
                            rb2Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = qx1Var.c();
                int i = this.N;
                if (!xg2.A(i, chat, 24) || c == 0) {
                    rb2Var.setAnimatedEmojiDrawable(null);
                    ix4.n(i, chat, je0Var, rb2Var);
                } else if (c > 0) {
                    TLRPC.User b2 = qx1Var.getMessagesController().b2(Long.valueOf(c));
                    je0Var.q(b2);
                    rb2Var.setAnimatedEmojiDrawable(null);
                    rb2Var.g(b2, je0Var);
                } else {
                    TLRPC.Chat O0 = qx1Var.getMessagesController().O0(Long.valueOf(-c));
                    je0Var.p(O0);
                    rb2Var.setAnimatedEmojiDrawable(null);
                    rb2Var.g(O0, je0Var);
                }
                rb2Var.setRoundRadius(an.M(21.0f));
                return;
            }
            je0Var.q(user);
            if (nee.B(user)) {
                je0Var.p = 0.8f;
                je0Var.f(12);
                if (rb2Var != null) {
                    rb2Var.setAnimatedEmojiDrawable(null);
                    rb2Var.m(null, null, je0Var, user);
                    return;
                }
                return;
            }
            if (nee.u(user)) {
                je0Var.p = 0.8f;
                je0Var.f(21);
                if (rb2Var != null) {
                    rb2Var.setAnimatedEmojiDrawable(null);
                    rb2Var.m(null, null, je0Var, user);
                    return;
                }
                return;
            }
            if (nee.D(user) && qx1Var.k4 == 3) {
                je0Var.p = 0.8f;
                je0Var.f(22);
                if (rb2Var != null) {
                    rb2Var.setAnimatedEmojiDrawable(null);
                    rb2Var.m(null, null, je0Var, user);
                    return;
                }
                return;
            }
            if (!nee.D(user)) {
                je0Var.p = 1.0f;
                if (rb2Var != null) {
                    rb2Var.setAnimatedEmojiDrawable(null);
                    rb2Var.a.U(user, je0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            je0Var.p = 0.8f;
            je0Var.f(1);
            if (rb2Var != null) {
                rb2Var.setAnimatedEmojiDrawable(null);
                rb2Var.m(null, null, je0Var, user);
            }
        }
    }

    public final nn c(long j) {
        if (j == 0) {
            return null;
        }
        nn nnVar = this.k0;
        nnVar.j(j, false);
        nnVar.k(Integer.valueOf(fqd.u0(fqd.ii, this.h0)));
        int M = an.M(1.0f);
        nnVar.M = 0;
        nnVar.N = M;
        return nnVar;
    }

    public boolean d() {
        return false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != q28.r4) {
            if (i == q28.m3) {
                n(true);
            }
        } else {
            cv1 cv1Var = this.h;
            if (cv1Var != null) {
                cv1Var.invalidate();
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
                RectF rectF = an.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-an.M(3.0f), -an.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - an.O(0.33f), imageView.getScaleX() * an.O(12.0f), fqd.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * an.O(7.66f), fqd.ym);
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
        qx1 qx1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        lz5 z4;
        long j;
        u22 u22Var;
        Drawable s;
        TLRPC.User b2;
        rb2 rb2Var = this.e;
        if (z) {
            if (!an.S1()) {
                Point point = an.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            qx1Var = this.K;
            TLRPC.User j2 = qx1Var.j();
            chat = qx1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = qx1Var.getMessagesController().O0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (qx1Var.t7() != 0 && (b2 = qx1Var.getMessagesController().b2(Long.valueOf(qx1Var.t7()))) != null) {
                    chat = null;
                    j2 = b2;
                }
            }
            imageReceiver = rb2Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = lz5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof fo)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!qx1Var.z4) {
                if (chat != null) {
                    qx1Var.presentFragment(ProfileActivity.m3(-chat.id), z2);
                    return;
                }
                return;
            }
            l0b l0bVar = this.g0;
            if (j2 == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (qx1Var.k4 == 3) {
                        bundle.putLong("topic_id", qx1Var.o7());
                    } else if (qx1Var.B4) {
                        bundle.putLong("topic_id", qx1Var.q4.i1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, l0bVar);
                    if (!z5) {
                        profileActivity.O3(qx1Var.y8);
                    }
                    profileActivity.V3(z6 ? 2 : 1);
                    qx1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (j2.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (nee.D(j2)) {
                    e eVar = l0bVar.x;
                    int[] iArr = l0bVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!l0bVar.f && (eVar == null || l0bVar.r != eVar.getUserConfig().e() || l0bVar.s != 0 || !eVar.getMessagesController().J1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", qx1Var.a());
                    if (qx1Var.k4 == 3) {
                        bundle2.putLong("topic_id", qx1Var.o7());
                    }
                    jz6 jz6Var = new jz6(bundle2, l0bVar);
                    jz6Var.c = qx1Var.y8;
                    qx1Var.presentFragment(jz6Var, z2);
                    return;
                }
                if (qx1Var.k4 != 0 || z5 || nee.w(j2)) {
                    j = 0;
                } else {
                    j = 0;
                    iu0 n0 = iu0.n0(qx1Var.getCurrentAccount(), j2.id);
                    if (n0 != null) {
                        qx1Var.presentFragment(n0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (qx1Var.k4 == 3) {
                    long o7 = qx1Var.o7();
                    bundle2.putBoolean("saved", true);
                    if (o7 >= j) {
                        bundle2.putLong("user_id", o7);
                    } else {
                        bundle2.putLong("chat_id", -o7);
                    }
                } else {
                    bundle2.putLong("user_id", j2.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", qx1Var.a());
                    }
                }
                if (nee.w(j2)) {
                    bundle2.putLong("topic_id", qx1Var.c());
                }
                m7 m7Var = qx1Var.d2;
                bundle2.putBoolean("reportSpam", (m7Var == null || (u22Var = qx1Var.f1) == null || !u22Var.d(m7Var) || qx1Var.g2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", fqd.u0(fqd.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, l0bVar);
                if (!z5) {
                    profileActivity2.W3(qx1Var.z8, qx1Var.A8, qx1Var.B8);
                }
                profileActivity2.V3(z7 ? 2 : 1);
                qx1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        qx1Var = this.K;
        TLRPC.User j22 = qx1Var.j();
        chat = qx1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = qx1Var.getMessagesController().O0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = rb2Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = lz5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!qx1Var.z4) {
        }
    }

    public final void g(int i, boolean z) {
        ivd ivdVar = this.J;
        if (ivdVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                bp0 bp0Var = this.a;
                if (z2) {
                    bp0Var.a(false, z);
                } else {
                    bp0Var.a(true, z);
                    ivdVar.b(i);
                }
            }
        }
    }

    public vg0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public l0b getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        cv1 cv1Var = this.r;
        return cv1Var != null ? cv1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        cv1 cv1Var = this.r;
        if (cv1Var != null) {
            return cv1Var;
        }
        ip ipVar = this.s;
        if (ipVar != null) {
            return ipVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public j4b getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        cv1 cv1Var = this.h;
        float max = cv1Var != null ? Math.max(0.0f, cv1Var.getExactWidthIncludeDrawables()) : 0.0f;
        cv1 cv1Var2 = this.r;
        if (cv1Var2 != null) {
            max = Math.max(max, cv1Var2.getExactWidthIncludeDrawables());
        }
        rb2 rb2Var = this.e;
        return (int) (max + ((rb2Var == null || rb2Var.getVisibility() != 0) ? an.M(34.0f) : an.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = o24.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof vaa) || ((vaa) this.h.getRightDrawable2()).f != i) {
                vaa vaaVar = new vaa(i);
                vaaVar.b(fqd.u0(i == 2 ? fqd.j7 : fqd.v8, this.h0));
                this.h.j(vaaVar);
                this.u0 = oo6.M0(i == 2 ? 2131744799 : 2131745424, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = fqd.ii;
            bqd bqdVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hrd.x(this, mutate, i2, bqdVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            hrd.x(this, mutate2, fqd.ji, this.h0, mode);
            this.h.j(new jr2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = oo6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof vaa) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || cm3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof on) && (((on) this.h.getRightDrawable()).a instanceof pn)) {
                ((pn) ((on) this.h.getRightDrawable()).a).o(this.h);
            }
            if (cm3.f(emojiStatus) != 0) {
                this.j0.j(cm3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                hrd.x(this, mutate3, fqd.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(fqd.u0(fqd.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = oo6.M0(2131754797, null);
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
        cv1 cv1Var = this.h;
        hrd.q(cv1Var);
        cv1 cv1Var2 = this.r;
        hrd.q(cv1Var2);
        cv1Var.setTextColor(i);
        cv1Var2.setTextColor(i2);
        cv1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        cv1 cv1Var = this.h;
        cv1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = oo6.M0(2131747466, null);
            } else {
                this.u0 = null;
            }
            cv1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        je0 je0Var = this.M;
        je0Var.q(user);
        boolean B = nee.B(user);
        rb2 rb2Var = this.e;
        if (B) {
            je0Var.f(12);
            je0Var.p = 0.8f;
            if (rb2Var != null) {
                rb2Var.m(null, null, je0Var, user);
                return;
            }
            return;
        }
        if (nee.u(user)) {
            je0Var.f(21);
            je0Var.p = 0.8f;
            if (rb2Var != null) {
                rb2Var.m(null, null, je0Var, user);
                return;
            }
            return;
        }
        if (!nee.D(user) || z) {
            je0Var.p = 1.0f;
            if (rb2Var != null) {
                rb2Var.g(user, je0Var);
                return;
            }
            return;
        }
        je0Var.f(1);
        je0Var.p = 0.8f;
        if (rb2Var != null) {
            rb2Var.m(null, null, je0Var, user);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? oo6.M0(2131742657, null) : i == 1 ? oo6.M0(2131751732, null) : i == 5 ? oo6.M0(2131743259, null) : i == 4 ? oo6.M0(2131751730, null) : null;
        bqd bqdVar = this.h0;
        ip ipVar = this.s;
        cv1 cv1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (cv1Var != null) {
                    cv1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        cv1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            hrd.W(cv1Var, i2, bqdVar);
                            cv1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (ipVar != null) {
                    ipVar.c(charSequence, !oo6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        ipVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            hrd.U(ipVar, i3, bqdVar);
                            ipVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (cv1Var != null) {
            if (this.d0 == null) {
                this.d0 = cv1Var.getText();
            }
            cv1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                cv1Var.setTextColor(num3.intValue());
            } else {
                int i4 = fqd.v8;
                hrd.W(cv1Var, i4, bqdVar);
                cv1Var.setTag(Integer.valueOf(i4));
            }
        } else if (ipVar != null) {
            if (this.d0 == null) {
                this.d0 = ipVar.getText();
            }
            ipVar.c(M0, !oo6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                ipVar.setTextColor(num4.intValue());
            } else {
                int i5 = fqd.v8;
                hrd.U(ipVar, i5, bqdVar);
                ipVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        qx1 qx1Var = this.K;
        if (qx1Var != null) {
            this.b0 = 0;
            TLRPC.ChatFull chatFull = qx1Var.y8;
            if (chatFull != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (!z || chatFull.participants_count <= 200) {
                        return;
                    }
                    this.b0 = chatFull.online_count;
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (b2 != null && (userStatus = b2.status) != null && ((userStatus.expires > currentTime || b2.id == aee.h(i).e()) && b2.status.expires > 10000)) {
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
        TLRPC.ChatParticipants chatParticipants;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList m;
        int i6;
        bqd bqdVar = this.h0;
        boolean[] zArr = this.V;
        ip ipVar = this.s;
        cv1 cv1Var = this.r;
        cv1 cv1Var2 = this.h;
        int i7 = this.N;
        qx1 qx1Var = this.K;
        if (qx1Var != null) {
            if (qx1Var.k4 == 6) {
                String str = qx1Var.i4.link;
                k71[] k71VarArr = k71.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User j = qx1Var.j();
            TLRPC.Chat chat = qx1Var.e;
            boolean z4 = nee.D(j) && qx1Var.k4 == 0 && qx1Var.getMessagesController().J1().c() >= 3 && (this.y0 || wp7.g1().getInt("savedmsgschatshint", 0) < 3);
            if (((nee.D(j) && !z4) || nee.B(j) || ((j != null && j.id == 489000) || ((i = qx1Var.k4) != 0 && i != 8))) && qx1Var.k4 != 3) {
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
                    wp7.g1().edit().putInt("savedmsgschatshint", wp7.g1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = wp7.w1(i7).G1(qx1Var.a(), qx1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (G1 != null && G1.length() != 0 && (!xg2.T(chat) || chat.megagroup)) {
                if (qx1Var.u8() && cv1Var2.getTag() != null) {
                    cv1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(cv1Var2, (Property<cv1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new ub2(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        cv1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = wp7.w1(i7).H1(qx1Var.a(), qx1Var.w4);
                charSequence = (H1 == null || H1.intValue() != 5) ? G1 : o24.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (qx1Var.u8() && !qx1Var.B4) {
                    if (cv1Var2.getTag() == null) {
                        cv1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            cv1Var2.setTranslationY(an.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(cv1Var2, (Property<cv1, Float>) property2, an.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new ub2(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = qx1Var.k4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        jaa J1 = qx1Var.getMessagesController().J1();
                        long o7 = qx1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            iaa iaaVar = (iaa) arrayList.get(i9);
                            if (iaaVar.a == o7) {
                                i5 = iaaVar.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = oo6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (qx1Var.B4 && chat != null) {
                            TLRPC.TL_forumTopic g = wp7.w1(i7).m4.g(chat.id, qx1Var.c());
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
                                G = oo6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = oo6.a0(null, null, 2131743461, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = qx1Var.y8;
                            int i10 = this.b0;
                            if (xg2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? oo6.M0(2131748418, null).toLowerCase() : chat.has_geo ? oo6.M0(2131748281, null).toLowerCase() : xg2.t0(chat) ? oo6.M0(2131748277, null).toLowerCase() : oo6.M0(2131748280, null).toLowerCase() : xg2.t0(chat) ? oo6.M0(2131752247, null).toLowerCase() : oo6.M0(2131752258, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i10 > 1 ? cz6.n(oo6.G(i2, "Members", new Object[0]), ", ", oo6.G(Math.min(i10, chatFull.participants_count), "OnlineCount", new Object[0])) : oo6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E1 = an.E1();
                                    int i11 = chatFull.participants_count;
                                    if (E1) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = oo6.S(iArr, i11);
                                    }
                                    G = chat.megagroup ? oo6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : oo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (xg2.k0(chat)) {
                                G = oo6.M0(2131742175, null);
                            } else if (xg2.l0(chat)) {
                                G = oo6.M0(2131742181, null);
                            } else {
                                int i12 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i12 = chatParticipants.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? oo6.G(i12, "Members", new Object[0]) : cz6.n(oo6.G(i12, "Members", new Object[0]), ", ", oo6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (j != null) {
                                TLRPC.User b2 = wp7.w1(i7).b2(Long.valueOf(j.id));
                                if (b2 != null) {
                                    j = b2;
                                }
                                if (!nee.B(j)) {
                                    long j2 = j.id;
                                    if (j2 != 489000) {
                                        if (j2 == aee.h(i7).e()) {
                                            charSequence = z5 ? an.I2(oo6.M0(2131745454, null), false) : oo6.M0(2131752112, null);
                                        } else {
                                            long j3 = j.id;
                                            if (j3 == 333000 || j3 == 777000 || j3 == 42777) {
                                                z2 = false;
                                                charSequence = oo6.M0(2131745117, null);
                                            } else if (wp7.O2(j)) {
                                                charSequence = oo6.M0(2131743774, null);
                                            } else if (j.bot) {
                                                int i13 = j.bot_active_users;
                                                charSequence = i13 != 0 ? oo6.H(',', "BotUsers", i13) : nee.e(j);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = oo6.d0(i7, j, zArr, this.i0 ? this.W : null);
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
                } else if (qx1Var.m4) {
                    charSequence = oo6.M0(2131752143, null);
                    z3 = false;
                } else {
                    if (qx1Var.c() == 0) {
                        h1e h1eVar = qx1Var.getMessagesController().m4;
                        long j4 = -qx1Var.a();
                        int size = (!h1eVar.f(j4) || (m = h1eVar.m(j4)) == null) ? 0 : m.size();
                        G = size > 0 ? oo6.H(',', "Chats", size) : oo6.M0(2131752143, null);
                    } else {
                        TLRPC.TL_forumTopic g2 = wp7.w1(i7).m4.g(chat.id, qx1Var.c());
                        int i14 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i14 > 0 ? oo6.G(i14, "messages", Integer.valueOf(i14)) : oo6.a0(null, null, 2131743461, ix4.i(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? fqd.ja : fqd.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (cv1Var != null) {
                cv1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    hrd.W(cv1Var, this.e0, bqdVar);
                    cv1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    cv1Var.setTextColor(num.intValue());
                }
            } else {
                ipVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    hrd.U(ipVar, this.e0, bqdVar);
                    ipVar.setTag(Integer.valueOf(this.e0));
                } else {
                    ipVar.setTextColor(num2.intValue());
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
        qx1 qx1Var = this.K;
        if (qx1Var != null) {
            int i = this.N;
            q28.f(i).b(this, q28.V1);
            q28.e().b(this, q28.r4);
            if (qx1Var.k4 == 3) {
                q28.f(i).b(this, q28.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        nn nnVar = this.j0;
        if (nnVar != null) {
            nnVar.a();
        }
        nn nnVar2 = this.k0;
        if (nnVar2 != null) {
            nnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qx1 qx1Var = this.K;
        if (qx1Var != null) {
            int i = this.N;
            q28.f(i).n(this, q28.V1);
            q28.e().n(this, q28.r4);
            if (qx1Var.k4 == 3) {
                q28.f(i).n(this, q28.m3);
            }
        }
        nn nnVar = this.j0;
        if (nnVar != null) {
            nnVar.b();
        }
        nn nnVar2 = this.k0;
        if (nnVar2 != null) {
            nnVar2.b();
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
        cv1 cv1Var = this.r;
        if (cv1Var != null) {
            sb.append(cv1Var.getText());
        } else {
            ip ipVar = this.s;
            if (ipVar != null) {
                sb.append(ipVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, oo6.M0(2131747351, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        rb2 rb2Var = this.e;
        int measuredHeight = (((currentActionBarHeight - rb2Var.getMeasuredHeight()) - 2) / 2) + (this.O ? an.m : 0);
        int M = an.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        rb2Var.layout(i5, i6, rb2Var.getMeasuredWidth() + i5, rb2Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = rb2Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + an.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        j4b j4bVar = (j4b) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        cv1 cv1Var = this.h;
        if (visibility2 != 8) {
            cv1Var.layout(M2, (an.M(1.66f) + measuredHeight) - cv1Var.getPaddingTop(), cv1Var.getMeasuredWidth() + M2, cv1Var.getPaddingBottom() + ((an.M(1.66f) + (cv1Var.getTextHeight() + measuredHeight)) - cv1Var.getPaddingTop()));
            if (j4bVar != null) {
                j4bVar.layout(M2, an.M(1.66f) + measuredHeight, j4bVar.getMeasuredWidth() + M2, an.M(1.66f) + j4bVar.getTextHeight() + measuredHeight);
            }
        } else {
            cv1Var.layout(M2, (an.M(11.0f) + measuredHeight) - cv1Var.getPaddingTop(), cv1Var.getMeasuredWidth() + M2, cv1Var.getPaddingBottom() + ((an.M(11.0f) + (cv1Var.getTextHeight() + measuredHeight)) - cv1Var.getPaddingTop()));
            if (j4bVar != null) {
                j4bVar.layout(M2, an.M(10.0f) + measuredHeight, j4bVar.getMeasuredWidth() + M2, an.M(10.0f) + j4bVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(an.M(29.0f) + this.P, an.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + an.M(29.0f) + this.P, imageView.getMeasuredHeight() + an.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(an.M(19.333f) + this.P, measuredHeight - an.M(8.0f), imageView2.getMeasuredWidth() + an.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (measuredHeight - an.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(an.M(28.0f) + this.P, an.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + an.M(28.0f) + this.P, imageView3.getMeasuredHeight() + an.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(an.M(28.0f) + this.P, an.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + an.M(28.0f) + this.P, imageView4.getMeasuredHeight() + an.M(24.0f) + measuredHeight);
        }
        cv1 cv1Var2 = this.r;
        if (cv1Var2 != null) {
            cv1Var2.layout(M2, M, cv1Var2.getMeasuredWidth() + M2, cv1Var2.getTextHeight() + M);
        } else {
            ip ipVar = this.s;
            if (ipVar != null) {
                ipVar.layout(M2, M, ipVar.getMeasuredWidth() + M2, ipVar.getTextHeight() + M);
            }
        }
        j4b j4bVar2 = (j4b) this.w.get();
        if (j4bVar2 != null) {
            j4bVar2.layout(M2, M, j4bVar2.getMeasuredWidth() + M2, j4bVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        rb2 rb2Var = this.e;
        int M = size - an.M((rb2Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        rb2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_31);
        cv1 cv1Var = this.h;
        cv1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        ip ipVar = this.s;
        cv1 cv1Var2 = this.r;
        if (cv1Var2 != null) {
            cv1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_31));
        } else if (ipVar != null) {
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(an.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(an.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.S;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.T = i3;
            View view = (j4b) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            j4b j4bVar = new j4b(getContext());
            atomicReference.set(j4bVar);
            int i4 = fqd.u8;
            bqd bqdVar = this.h0;
            hrd.W(j4bVar, i4, bqdVar);
            j4bVar.setTextSizePx(an.M(this.p0 ? 17.5f : 18.0f));
            j4bVar.setGravity(3);
            j4bVar.setTypeface(an.o());
            j4bVar.setLeftDrawableTopPadding(-an.M(1.3f));
            j4bVar.i(cv1Var.getRightDrawable());
            j4bVar.j(cv1Var.getRightDrawable2());
            j4bVar.setRightDrawableOutside(cv1Var.getRightDrawableOutside());
            j4bVar.setLeftDrawable(cv1Var.getLeftDrawable());
            j4bVar.l(cv1Var.getText(), false);
            ViewPropertyAnimator duration = j4bVar.animate().alpha(0.0f).setDuration(350L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).withEndAction(new nb2(this, (byte) 0)).start();
            addView(j4bVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (j4b) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            j4b j4bVar2 = new j4b(getContext());
            atomicReference2.set(j4bVar2);
            int i5 = fqd.v8;
            hrd.W(j4bVar2, i5, bqdVar);
            j4bVar2.setTag(Integer.valueOf(i5));
            j4bVar2.setTextSizePx(an.M(this.p0 ? 13.5f : 14.0f));
            j4bVar2.setGravity(3);
            if (cv1Var2 != null) {
                j4bVar2.l(cv1Var2.getText(), false);
            } else if (ipVar != null) {
                j4bVar2.l(ipVar.getText(), false);
            }
            j4bVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(c93Var).withEndAction(new nb2(this, (byte) 1)).start();
            addView(j4bVar2);
            setClipChildren(false);
        }
        j4b j4bVar3 = (j4b) atomicReference.get();
        if (j4bVar3 != null) {
            j4bVar3.measure(g09.g((rb2Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        o71 o71Var = this.l0;
        nb2 nb2Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            o71Var.c(true);
            an.r(nb2Var);
            an.i3(nb2Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            o71Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            an.r(nb2Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        je0 je0Var = this.M;
        je0Var.p(chat);
        rb2 rb2Var = this.e;
        if (rb2Var != null) {
            rb2Var.g(chat, je0Var);
            rb2Var.setRoundRadius(an.M(xg2.c0(chat) ? (chat == null || !wp7.w1(aee.w0).S1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            cv1 cv1Var = this.r;
            if (cv1Var != null) {
                cv1Var.k(charSequence);
            } else {
                ip ipVar = this.s;
                if (ipVar != null) {
                    ipVar.setText(charSequence);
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

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // ypd
    public final void updateColors() {
        mkb mkbVar = this.R;
        bqd bqdVar = this.h0;
        if (mkbVar != null) {
            mkbVar.b(fqd.u0(fqd.ja, bqdVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = fqd.u0(fqd.ii, bqdVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        nn nnVar = this.k0;
        if (nnVar != null) {
            nnVar.k(Integer.valueOf(fqd.u0(fqd.ii, bqdVar)));
        }
        nn nnVar2 = this.j0;
        if (nnVar2 != null) {
            nnVar2.k(Integer.valueOf(fqd.u0(fqd.ii, bqdVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = fqd.u0(fqd.ii, bqdVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = fqd.u0(fqd.ji, bqdVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        cv1 cv1Var = this.h;
        if (cv1Var != null) {
            try {
                if (cv1Var.getRightDrawable2() instanceof vaa) {
                    vaa vaaVar = (vaa) cv1Var.getRightDrawable2();
                    vaaVar.b(fqd.u0(vaaVar.f == 2 ? fqd.j7 : fqd.v8, bqdVar));
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
