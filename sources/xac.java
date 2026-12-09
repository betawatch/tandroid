// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class xac extends FrameLayout implements fwb {
    public final Drawable E;
    public final Drawable F;
    public final a4d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public fya M;
    public final c3d N;
    public long O;
    public ValueAnimator P;
    public float Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public TL_wallet.walletTransaction W;
    public final int a;
    public final LinearLayout a0;
    public final iwb b;
    public final lf0 b0;
    public final zc0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final lf0 e;
    public final TextView e0;
    public final ImageView f;
    public boolean f0;
    public boolean g0;
    public final GradientDrawable h;
    public boolean h0;
    public boolean i0;
    public ShapeDrawable j0;
    public boolean k0;
    public boolean l0;
    public boolean n;
    public final psb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public xac(int i, iwb iwbVar, Context context) {
        super(context);
        this.c = new zc0((iwb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new psb(this, (byte) 18);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new c3d();
        this.a = i;
        this.b = iwbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, k1f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(bm.M(23.0f));
        addView(lf0Var, k1f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, k1f.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, k1f.d(-1, -1.0f, dv7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, k1f.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setMaxWidth(bm.M(120.0f));
        TextView m = js8.m(linearLayout2, textView, k1f.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = js8.m(linearLayout2, m, k1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, k1f.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, k1f.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        lf0 lf0Var2 = new lf0(context);
        this.b0 = lf0Var2;
        lf0Var2.setRoundRadius(bm.M(8.0f));
        linearLayout3.addView(lf0Var2, k1f.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, k1f.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        js8.v(textView2, 1, 14.0f);
        TextView m3 = js8.m(linearLayout4, textView2, k1f.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, k1f.t(-1, -2, 55, 0, 0, 0, 0));
        a4d a4dVar = new a4d(context);
        this.G = a4dVar;
        this.y = a4dVar.a;
        Drawable e = k10.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        Drawable e2 = k10.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        linearLayout.addView(a4dVar, k1f.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(bm.M(16.0f));
        setBackground(gradientDrawable2);
        updateColors();
    }

    private void setDateBelowNft(boolean z) {
        View view = this.x;
        LinearLayout linearLayout = (LinearLayout) view.getParent();
        if (linearLayout != null) {
            int indexOfChild = linearLayout.indexOfChild(view);
            View view2 = this.a0;
            if ((indexOfChild > linearLayout.indexOfChild(view2)) != z) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                linearLayout.removeView(view);
                linearLayout.addView(view, linearLayout.indexOfChild(view2) + (z ? 1 : 0), layoutParams);
                layoutParams2.topMargin = bm.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = bm.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = bm.M(2.0f);
                layoutParams.bottomMargin = bm.M(10.0f);
            }
        }
    }

    private void setIconColor(cr5 cr5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new sac(cr5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(nwb.r1(this.K, nwb.w0(nwb.d6, this.b)));
        c();
        setElevation(bm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        a4d a4dVar = this.G;
        a4dVar.d = f;
        if (f > 0.0f && a4dVar.c == null) {
            v0d v0dVar = new v0d(40, a4dVar.getContext(), true);
            a4dVar.c = v0dVar;
            v0dVar.setContinuousRotation(300.0f);
            a4dVar.addView(a4dVar.c, k1f.c(40.0f, 40));
        }
        v0d v0dVar2 = a4dVar.c;
        if (v0dVar2 != null && f == 0.0f) {
            v0dVar2.setPaused(true);
            a4dVar.removeView(a4dVar.c);
            a4dVar.c = null;
        }
        a4dVar.a();
        a4dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(wac wacVar, String str) {
        int indexOf;
        String a = wacVar.a(str);
        Typeface typeface = pzc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new pzc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        v0d pendingDiamond;
        float e;
        float e2;
        if (z && this.P != null && this.Q == f) {
            return;
        }
        this.Q = f;
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P = null;
        }
        if (!z || f != 0.0f || this.K <= 0.0f || isAttachedToWindow()) {
            if (z) {
                float f2 = this.K;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.W) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = m3d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        c3d c3dVar = this.N;
                        c3dVar.getClass();
                        float f3 = bm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = c3dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = c3dVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (c3dVar.e(0.5f, 1.4f) * (c3dVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = c3dVar.e(60.0f, 240.0f);
                            } else {
                                e = c3dVar.e(0.0f, 6.2831855f);
                                e2 = c3dVar.e(40.0f, 160.0f);
                            }
                            c3dVar.a(centerX, centerY, e, e2 * f3, c3dVar.e(2.2f, 6.5f) * f3, c3dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new whb(this, (byte) 14));
                    this.P.addListener(new tcb(this, (byte) 16));
                    this.P.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.K * 0.035f) + 1.0f;
        setScaleX(((this.L * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.L * 0.04f)) * f);
        setTranslationY(bm.M(4.0f) * this.L);
        float f2 = this.L;
        a4d a4dVar = this.G;
        a4dVar.e = f2;
        a4dVar.a();
    }

    public final void d() {
        fya fyaVar = this.M;
        if (fyaVar != null) {
            fyaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v0d pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = m3d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        c3d c3dVar = this.N;
        c3dVar.c(canvas);
        if (c3dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = nwb.Di;
            iwb iwbVar = this.b;
            int w0 = nwb.w0(i, iwbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(nwb.w0(nwb.d6, iwbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(bm.M(52.0f), bm.M(51.0f), bm.M(8.0f) * f, paint);
            paint.setColor(w0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(bm.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(bm.M(52.0f), bm.M(51.0f), bm.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, bm.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, bm.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float i2 = nq1.i(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = i2 - f4;
            float f6 = i2 + f4;
            int i3 = 16777215 & w0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i3, w0, -7346433, i3}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(bm.M(1.5f));
            canvas.drawRoundRect(bm.M(1.0f), bm.M(1.0f), getWidth() - bm.M(1.0f), getHeight() - bm.M(1.0f), bm.M(16.0f), bm.M(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.K <= 0.0f || !(view == this.e || view == this.d)) {
            return super.drawChild(canvas, view, j);
        }
        int save = canvas.save();
        this.I.rewind();
        this.I.addCircle(bm.M(52.0f), bm.M(51.0f), bm.M(10.0f) * this.K, Path.Direction.CW);
        canvas.clipPath(this.I, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(bm.M(52.0f), bm.M(51.0f), (((float) Math.cos(radians)) * f2) + bm.M(52.0f), (((float) Math.sin(radians)) * f2) + bm.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        this.T = z;
        a4d a4dVar = this.G;
        a4dVar.f = z;
        a4dVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public v0d getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, wac wacVar, boolean z) {
        c18 c18Var;
        TextView textView;
        c18 c18Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = vac.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && vac.j(wallettransaction2, wallettransaction);
        if (!z2) {
            this.T = false;
            this.U = false;
            this.V = false;
            this.O = SystemClock.uptimeMillis();
            d();
            this.N.a.clear();
        }
        this.W = wallettransaction;
        boolean z3 = wallettransaction.pending;
        this.S = z3 && !wallettransaction.failed;
        boolean z4 = wallettransaction.incoming;
        this.R = (z4 || wallettransaction.key_change || wallettransaction.nft != null) ? false : true;
        this.g0 = z3 || wallettransaction.failed;
        this.h0 = z4;
        c18 c = c18.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.h0 = z5;
            this.R = false;
        }
        this.k0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView2 = this.w;
        textView2.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        int i3 = this.a;
        ImageView imageView = this.d;
        lf0 lf0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            lf0Var.setVisibility(8);
            setIconColor(cr5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(kh6.M0(2131742664, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? kh6.M0(2131742478, null) : wacVar.a(wallettransaction.peer.address));
            c18Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            zc0 zc0Var = this.c;
            cr5 cr5Var = cr5.n;
            cr5 cr5Var2 = cr5.c;
            if (z7) {
                c18Var = c;
                TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    lf0Var.setVisibility(0);
                    zc0Var.q(X1);
                    lf0Var.g(X1, zc0Var);
                    textView3.setText(bkc.r(X1));
                } else {
                    lf0Var.setVisibility(8);
                    if (!this.h0) {
                        cr5Var2 = cr5Var;
                    }
                    setIconColor(cr5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(wacVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                c18Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        lf0Var.setVisibility(0);
                        zc0Var.p(M0);
                        lf0Var.g(M0, zc0Var);
                        textView3.setText(M0.title);
                    } else {
                        lf0Var.setVisibility(8);
                        if (!this.h0) {
                            cr5Var2 = cr5Var;
                        }
                        setIconColor(cr5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(wacVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        lf0Var.setVisibility(8);
                        if (this.h0) {
                            cr5Var2 = cr5Var;
                        }
                        setIconColor(cr5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(kh6.M0(2131742490, null));
                    } else if (c18Var != null) {
                        lf0Var.setVisibility(8);
                        c18Var2 = c18Var;
                        if (c18Var2.c) {
                            cr5Var2 = cr5Var;
                        }
                        setIconColor(cr5Var2);
                        imageView.setImageResource(c18Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? kh6.M0(2131742626, null) : a(wacVar, wallettransaction.peer.address));
                    } else {
                        c18Var2 = c18Var;
                        if (walletTransactionPeer instanceof tac) {
                            lf0Var.setVisibility(8);
                            setIconColor(cr5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? kh6.M0(2131742478, null) : a(wacVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                lf0Var.setVisibility(8);
                                setIconColor(cr5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(kh6.M0(2131742488, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(kh6.M0(2131742489, null));
                                }
                                textView.setText(b73.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                lf0Var.setVisibility(8);
                                if (!z8) {
                                    cr5Var2 = cr5Var;
                                }
                                setIconColor(cr5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(kh6.M0(2131742529, null));
                            } else {
                                lf0Var.setVisibility(8);
                                if (!this.h0) {
                                    cr5Var2 = cr5Var;
                                }
                                setIconColor(cr5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? kh6.M0(2131742478, null) : a(wacVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            c18Var2 = c18Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = pzc.x;
        boolean z10 = (text instanceof Spanned) && ((pzc[]) ((Spanned) text).getSpans(0, text.length(), pzc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), wacVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : bm.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : bm.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(kh6.M0(2131742705, null));
        } else if (c18Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof tac) {
                textView.setText(kh6.M0(2131749260, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? kh6.M0(2131742559, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? kh6.M0(2131742532, null) : kh6.M0(2131742516, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742658;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742657;
                    }
                    textView.setText(kh6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(kh6.M0(z12 ? 2131742668 : 2131742620, null));
                    } else {
                        textView.setText(kh6.M0(z12 ? 2131742669 : 2131742621, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(c18Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && t85.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(fjc.a(textView4, kh6.M0(2131742578, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : kh6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        lf0 lf0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = nwb.y6;
            iwb iwbVar = this.b;
            int w0 = nwb.w0(i6, iwbVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            lxb.x(this, drawable, i6, iwbVar, PorterDuff.Mode.SRC_IN);
            this.j0 = nwb.b0(bm.M(8.0f), nwb.r1(0.1f, w0));
            hxb K = lxb.K(0.1f, i6);
            bqb bqbVar = new bqb((byte) 22);
            bqb bqbVar2 = new bqb((byte) 23);
            int i7 = K.a;
            float f = K.d;
            iwb iwbVar2 = this.b;
            int P = lxb.P(i7, -1, 2, f, iwbVar2);
            bqbVar2.c(P, this);
            fxb w = lxb.w(100, this);
            w.c(i7, -1, 2, f, iwbVar2);
            w.n = bqbVar;
            w.o = bqbVar2;
            w.m = false;
            w.g = P;
            zo2 zo2Var = new zo2(this.j0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                lf0Var2.c();
                v2b v2bVar = new v2b(lf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                v2bVar.K = bm.M(8.0f);
                lf0Var2.setImageDrawable(v2bVar);
            } else if (webDocument2 != null) {
                lf0Var2.n(ws5.p(q6d.c(webDocument2)), "46_46", zo2Var, wallettransaction.nft);
            } else {
                lf0Var2.setImageDrawable(zo2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? b18.j(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(j);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : bm.o());
            Typeface o = this.k0 ? bm.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(c18Var2.b());
            } else {
                textView6.setText(kh6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742757 : wallettransaction.nft.isUsername() ? 2131742755 : (z15 || wallettransaction.nft.isGift()) ? 2131742759 : 2131742760, null));
            }
        } else {
            linearLayout.setVisibility(8);
            lf0Var2.c();
        }
        boolean z16 = (c18Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = c18Var2 == null ? wallettransaction.nft != null : c18Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (c18Var2 != null && c18Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(kh6.M0(2131742670, null));
            } else {
                textView7.setText(kh6.M0(2131742622, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(c18Var2 != null ? c18Var2.e : wallettransaction.amount);
            SpannableStringBuilder u = c.u(c.s(abs, false), 0.78571427f);
            if (abs != 0) {
                if (z18) {
                    u.insert(0, (CharSequence) "+");
                } else if (!z18) {
                    u.insert(0, (CharSequence) "–");
                }
            }
            textView7.setText(u);
        }
        int visibility = textView7.getVisibility();
        a4d a4dVar = this.G;
        a4dVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = a4dVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        a4dVar.b.setImageDrawable(drawable2);
        a4dVar.f = this.T;
        a4dVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        psb psbVar = this.r;
        removeCallbacks(psbVar);
        if (this.n) {
            int k = t85.c(this.a).k();
            this.x.setText(k > 0 ? kh6.a0(null, null, 2131742536, t85.a(k)) : kh6.M0(2131742535, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(psbVar, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(true, (this.S || this.T) ? 1.0f : 0.0f);
        if (this.n) {
            i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        d();
        this.N.a.clear();
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P = null;
        }
        this.T = false;
        a4d a4dVar = this.G;
        a4dVar.f = false;
        a4dVar.a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f0 || this.K >= 1.0f) {
            return;
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.H;
        paint.setStyle(style);
        paint.setColor(nwb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * nwb.j0.getAlpha()));
        canvas.drawRect(kh6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, getWidth() - (kh6.a0 ? bm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            a4d a4dVar = this.G;
            if (a4dVar.getVisibility() == 0) {
                a4dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(bm.M(8.0f) + a4dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // fwb
    public final void updateColors() {
        int i = nwb.d6;
        iwb iwbVar = this.b;
        this.J.setColor(nwb.r1(this.K, nwb.w0(i, iwbVar)));
        this.h.setStroke(bm.M(2.0f), nwb.w0(i, iwbVar));
        int i2 = nwb.G6;
        this.s.setTextColor(nwb.w0(i2, iwbVar));
        this.w.setTextColor(nwb.w0(i2, iwbVar));
        int i3 = nwb.z6;
        this.x.setTextColor(nwb.w0(i3, iwbVar));
        int w0 = (!this.g0 || this.S) ? this.h0 ? nwb.w0(nwb.jk, iwbVar) : nwb.w0(i2, iwbVar) : nwb.w0(i3, iwbVar);
        this.G.a.setTextColor(w0);
        this.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        int w02 = nwb.w0(nwb.a7, iwbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != w02) {
                shapeDrawable.getPaint().setColor(w02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(nwb.b0(bm.M(10.0f), w02));
        }
        this.d0.setTextColor(nwb.w0(i2, iwbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(nwb.w0(i2, iwbVar));
    }
}
