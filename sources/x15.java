// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class x15 extends FrameLayout implements tue {
    public static final int[] A0 = {-2781403, -3635939};
    public final wf0 H;
    public FrameLayout.LayoutParams I;
    public final lq8 J;
    public final lq8 K;
    public final TextView L;
    public final TextView M;
    public final ke N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public h1b R;
    public boolean S;
    public float T;
    public ore U;
    public ore V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final wue b;
    public boolean b0;
    public final jga c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final u15 e;
    public final un e0;
    public final y15 f;
    public y05 f0;
    public fwc g0;
    public final nd0 h;
    public boolean h0;
    public boolean i0;
    public etc j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final wf0 n;
    public boolean n0;
    public y05 o0;
    public TLRPC.Document p0;
    public etc q0;
    public final FrameLayout.LayoutParams r;
    public xg2 r0;
    public final FrameLayout.LayoutParams s;
    public int s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public final FrameLayout w;
    public int[] w0;
    public final ImageView x;
    public byte x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;

    public x15(int i, wue wueVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new un(this, 0L, 320L, t43.h);
        this.s0 = -1;
        this.z0 = ave.I.o();
        this.a = i;
        this.b = wueVar;
        u8i.b(this, 0.04f, 1.5f);
        this.c = new jga(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        u15 u15Var = new u15(wueVar, frameLayout, true);
        this.e = u15Var;
        frameLayout.setBackground(u15Var);
        addView(frameLayout, g2i.e(-1, -1, ws7.D1));
        y15 y15Var = new y15(context);
        this.f = y15Var;
        addView(y15Var, g2i.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.H = wf0Var;
        wf0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = g2i.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(wf0Var, d);
        lq8 lq8Var = new lq8(3, wueVar, context);
        this.J = lq8Var;
        lq8Var.setImageReceiver(wf0Var.getImageReceiver());
        frameLayout.addView(lq8Var, g2i.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        lq8 lq8Var2 = new lq8(4, wueVar, context);
        this.K = lq8Var2;
        lq8Var2.setImageReceiver(wf0Var.getImageReceiver());
        frameLayout.addView(lq8Var2, g2i.e(44, 44, 17));
        lq8Var2.setAlpha(0.0f);
        lq8Var2.setScaleX(0.3f);
        lq8Var2.setScaleY(0.3f);
        lq8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        TextView m = qp8.m(frameLayout, textView, g2i.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        bwe.X(m, i2, wueVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, g2i.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ke keVar = new ke((byte) 25, context, (Object) this);
        this.N = keVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(pm.o());
        textView2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(keVar, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 14);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        keVar.addView(wbVar, g2i.c(0.0f, 0));
        keVar.addView(textView2, g2i.e(-2, 26, 17));
        wbVar.setBackground(new c25(ave.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(ave.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, g2i.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new nd0((wue) null);
        wf0 wf0Var2 = new wf0(context);
        this.n = wf0Var2;
        wf0Var2.setRoundRadius(pm.M(20.0f));
        wf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = g2i.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(wf0Var2, d2);
        this.s = g2i.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView m2 = of4.m(context, R.drawable.msg_limit_pin);
        m2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        m2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(m2, g2i.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, g2i.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, pm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, g2i.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(pm.o());
        textView4.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, g2i.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        y15Var.setImportantForAccessibility(2);
    }

    private nxc getUniqueStarGift() {
        etc etcVar = this.j0;
        if (etcVar == null) {
            return null;
        }
        fwc fwcVar = etcVar.gift;
        if (fwcVar instanceof nxc) {
            return (nxc) fwcVar;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(ave.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = ave.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new c25(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(ave.Z(pm.M(10.0f), i));
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.uj));
        hashSet.add(Integer.valueOf(ave.vj));
        hashSet.add(Integer.valueOf(ave.dk));
        hashSet.add(Integer.valueOf(ave.fk));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(sx5 sx5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        ke keVar;
        float f5;
        ImageView imageView;
        nxc nxcVar;
        float f6;
        Canvas canvas2 = canvas;
        wf0 wf0Var = this.n;
        wf0 wf0Var2 = this.H;
        u15 u15Var = this.e;
        y15 y15Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        ke keVar2 = this.N;
        lq8 lq8Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        nxc uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? pm.M(63.0f) * f3 : 0.0f;
        u15Var.setBounds(0, 0, (int) f, (int) f2);
        u15Var.z = this.a0 ? f3 : 0.0f;
        u15Var.b(canvas2, f3);
        u15Var.z = 0.0f;
        u15Var.getPadding(rect);
        float Y1 = pm.Y1(f3, pm.M(80.0f), pm.M(120.0f));
        float f7 = f2 - M;
        wf0Var2.getImageReceiver().g0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        wf0Var2.getImageReceiver().g(canvas2);
        a79 x = wf0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            sx5Var.invalidate();
        }
        if (lq8Var.getVisibility() != 0) {
            f4 = 1.0f;
            keVar = keVar2;
            f5 = 0.0f;
        } else {
            if (lq8Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - lq8Var.getMeasuredWidth()) / 2.0f, pm.V1(lq8Var.getY(), (f7 - lq8Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                keVar = keVar2;
                f5 = 0.0f;
                imageView = imageView2;
                nxcVar = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, lq8Var.getWidth(), lq8Var.getHeight(), (int) (lq8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                lq8Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (wf0Var.getVisibility() == 0 && wf0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
                    wf0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (y15Var.getVisibility() == 0 || y15Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - pm.M(f4), pm.M(2.0f));
                    f6 = f4;
                    float V1 = pm.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-y15Var.getWidth(), f5);
                    y15Var.draw(canvas2);
                    canvas2.restore();
                }
                if (nxcVar != null) {
                    if (this.U == null) {
                        this.U = new ore(nxcVar.title, 20.0f, pm.o());
                    }
                    if (this.V == null) {
                        this.V = new ore(rf6.H(',', "Gift2CollectionNumber", nxcVar.num), 13.0f, null);
                    }
                    ore oreVar = this.U;
                    oreVar.p = f - pm.M(8.0f);
                    float f8 = f6 - f3;
                    oreVar.c((f - this.U.j()) / 2.0f, ((f2 - pm.M(40.0f)) - (this.U.h() / 2.0f)) + (pm.M(50.0f) * f8), f3, -1, canvas);
                    ore oreVar2 = this.V;
                    oreVar2.p = f - pm.M(8.0f);
                    oreVar2.c((f - this.V.j()) / 2.0f, (pm.M(50.0f) * f8) + ((f2 - pm.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
                    canvas2 = canvas;
                }
                if (keVar != null && keVar.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(keVar.getX(), keVar.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, keVar.getWidth(), keVar.getHeight(), (int) (keVar.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    keVar.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (imageView != null && imageView.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(imageView.getX(), imageView.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, imageView.getWidth(), imageView.getHeight(), (int) (imageView.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    imageView.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                canvas2.restore();
            }
            f4 = 1.0f;
            keVar = keVar2;
            f5 = 0.0f;
        }
        imageView = imageView2;
        nxcVar = uniqueStarGift;
        if (frameLayout.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (wf0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
            wf0Var.draw(canvas2);
            canvas2.restore();
        }
        if (y15Var.getVisibility() == 0) {
        }
        f6 = f4;
        if (nxcVar != null) {
        }
        if (keVar != null) {
            canvas2.save();
            canvas2.translate(keVar.getX(), keVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, keVar.getWidth(), keVar.getHeight(), (int) (keVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            keVar.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (imageView != null) {
            canvas2.save();
            canvas2.translate(imageView.getX(), imageView.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, imageView.getWidth(), imageView.getHeight(), (int) (imageView.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            imageView.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void c(boolean z, boolean z2) {
        if (this.r0 == null) {
            xg2 xg2Var = new xg2(21, null, getContext());
            this.r0 = xg2Var;
            xg2Var.b(-1, ave.X5, ave.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, g2i.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        etc etcVar;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new v15(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.b0 || !this.d0 || this.m0 || (etcVar = this.j0) == null || !(etcVar.gift instanceof nxc)) ? false : true, z2);
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float e = this.e0.e(this.d0);
        if (e > 0.0f) {
            this.c.a(canvas, e);
        }
        canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(boolean z, boolean z2) {
        etc etcVar;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        g((this.b0 || !z || this.m0 || (etcVar = this.j0) == null || !(etcVar.gift instanceof nxc)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.f(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? pm.M(6.0f) : 0.0f).translationY(z ? pm.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(t43.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? pm.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? pm.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        lq8 lq8Var = this.K;
        if (z2) {
            lq8Var.setVisibility(0);
            lq8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new v15(this, z, (byte) 0)).start();
        } else {
            lq8Var.setVisibility(z ? 0 : 8);
            lq8Var.setAlpha(z ? 1.0f : 0.0f);
            lq8Var.setScaleX(z ? 1.0f : 0.3f);
            lq8Var.setScaleY(z ? 1.0f : 0.3f);
        }
    }

    public fwc getGift() {
        return this.g0;
    }

    public long getGiftId() {
        fwc fwcVar = this.g0;
        if (fwcVar != null) {
            return fwcVar.id;
        }
        return 0L;
    }

    public y05 getPremiumTier() {
        return this.f0;
    }

    public etc getSavedGift() {
        return this.j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(fwc fwcVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        long j;
        boolean z6;
        TextView textView;
        byte b;
        boolean z7;
        h1b h1bVar = this.R;
        ColorFilter colorFilter = null;
        if (h1bVar != null) {
            h1bVar.run();
            this.R = null;
        }
        j(roe.b(fwcVar), fwcVar);
        twc twcVar = (twc) l0b.i(fwcVar.attributes, twc.class);
        u15 u15Var = this.e;
        u15Var.d(twcVar);
        u15Var.e((zwc) l0b.i(fwcVar.attributes, zwc.class));
        boolean z8 = fwcVar.auction;
        int[] iArr = A0;
        wue wueVar = this.b;
        if (!z8 || (((z7 = fwcVar.sold_out) && !this.h0) || (z3 && fwcVar.availability_resale > 0))) {
            if (!fwcVar.require_premium || (fwcVar instanceof nxc) || (z3 && fwcVar.availability_resale > 0)) {
                iArr = null;
            }
            u15Var.g(iArr);
        } else if (z7) {
            int i = ave.vj;
            int[] iArr2 = {ave.u0(i, wueVar), ave.u0(i, wueVar)};
            this.w0 = iArr2;
            u15Var.g(iArr2);
        } else {
            u15Var.g(iArr);
        }
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        wf0 wf0Var = this.H;
        wf0Var.setTranslationY(0.0f);
        this.J.setVisibility(8);
        int i2 = fwcVar.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(fwcVar.resale_ton_only ? pm.M(23.0f) : 0.0f);
        textView2.setTranslationY(fwcVar.resale_ton_only ? pm.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = fwcVar.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.R0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 49;
        wf0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        wf0 wf0Var2 = this.n;
        if (!z4) {
            if ((!z3 || fwcVar.availability_resale <= 0) && fwcVar.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                wf0Var2.setVisibility(0);
                wf0Var2.setLayoutParams(this.s);
                int u0 = ave.u0(ave.fk, wueVar);
                this.v0 = u0;
                wf0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.u0 = true;
                wf0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.P;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.O;
                if (!z) {
                    textView3.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
                    textView3.setText(rf6.M0(2131749785, null));
                    int s = twcVar != null ? ave.s(twcVar.center_color | (-16777216), ave.q1(0.55f, twcVar.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = pm.M(13.0f);
                    int s2 = ave.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(ave.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = pm.M(10.0f);
                    int s3 = ave.s(i7, 822083583);
                    imageView.setBackground(ave.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(pm.M(8.0f), 0, pm.M(10.0f), 0);
                    int s4 = ave.s(twcVar.center_color | (-16777216), ave.q1(0.55f, twcVar.pattern_color | (-16777216)));
                    if (mz7.p(fwcVar)) {
                        xk xkVar = xk.b;
                        fn2[] fn2VarArr = new fn2[1];
                        b = 0;
                        textView3.setText(n2b.B1(n2b.f1(true, "XTR " + ((Object) n2b.P0(wk.j(roe.c(fwcVar, xkVar).b, xkVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
                        fn2 fn2Var = fn2VarArr[0];
                        if (fn2Var != null) {
                            float M3 = pm.M(0.5f);
                            fn2Var.r = 0.0f;
                            fn2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(n2b.c1("XTR ".concat(rf6.E(roe.c(fwcVar, xk.a).a(), ','))));
                    }
                    this.x0 = b;
                    wbVar.setBackground(new c25(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(ave.Z(pm.M(10.0f), s4));
                    textView2.setBackground(ave.Z(pm.M(9.0f), s4));
                } else {
                    textView3.setPadding(pm.M(8.0f), 0, pm.M(10.0f), 0);
                    if (z3) {
                        long j2 = fwcVar.availability_resale;
                        if (j2 > 0) {
                            j = fwcVar.resell_min_stars;
                            if (j2 > 1 && j < gg7.w1(i5).r4.p.f()) {
                                z6 = true;
                                if (fwcVar.auction) {
                                    textView = textView3;
                                    if (fwcVar.availability_resale == 0) {
                                        textView.setText(rf6.M0(fwcVar.sold_out ? 2131750216 : 2131750217, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = fwcVar instanceof nxc;
                                        a();
                                        textView2.setBackground(ave.Z(pm.M(9.0f), twcVar == null ? ave.s(twcVar.center_color | (-16777216), ave.q1(0.55f, twcVar.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(rf6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(n2b.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = fwcVar instanceof nxc;
                                a();
                                textView2.setBackground(ave.Z(pm.M(9.0f), twcVar == null ? ave.s(twcVar.center_color | (-16777216), ave.q1(0.55f, twcVar.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (fwcVar.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(rf6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(n2b.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = fwcVar instanceof nxc;
                            a();
                            textView2.setBackground(ave.Z(pm.M(9.0f), twcVar == null ? ave.s(twcVar.center_color | (-16777216), ave.q1(0.55f, twcVar.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && fwcVar.can_upgrade) ? fwcVar.upgrade_stars : 0L) + fwcVar.stars;
                    z6 = false;
                    if (fwcVar.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(rf6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(n2b.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = fwcVar instanceof nxc;
                    a();
                    textView2.setBackground(ave.Z(pm.M(9.0f), twcVar == null ? ave.s(twcVar.center_color | (-16777216), ave.q1(0.55f, twcVar.pattern_color | (-16777216))) : 0));
                }
                ke keVar = this.N;
                ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(103.0f);
                ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
                this.Q.setVisibility(8);
                this.o0 = null;
                this.f0 = null;
                this.g0 = fwcVar;
                this.i0 = z;
                this.j0 = null;
                this.k0 = z3;
                this.l0 = z4;
                this.m0 = false;
                this.n0 = z5;
                this.U = null;
                this.V = null;
                d(false, false);
                l();
            }
            colorFilter = null;
        }
        wf0Var2.setColorFilter(colorFilter);
        this.u0 = false;
        wf0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.P;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        wb wbVar2 = this.O;
        if (!z) {
        }
        ke keVar2 = this.N;
        ((ViewGroup.MarginLayoutParams) keVar2.getLayoutParams()).topMargin = pm.M(103.0f);
        ((FrameLayout.LayoutParams) keVar2.getLayoutParams()).gravity = 49;
        this.Q.setVisibility(8);
        this.o0 = null;
        this.f0 = null;
        this.g0 = fwcVar;
        this.i0 = z;
        this.j0 = null;
        this.k0 = z3;
        this.l0 = z4;
        this.m0 = false;
        this.n0 = z5;
        this.U = null;
        this.V = null;
        d(false, false);
        l();
    }

    public final boolean i(etc etcVar, boolean z, boolean z2) {
        int i;
        byte b;
        byte b2;
        h1b h1bVar = this.R;
        if (h1bVar != null) {
            h1bVar.run();
            this.R = null;
        }
        j(roe.b(etcVar.gift), etcVar);
        twc twcVar = (twc) l0b.i(etcVar.gift.attributes, twc.class);
        u15 u15Var = this.e;
        u15Var.d(twcVar);
        u15Var.e((zwc) l0b.i(etcVar.gift.attributes, zwc.class));
        u15Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        wf0 wf0Var = this.H;
        wf0Var.setTranslationY(0.0f);
        lq8 lq8Var = this.J;
        lq8Var.L = true;
        lq8Var.M = false;
        lq8Var.invalidate();
        lq8Var.setBlendWithColor(twcVar != null ? Integer.valueOf(ave.q1(0.75f, twcVar.center_color | (-16777216))) : null);
        lq8 lq8Var2 = this.K;
        lq8Var2.L = true;
        lq8Var2.M = false;
        lq8Var2.invalidate();
        lq8Var2.setBlendWithColor(twcVar != null ? Integer.valueOf(ave.q1(0.75f, twcVar.center_color | (-16777216))) : null);
        int i2 = etcVar.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (twcVar != null) {
            i = -16777216;
            frameLayout.setBackground(ave.I(pm.M(20.0f), ave.a(0.1f, -0.2f, twcVar.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = pm.M(20.0f);
            int i3 = ave.xi;
            wue wueVar = this.b;
            bwe.B(frameLayout, ave.I(M, ave.u0(i3, wueVar)), bwe.M(i3), wueVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        wf0Var.setLayoutParams(layoutParams);
        if (this.q0 == etcVar) {
            lq8Var.setVisibility(0);
            lq8Var.animate().alpha(etcVar.unsaved ? 1.0f : 0.0f).scaleX(etcVar.unsaved ? 1.0f : 0.4f).scaleY(etcVar.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(t43.h).withEndAction(new hh4(this, etcVar, (byte) 24)).start();
        } else {
            lq8Var.setAlpha(etcVar.unsaved ? 1.0f : 0.0f);
            lq8Var.setScaleX(etcVar.unsaved ? 1.0f : 0.4f);
            lq8Var.setScaleY(etcVar.unsaved ? 1.0f : 0.4f);
            lq8Var.setVisibility(etcVar.unsaved ? 0 : 8);
        }
        boolean z3 = etcVar.gift instanceof nxc;
        wf0 wf0Var2 = this.n;
        wf0Var2.setColorFilter(null);
        this.u0 = false;
        wf0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && etcVar.name_hidden) {
            wf0Var2.setVisibility(8);
        } else if (etcVar.name_hidden) {
            wf0Var2.setVisibility(0);
            in2 a = h2b.a(44, "anonymous");
            int M2 = pm.M(16.0f);
            int M3 = pm.M(16.0f);
            a.e = M2;
            a.f = M3;
            wf0Var2.setImageDrawable(a);
        } else {
            long n = nth.n(etcVar.from_id);
            nd0 nd0Var = this.h;
            if (n > 0) {
                s8d b22 = gg7.w1(i4).b2(Long.valueOf(n));
                if (b22 != null) {
                    wf0Var2.setVisibility(0);
                    nd0Var.p(b22);
                    wf0Var2.g(b22, nd0Var);
                } else {
                    wf0Var2.setVisibility(8);
                }
            } else {
                iqb O0 = gg7.w1(i4).O0(Long.valueOf(-n));
                if (O0 != null) {
                    wf0Var2.setVisibility(0);
                    nd0Var.o(O0);
                    wf0Var2.g(O0, nd0Var);
                } else {
                    wf0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        ke keVar = this.N;
        TextView textView = this.P;
        if (twcVar == null || etcVar.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = pm.M(12.0f);
                this.I.bottomMargin = pm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.I;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(pm.M(8.0f), b, pm.M(8.0f), b);
                os2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(pm.M(8.0f), b, pm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                fwc fwcVar = etcVar.gift;
                long j = fwcVar.stars;
                long j2 = etcVar.convert_stars;
                if (j2 <= 0) {
                    j2 = fwcVar.convert_stars;
                }
                String concat = "XTR ".concat(rf6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(n2b.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new c25(1090519039));
                imageView.setBackground(ave.Z(pm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.I;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(pm.M(8.0f), 0, pm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            fn2[] fn2VarArr = new fn2[1];
            boolean p = mz7.p(etcVar.gift);
            fwc fwcVar2 = etcVar.gift;
            xk xkVar = xk.b;
            if (p) {
                textView.setText(n2b.B1(n2b.f1(true, "XTR " + ((Object) n2b.P0(wk.j(fwcVar2 == null ? 0L : roe.c(fwcVar2, xkVar).b, xkVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
            } else if (fwcVar2.resale_ton_only && nth.n(fwcVar2.owner_id) == zhf.h(i4).e()) {
                textView.setText(n2b.B1(n2b.f1(true, "XTR " + ((Object) n2b.P0(roe.c(etcVar.gift, xkVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
            } else {
                textView.setText(n2b.d1("XTR ".concat(rf6.E(roe.c(etcVar.gift, xk.a).a(), ',')), 0.95f, fn2VarArr));
            }
            fn2 fn2Var = fn2VarArr[0];
            if (fn2Var != null) {
                float M4 = pm.M(0.5f);
                fn2Var.r = 0.0f;
                fn2Var.s = M4;
            }
            int s = ave.s(twcVar.center_color | i, ave.q1(0.55f, twcVar.pattern_color | i));
            this.x0 = (byte) 0;
            wbVar.setBackground(new c25(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(ave.Z(pm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(79.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = etcVar;
        this.o0 = null;
        etc etcVar2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = etcVar;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        d(etcVar.pinned_to_top && (!z3 || etcVar.name_hidden), etcVar2 == etcVar);
        l();
        return etcVar2 == etcVar;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        wf0 wf0Var = this.H;
        if (document == null) {
            wf0Var.c();
            this.p0 = null;
        } else {
            if (this.p0 == document) {
                return;
            }
            this.p0 = document;
            TLRPC.PhotoSize y = le4.y(document.thumbs, pm.M(100.0f), false, null, false);
            wf0Var.k(tq5.c(document), "80_80_nolimit_pcache", tq5.d(y, document), "80_80_nolimit_pcache", lr3.f(document, ave.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            nxc uniqueStarGift = getUniqueStarGift();
            twc twcVar = uniqueStarGift == null ? null : (twc) l0b.i(uniqueStarGift.attributes, twc.class);
            int i = twcVar == null ? -11184811 : twcVar.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            wf0 wf0Var = this.H;
            wf0Var.setColorFilter(colorMatrixColorFilter);
            wf0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                wf0Var.getImageReceiver().v0();
                a79 x = wf0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            wf0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? rf6.M0(2131742509, null) : "#".concat(rf6.E(r2.num, ','));
                y15 y15Var = this.f;
                if (!z2) {
                    y15Var.b(M0, true);
                    return;
                }
                y15Var.getClass();
                y15Var.b = M0;
                y15Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        etc etcVar = this.j0;
        y15 y15Var = this.f;
        if (etcVar != null) {
            fwc fwcVar = etcVar.gift;
            if (!(fwcVar instanceof nxc)) {
                if (!fwcVar.limited) {
                    y15Var.setBackdrop(null);
                    y15Var.setVisibility(8);
                    return;
                }
                y15Var.setVisibility(0);
                setRibbonColorKey(ave.uj);
                y15Var.setStrokeColor(0);
                this.t0 = false;
                y15Var.setBackdrop(null);
                y15Var.b(rf6.a0(null, null, 2131750013, pm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            y15Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(ave.uj);
                y15Var.setStrokeColor(0);
                this.t0 = false;
                y15Var.setBackdrop((twc) l0b.i(this.j0.gift.attributes, twc.class));
                y15Var.b("#".concat(rf6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = ave.X5;
            wue wueVar = this.b;
            int s = ave.s(ave.u0(i, wueVar), ave.q1(0.04f, ave.u0(ave.A6, wueVar)));
            setRibbonColorKey(ave.dk);
            y15Var.setStrokeColor(s);
            this.t0 = true;
            y15Var.setBackdrop(null);
            y15Var.b(rf6.M0(2131749966, null), false);
            return;
        }
        fwc fwcVar2 = this.g0;
        if (fwcVar2 == null) {
            y05 y05Var = this.f0;
            if (y05Var != null) {
                if (y05Var.b() <= 0) {
                    y15Var.setVisibility(8);
                    y15Var.setBackdrop(null);
                    y15Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                y15Var.setVisibility(0);
                y15Var.setBackdrop(null);
                this.s0 = -1;
                y15Var.a(-2535425, -8229377);
                y15Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = rf6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                y15Var.b = a0;
                y15Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            y15Var.setVisibility(0);
            setRibbonColorKey(ave.uj);
            y15Var.setBackdrop((twc) l0b.i(this.g0.attributes, twc.class));
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.b("#".concat(rf6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && fwcVar2.availability_resale > 0) {
            y15Var.setVisibility(0);
            setRibbonColorKey(ave.dk);
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.setBackdrop(null);
            y15Var.b(rf6.M0(2131749907, null), false);
            return;
        }
        if (this.i0) {
            y15Var.setVisibility(0);
            setRibbonColorKey(ave.uj);
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.setBackdrop((twc) l0b.i(this.g0.attributes, twc.class));
            y15Var.b(rf6.a0(null, null, 2131750013, pm.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = fwcVar2.limited;
        if (z && fwcVar2.availability_remains <= 0) {
            y15Var.setVisibility(0);
            setRibbonColorKey(ave.vj);
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.setBackdrop(null);
            y15Var.b(rf6.M0(2131749842, null), true);
            return;
        }
        if (fwcVar2.auction) {
            y15Var.setVisibility(0);
            y15Var.setBackdrop(null);
            this.s0 = -1;
            y15Var.a(-2650077, -4227818);
            y15Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                y15Var.b(rf6.M0(2131750011, null), true);
                return;
            } else {
                y15Var.b(rf6.M0(2131750012, null), true);
                return;
            }
        }
        if (fwcVar2.is_new) {
            y15Var.setVisibility(0);
            setRibbonColorKey(ave.uj);
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.setBackdrop(null);
            y15Var.b(rf6.M0(2131749972, null), true);
            return;
        }
        if (fwcVar2.require_premium) {
            y15Var.setVisibility(0);
            y15Var.setBackdrop(null);
            this.s0 = -1;
            y15Var.a(-2650077, -4227818);
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.b(rf6.M0(2131750010, null), true);
            return;
        }
        if (!z) {
            y15Var.setBackdrop(null);
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.setVisibility(8);
            return;
        }
        y15Var.setVisibility(0);
        setRibbonColorKey(ave.uj);
        y15Var.setStrokeColor(0);
        this.t0 = false;
        y15Var.setBackdrop(null);
        y15Var.b(rf6.M0(2131750009, null), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[Catch: Exception -> 0x0163, TRY_ENTER, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f A[Catch: Exception -> 0x0163, TRY_ENTER, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9 A[Catch: Exception -> 0x0163, TRY_LEAVE, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        fwc fwcVar;
        TextView textView;
        y15 y15Var;
        ke keVar;
        etc etcVar;
        etc etcVar2;
        xg2 xg2Var;
        wf0 wf0Var;
        long n;
        TextView textView2;
        CharSequence text;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        if (isEnabled()) {
            accessibilityNodeInfo.addAction(16);
        }
        try {
            StringBuilder sb = new StringBuilder();
            String str = null;
            if (this.f0 == null) {
                etc etcVar3 = this.j0;
                if (etcVar3 != null && (fwcVar = etcVar3.gift) != null) {
                    if ((fwcVar instanceof nxc) && !TextUtils.isEmpty(fwcVar.title)) {
                        charSequence = this.j0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.M;
                        if (textView != null) {
                        }
                        y15Var = this.f;
                        if (y15Var != null) {
                        }
                        keVar = this.N;
                        if (keVar != null) {
                        }
                        etcVar = this.j0;
                        if (etcVar != null) {
                        }
                        etcVar2 = this.j0;
                        if (etcVar2 != null) {
                        }
                        xg2Var = this.r0;
                        if (xg2Var != null) {
                        }
                        accessibilityNodeInfo.setContentDescription(sb.toString());
                    }
                    charSequence = null;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.M;
                    if (textView != null) {
                    }
                    y15Var = this.f;
                    if (y15Var != null) {
                    }
                    keVar = this.N;
                    if (keVar != null) {
                    }
                    etcVar = this.j0;
                    if (etcVar != null) {
                    }
                    etcVar2 = this.j0;
                    if (etcVar2 != null) {
                    }
                    xg2Var = this.r0;
                    if (xg2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                fwc fwcVar2 = this.g0;
                if (fwcVar2 != null && (fwcVar2 instanceof nxc) && !TextUtils.isEmpty(fwcVar2.title)) {
                    charSequence = this.g0.title;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.M;
                    if (textView != null) {
                    }
                    y15Var = this.f;
                    if (y15Var != null) {
                    }
                    keVar = this.N;
                    if (keVar != null) {
                    }
                    etcVar = this.j0;
                    if (etcVar != null) {
                    }
                    etcVar2 = this.j0;
                    if (etcVar2 != null) {
                    }
                    xg2Var = this.r0;
                    if (xg2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                charSequence = null;
                if (TextUtils.isEmpty(charSequence)) {
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null) {
                }
                y15Var = this.f;
                if (y15Var != null) {
                }
                keVar = this.N;
                if (keVar != null) {
                }
                etcVar = this.j0;
                if (etcVar != null) {
                }
                etcVar2 = this.j0;
                if (etcVar2 != null) {
                }
                xg2Var = this.r0;
                if (xg2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = rf6.M0(2131750070, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                y15Var = this.f;
                if (y15Var != null && y15Var.getVisibility() == 0) {
                    text = y15Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                keVar = this.N;
                if (keVar != null && keVar.getVisibility() == 0 && (textView2 = this.P) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                etcVar = this.j0;
                if (etcVar != null && etcVar.unsaved) {
                    sb.append(", ");
                    sb.append(rf6.M0(2131750078, null));
                }
                etcVar2 = this.j0;
                if (etcVar2 != null && !(etcVar2.gift instanceof nxc) && !etcVar2.name_hidden && (wf0Var = this.n) != null && wf0Var.getVisibility() == 0) {
                    n = nth.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            s8d b2 = gg7.w1(i).b2(Long.valueOf(n));
                            if (b2 != null) {
                                str = iif.r(b2);
                            }
                        } else {
                            iqb O0 = gg7.w1(i).O0(Long.valueOf(-n));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(", ");
                            sb.append((CharSequence) str);
                        }
                    }
                }
                xg2Var = this.r0;
                if (xg2Var != null && xg2Var.a.q) {
                    accessibilityNodeInfo.setCheckable(true);
                    accessibilityNodeInfo.setChecked(true);
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            charSequence = null;
            if (TextUtils.isEmpty(charSequence)) {
            }
            sb.append(charSequence);
            textView = this.M;
            if (textView != null) {
                sb.append(", ");
                sb.append(textView.getText());
            }
            y15Var = this.f;
            if (y15Var != null) {
                text = y15Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            keVar = this.N;
            if (keVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            etcVar = this.j0;
            if (etcVar != null) {
                sb.append(", ");
                sb.append(rf6.M0(2131750078, null));
            }
            etcVar2 = this.j0;
            if (etcVar2 != null) {
                n = nth.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            xg2Var = this.r0;
            if (xg2Var != null) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(true);
            }
            accessibilityNodeInfo.setContentDescription(sb.toString());
        } catch (Exception unused) {
        }
    }

    public void setImageLayer(int i) {
        this.H.setLayerNum(i);
    }

    public void setImageSize(int i) {
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setLiftedOnGlass(boolean z) {
        this.a0 = z;
    }

    public void setRibbonColor(int i) {
        this.s0 = -1;
        y15 y15Var = this.f;
        y15Var.setColor(i);
        y15Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        y15 y15Var = this.f;
        y15Var.setVisibility(0);
        setRibbonColorKey(ave.uj);
        y15Var.setStrokeColor(0);
        this.t0 = false;
        y15Var.setBackdrop((twc) l0b.i(this.g0.attributes, twc.class));
        y15Var.b(rf6.a0(null, null, 2131750013, pm.p0(i, 0)), true);
    }

    @Override // tue
    public final void updateColors() {
        int u0;
        wf0 wf0Var;
        int u02;
        try {
            boolean o = ave.I.o();
            if (o != this.z0) {
                this.z0 = o;
                if (this.x0 != 0 && this.O != null && this.P != null && this.x != null) {
                    a();
                }
                TextView textView = this.Q;
                if (textView != null) {
                    textView.setTextColor(o ? -1333971 : -2722014);
                }
            }
            y15 y15Var = this.f;
            wue wueVar = this.b;
            if (y15Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    a25 a25Var = y15Var.a;
                    ((Paint) a25Var.b).setColor(ave.u0(i, wueVar));
                    a25Var.invalidateSelf();
                }
                if (this.t0) {
                    y15Var.setStrokeColor(ave.s(ave.u0(ave.X5, wueVar), ave.q1(0.04f, ave.u0(ave.A6, wueVar))));
                }
                y15Var.invalidate();
            }
            if (this.u0 && (wf0Var = this.n) != null && (u02 = ave.u0(ave.fk, wueVar)) != this.v0) {
                this.v0 = u02;
                wf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            u15 u15Var = this.e;
            if (u15Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && u15Var.m == iArr && (iArr[0] != (u0 = ave.u0(ave.vj, wueVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    u15Var.n = null;
                }
                u15Var.invalidateSelf();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
