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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class w85 extends FrameLayout implements e8c {
    public static final int[] A0 = {-2781403, -3635939};
    public final yg0 H;
    public FrameLayout.LayoutParams I;
    public final e29 J;
    public final e29 K;
    public final TextView L;
    public final TextView M;
    public final me N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public uhb R;
    public boolean S;
    public float T;
    public z4c U;
    public z4c V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final h8c b;
    public boolean b0;
    public final rva c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final t85 e;
    public final io e0;
    public final x85 f;
    public v75 f0;
    public TL_stars.StarGift g0;
    public final le0 h;
    public boolean h0;
    public boolean i0;
    public TL_stars.SavedStarGift j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final yg0 n;
    public boolean n0;
    public v75 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public fl2 r0;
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

    public w85(int i, h8c h8cVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new io(this, 0L, 320L, m93.h);
        this.s0 = -1;
        this.z0 = l8c.I.o();
        this.a = i;
        this.b = h8cVar;
        anf.b(this, 0.04f, 1.5f);
        this.c = new rva(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        t85 t85Var = new t85(h8cVar, frameLayout, true);
        this.e = t85Var;
        frameLayout.setBackground(t85Var);
        addView(frameLayout, mgf.e(-1, -1, j38.D1));
        x85 x85Var = new x85(context);
        this.f = x85Var;
        addView(x85Var, mgf.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.H = yg0Var;
        yg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = mgf.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(yg0Var, d);
        e29 e29Var = new e29(3, h8cVar, context);
        this.J = e29Var;
        e29Var.setImageReceiver(yg0Var.getImageReceiver());
        frameLayout.addView(e29Var, mgf.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        e29 e29Var2 = new e29(4, h8cVar, context);
        this.K = e29Var2;
        e29Var2.setImageReceiver(yg0Var.getImageReceiver());
        frameLayout.addView(e29Var2, mgf.e(44, 44, 17));
        e29Var2.setAlpha(0.0f);
        e29Var2.setScaleX(0.3f);
        e29Var2.setScaleY(0.3f);
        e29Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        TextView m = j19.m(frameLayout, textView, mgf.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        n9c.X(m, i2, h8cVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, mgf.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 24, context, (Object) this);
        this.N = meVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(cn.o());
        textView2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(meVar, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        meVar.addView(wbVar, mgf.c(0.0f, 0));
        meVar.addView(textView2, mgf.e(-2, 26, 17));
        wbVar.setBackground(new b95(l8c.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(l8c.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, mgf.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new le0((h8c) null);
        yg0 yg0Var2 = new yg0(context);
        this.n = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(20.0f));
        yg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = mgf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(yg0Var2, d2);
        this.s = mgf.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = rl4.l(context, R.drawable.msg_limit_pin);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, mgf.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, mgf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, cn.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, mgf.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(cn.o());
        textView4.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, mgf.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        x85Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        if (savedStarGift == null) {
            return null;
        }
        TL_stars.StarGift starGift = savedStarGift.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) starGift;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(l8c.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = l8c.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new b95(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(l8c.Z(cn.M(10.0f), i));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.uj));
        hashSet.add(Integer.valueOf(l8c.vj));
        hashSet.add(Integer.valueOf(l8c.dk));
        hashSet.add(Integer.valueOf(l8c.fk));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(c76 c76Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        me meVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        yg0 yg0Var = this.n;
        yg0 yg0Var2 = this.H;
        t85 t85Var = this.e;
        x85 x85Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        me meVar2 = this.N;
        e29 e29Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? cn.M(63.0f) * f3 : 0.0f;
        t85Var.setBounds(0, 0, (int) f, (int) f2);
        t85Var.z = this.a0 ? f3 : 0.0f;
        t85Var.b(canvas2, f3);
        t85Var.z = 0.0f;
        t85Var.getPadding(rect);
        float Y1 = cn.Y1(f3, cn.M(80.0f), cn.M(120.0f));
        float f7 = f2 - M;
        yg0Var2.getImageReceiver().h0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        yg0Var2.getImageReceiver().g(canvas2);
        vj9 x = yg0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            c76Var.invalidate();
        }
        if (e29Var.getVisibility() != 0) {
            f4 = 1.0f;
            meVar = meVar2;
            f5 = 0.0f;
        } else {
            if (e29Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - e29Var.getMeasuredWidth()) / 2.0f, cn.V1(e29Var.getY(), (f7 - e29Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                meVar = meVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, e29Var.getWidth(), e29Var.getHeight(), (int) (e29Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                e29Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (yg0Var.getVisibility() == 0 && yg0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
                    yg0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (x85Var.getVisibility() == 0 || x85Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - cn.M(f4), cn.M(2.0f));
                    f6 = f4;
                    float V1 = cn.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-x85Var.getWidth(), f5);
                    x85Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.U == null) {
                        this.U = new z4c(tL_starGiftUnique.title, 20.0f, cn.o());
                    }
                    if (this.V == null) {
                        this.V = new z4c(xo6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    z4c z4cVar = this.U;
                    z4cVar.p = f - cn.M(8.0f);
                    float f8 = f6 - f3;
                    z4cVar.c((f - this.U.j()) / 2.0f, ((f2 - cn.M(40.0f)) - (this.U.h() / 2.0f)) + (cn.M(50.0f) * f8), f3, -1, canvas);
                    z4c z4cVar2 = this.V;
                    z4cVar2.p = f - cn.M(8.0f);
                    z4cVar2.c((f - this.V.j()) / 2.0f, (cn.M(50.0f) * f8) + ((f2 - cn.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
                    canvas2 = canvas;
                }
                if (meVar != null && meVar.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(meVar.getX(), meVar.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, meVar.getWidth(), meVar.getHeight(), (int) (meVar.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    meVar.draw(canvas2);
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
            meVar = meVar2;
            f5 = 0.0f;
        }
        imageView = imageView2;
        tL_starGiftUnique = uniqueStarGift;
        if (frameLayout.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (yg0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
            yg0Var.draw(canvas2);
            canvas2.restore();
        }
        if (x85Var.getVisibility() == 0) {
        }
        f6 = f4;
        if (tL_starGiftUnique != null) {
        }
        if (meVar != null) {
            canvas2.save();
            canvas2.translate(meVar.getX(), meVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, meVar.getWidth(), meVar.getHeight(), (int) (meVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            meVar.draw(canvas2);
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
            fl2 fl2Var = new fl2(21, null, getContext());
            this.r0 = fl2Var;
            fl2Var.b(-1, l8c.X5, l8c.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, mgf.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        TL_stars.SavedStarGift savedStarGift;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new u85(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.b0 || !this.d0 || this.m0 || (savedStarGift = this.j0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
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
        TL_stars.SavedStarGift savedStarGift;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        g((this.b0 || !z || this.m0 || (savedStarGift = this.j0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.f(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? cn.M(6.0f) : 0.0f).translationY(z ? cn.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(m93.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? cn.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? cn.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        e29 e29Var = this.K;
        if (z2) {
            e29Var.setVisibility(0);
            e29Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new u85(this, z, (byte) 0)).start();
        } else {
            e29Var.setVisibility(z ? 0 : 8);
            e29Var.setAlpha(z ? 1.0f : 0.0f);
            e29Var.setScaleX(z ? 1.0f : 0.3f);
            e29Var.setScaleY(z ? 1.0f : 0.3f);
        }
    }

    public TL_stars.StarGift getGift() {
        return this.g0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.g0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public v75 getPremiumTier() {
        return this.f0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        long j;
        boolean z6;
        TextView textView;
        byte b;
        boolean z7;
        uhb uhbVar = this.R;
        ColorFilter colorFilter = null;
        if (uhbVar != null) {
            uhbVar.run();
            this.R = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        t85 t85Var = this.e;
        t85Var.d(stargiftattributebackdrop);
        t85Var.e((TL_stars.starGiftAttributePattern) ygb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = A0;
        h8c h8cVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.h0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            t85Var.g(iArr);
        } else if (z7) {
            int i = l8c.vj;
            int[] iArr2 = {l8c.u0(i, h8cVar), l8c.u0(i, h8cVar)};
            this.w0 = iArr2;
            t85Var.g(iArr2);
        } else {
            t85Var.g(iArr);
        }
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        yg0 yg0Var = this.H;
        yg0Var.setTranslationY(0.0f);
        this.J.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? cn.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? cn.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.R0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 49;
        yg0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        yg0 yg0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                yg0Var2.setVisibility(0);
                yg0Var2.setLayoutParams(this.s);
                int u0 = l8c.u0(l8c.fk, h8cVar);
                this.v0 = u0;
                yg0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.u0 = true;
                yg0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.P;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.O;
                if (!z) {
                    textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                    textView3.setText(xo6.M0(2131749786, null));
                    int s = stargiftattributebackdrop != null ? l8c.s(stargiftattributebackdrop.center_color | (-16777216), l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = cn.M(13.0f);
                    int s2 = l8c.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(l8c.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = cn.M(10.0f);
                    int s3 = l8c.s(i7, 822083583);
                    imageView.setBackground(l8c.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(cn.M(8.0f), 0, cn.M(10.0f), 0);
                    int s4 = l8c.s(stargiftattributebackdrop.center_color | (-16777216), l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (z98.p(starGift)) {
                        kl klVar = kl.b;
                        pr2[] pr2VarArr = new pr2[1];
                        b = 0;
                        textView3.setText(djb.B1(djb.f1(true, "XTR " + ((Object) djb.P0(jl.j(starGift.getResellAmount(klVar).b, klVar).q(), 1.0f, ',')), 1.2f, pr2VarArr), true));
                        pr2 pr2Var = pr2VarArr[0];
                        if (pr2Var != null) {
                            float M3 = cn.M(0.5f);
                            pr2Var.r = 0.0f;
                            pr2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(djb.b1("XTR ".concat(xo6.E(starGift.getResellStars(), ','))));
                    }
                    this.x0 = b;
                    wbVar.setBackground(new b95(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(l8c.Z(cn.M(10.0f), s4));
                    textView2.setBackground(l8c.Z(cn.M(9.0f), s4));
                } else {
                    textView3.setPadding(cn.M(8.0f), 0, cn.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < pq7.v1(i5).r4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(xo6.M0(starGift.sold_out ? 2131750217 : 2131750218, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(l8c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? l8c.s(stargiftattributebackdrop.center_color | (-16777216), l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(xo6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(djb.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(l8c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? l8c.s(stargiftattributebackdrop.center_color | (-16777216), l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(xo6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(djb.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(l8c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? l8c.s(stargiftattributebackdrop.center_color | (-16777216), l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(xo6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(djb.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(l8c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? l8c.s(stargiftattributebackdrop.center_color | (-16777216), l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                me meVar = this.N;
                ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(103.0f);
                ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
                this.Q.setVisibility(8);
                this.o0 = null;
                this.f0 = null;
                this.g0 = starGift;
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
        yg0Var2.setColorFilter(colorFilter);
        this.u0 = false;
        yg0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.P;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        wb wbVar2 = this.O;
        if (!z) {
        }
        me meVar2 = this.N;
        ((ViewGroup.MarginLayoutParams) meVar2.getLayoutParams()).topMargin = cn.M(103.0f);
        ((FrameLayout.LayoutParams) meVar2.getLayoutParams()).gravity = 49;
        this.Q.setVisibility(8);
        this.o0 = null;
        this.f0 = null;
        this.g0 = starGift;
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

    public final boolean i(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        int i;
        byte b;
        byte b2;
        uhb uhbVar = this.R;
        if (uhbVar != null) {
            uhbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        t85 t85Var = this.e;
        t85Var.d(stargiftattributebackdrop);
        t85Var.e((TL_stars.starGiftAttributePattern) ygb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        t85Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        yg0 yg0Var = this.H;
        yg0Var.setTranslationY(0.0f);
        e29 e29Var = this.J;
        e29Var.L = true;
        e29Var.M = false;
        e29Var.invalidate();
        e29Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(l8c.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        e29 e29Var2 = this.K;
        e29Var2.L = true;
        e29Var2.M = false;
        e29Var2.invalidate();
        e29Var2.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(l8c.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        int i2 = savedStarGift.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i = -16777216;
            frameLayout.setBackground(l8c.I(cn.M(20.0f), l8c.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = cn.M(20.0f);
            int i3 = l8c.xi;
            h8c h8cVar = this.b;
            n9c.B(frameLayout, l8c.I(M, l8c.u0(i3, h8cVar)), n9c.M(i3), h8cVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        yg0Var.setLayoutParams(layoutParams);
        if (this.q0 == savedStarGift) {
            e29Var.setVisibility(0);
            e29Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(m93.h).withEndAction(new ln4(this, savedStarGift, (byte) 24)).start();
        } else {
            e29Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            e29Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            e29Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            e29Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        yg0 yg0Var2 = this.n;
        yg0Var2.setColorFilter(null);
        this.u0 = false;
        yg0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && savedStarGift.name_hidden) {
            yg0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            yg0Var2.setVisibility(0);
            sr2 a = xib.a(44, "anonymous");
            int M2 = cn.M(16.0f);
            int M3 = cn.M(16.0f);
            a.e = M2;
            a.f = M3;
            yg0Var2.setImageDrawable(a);
        } else {
            long n = km3.n(savedStarGift.from_id);
            le0 le0Var = this.h;
            if (n > 0) {
                TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(n));
                if (a2 != null) {
                    yg0Var2.setVisibility(0);
                    le0Var.q(a2);
                    yg0Var2.g(a2, le0Var);
                } else {
                    yg0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat N0 = pq7.v1(i4).N0(Long.valueOf(-n));
                if (N0 != null) {
                    yg0Var2.setVisibility(0);
                    le0Var.p(N0);
                    yg0Var2.g(N0, le0Var);
                } else {
                    yg0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        me meVar = this.N;
        TextView textView = this.P;
        if (stargiftattributebackdrop == null || savedStarGift.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = cn.M(12.0f);
                this.I.bottomMargin = cn.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.I;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(cn.M(8.0f), b, cn.M(8.0f), b);
                ax2.q(12.0f, 1, 2131749937, textView, null);
                b2 = b;
            } else {
                textView.setPadding(cn.M(8.0f), b, cn.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift = savedStarGift.gift;
                long j = starGift.stars;
                long j2 = savedStarGift.convert_stars;
                if (j2 <= 0) {
                    j2 = starGift.convert_stars;
                }
                String concat = "XTR ".concat(xo6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(djb.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new b95(1090519039));
                imageView.setBackground(l8c.Z(cn.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.I;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(cn.M(8.0f), 0, cn.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            pr2[] pr2VarArr = new pr2[1];
            boolean p = z98.p(savedStarGift.gift);
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            kl klVar = kl.b;
            if (p) {
                textView.setText(djb.B1(djb.f1(true, "XTR " + ((Object) djb.P0(jl.j(starGift2 == null ? 0L : starGift2.getResellAmount(klVar).b, klVar).q(), 1.0f, ',')), 1.2f, pr2VarArr), true));
            } else if (starGift2.resale_ton_only && km3.n(starGift2.owner_id) == hwc.h(i4).e()) {
                textView.setText(djb.B1(djb.f1(true, "XTR " + ((Object) djb.P0(savedStarGift.gift.getResellAmount(klVar).q(), 1.0f, ',')), 1.2f, pr2VarArr), true));
            } else {
                textView.setText(djb.c1("XTR ".concat(xo6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, pr2VarArr));
            }
            pr2 pr2Var = pr2VarArr[0];
            if (pr2Var != null) {
                float M4 = cn.M(0.5f);
                pr2Var.r = 0.0f;
                pr2Var.s = M4;
            }
            int s = l8c.s(stargiftattributebackdrop.center_color | i, l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | i));
            this.x0 = (byte) 0;
            wbVar.setBackground(new b95(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(l8c.Z(cn.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(79.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = savedStarGift;
        this.o0 = null;
        TL_stars.SavedStarGift savedStarGift2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = savedStarGift;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        d(savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift2 == savedStarGift);
        l();
        return savedStarGift2 == savedStarGift;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        yg0 yg0Var = this.H;
        if (document == null) {
            yg0Var.c();
            this.p0 = null;
        } else {
            if (this.p0 == document) {
                return;
            }
            this.p0 = document;
            TLRPC.PhotoSize y = ok4.y(document.thumbs, cn.M(100.0f), false, null, false);
            yg0Var.k(xz5.b(document), "80_80_nolimit_pcache", xz5.c(y, document), "80_80_nolimit_pcache", hw3.f(document, l8c.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) ygb.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            yg0 yg0Var = this.H;
            yg0Var.setColorFilter(colorMatrixColorFilter);
            yg0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                yg0Var.getImageReceiver().w0();
                vj9 x = yg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            yg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? xo6.M0(2131742543, null) : "#".concat(xo6.E(r2.num, ','));
                x85 x85Var = this.f;
                if (!z2) {
                    x85Var.b(M0, true);
                    return;
                }
                x85Var.getClass();
                x85Var.b = M0;
                x85Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        x85 x85Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    x85Var.setBackdrop(null);
                    x85Var.setVisibility(8);
                    return;
                }
                x85Var.setVisibility(0);
                setRibbonColorKey(l8c.uj);
                x85Var.setStrokeColor(0);
                this.t0 = false;
                x85Var.setBackdrop(null);
                x85Var.b(xo6.a0(null, null, 2131750014, cn.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            x85Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(l8c.uj);
                x85Var.setStrokeColor(0);
                this.t0 = false;
                x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                x85Var.b("#".concat(xo6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = l8c.X5;
            h8c h8cVar = this.b;
            int s = l8c.s(l8c.u0(i, h8cVar), l8c.q1(0.04f, l8c.u0(l8c.A6, h8cVar)));
            setRibbonColorKey(l8c.dk);
            x85Var.setStrokeColor(s);
            this.t0 = true;
            x85Var.setBackdrop(null);
            x85Var.b(xo6.M0(2131749967, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 == null) {
            v75 v75Var = this.f0;
            if (v75Var != null) {
                if (v75Var.b() <= 0) {
                    x85Var.setVisibility(8);
                    x85Var.setBackdrop(null);
                    x85Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                x85Var.setVisibility(0);
                x85Var.setBackdrop(null);
                this.s0 = -1;
                x85Var.a(-2535425, -8229377);
                x85Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = xo6.a0(null, null, 2131749350, Integer.valueOf(this.f0.b()));
                x85Var.b = a0;
                x85Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            x85Var.setVisibility(0);
            setRibbonColorKey(l8c.uj);
            x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.b("#".concat(xo6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && starGift2.availability_resale > 0) {
            x85Var.setVisibility(0);
            setRibbonColorKey(l8c.dk);
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.setBackdrop(null);
            x85Var.b(xo6.M0(2131749908, null), false);
            return;
        }
        if (this.i0) {
            x85Var.setVisibility(0);
            setRibbonColorKey(l8c.uj);
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            x85Var.b(xo6.a0(null, null, 2131750014, cn.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            x85Var.setVisibility(0);
            setRibbonColorKey(l8c.vj);
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.setBackdrop(null);
            x85Var.b(xo6.M0(2131749843, null), true);
            return;
        }
        if (starGift2.auction) {
            x85Var.setVisibility(0);
            x85Var.setBackdrop(null);
            this.s0 = -1;
            x85Var.a(-2650077, -4227818);
            x85Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                x85Var.b(xo6.M0(2131750012, null), true);
                return;
            } else {
                x85Var.b(xo6.M0(2131750013, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            x85Var.setVisibility(0);
            setRibbonColorKey(l8c.uj);
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.setBackdrop(null);
            x85Var.b(xo6.M0(2131749973, null), true);
            return;
        }
        if (starGift2.require_premium) {
            x85Var.setVisibility(0);
            x85Var.setBackdrop(null);
            this.s0 = -1;
            x85Var.a(-2650077, -4227818);
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.b(xo6.M0(2131750011, null), true);
            return;
        }
        if (!z) {
            x85Var.setBackdrop(null);
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.setVisibility(8);
            return;
        }
        x85Var.setVisibility(0);
        setRibbonColorKey(l8c.uj);
        x85Var.setStrokeColor(0);
        this.t0 = false;
        x85Var.setBackdrop(null);
        x85Var.b(xo6.M0(2131750010, null), true);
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
        TL_stars.StarGift starGift;
        TextView textView;
        x85 x85Var;
        me meVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        fl2 fl2Var;
        yg0 yg0Var;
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
                TL_stars.SavedStarGift savedStarGift3 = this.j0;
                if (savedStarGift3 != null && (starGift = savedStarGift3.gift) != null) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.title)) {
                        charSequence = this.j0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.M;
                        if (textView != null) {
                        }
                        x85Var = this.f;
                        if (x85Var != null) {
                        }
                        meVar = this.N;
                        if (meVar != null) {
                        }
                        savedStarGift = this.j0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.j0;
                        if (savedStarGift2 != null) {
                        }
                        fl2Var = this.r0;
                        if (fl2Var != null) {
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
                    x85Var = this.f;
                    if (x85Var != null) {
                    }
                    meVar = this.N;
                    if (meVar != null) {
                    }
                    savedStarGift = this.j0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.j0;
                    if (savedStarGift2 != null) {
                    }
                    fl2Var = this.r0;
                    if (fl2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                TL_stars.StarGift starGift2 = this.g0;
                if (starGift2 != null && (starGift2 instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift2.title)) {
                    charSequence = this.g0.title;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.M;
                    if (textView != null) {
                    }
                    x85Var = this.f;
                    if (x85Var != null) {
                    }
                    meVar = this.N;
                    if (meVar != null) {
                    }
                    savedStarGift = this.j0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.j0;
                    if (savedStarGift2 != null) {
                    }
                    fl2Var = this.r0;
                    if (fl2Var != null) {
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
                x85Var = this.f;
                if (x85Var != null) {
                }
                meVar = this.N;
                if (meVar != null) {
                }
                savedStarGift = this.j0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null) {
                }
                fl2Var = this.r0;
                if (fl2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = xo6.M0(2131750071, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                x85Var = this.f;
                if (x85Var != null && x85Var.getVisibility() == 0) {
                    text = x85Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                meVar = this.N;
                if (meVar != null && meVar.getVisibility() == 0 && (textView2 = this.P) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.j0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(xo6.M0(2131750079, null));
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (yg0Var = this.n) != null && yg0Var.getVisibility() == 0) {
                    n = km3.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(n));
                            if (a2 != null) {
                                str = uwc.r(a2);
                            }
                        } else {
                            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-n));
                            if (N0 != null) {
                                str = N0.title;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(", ");
                            sb.append((CharSequence) str);
                        }
                    }
                }
                fl2Var = this.r0;
                if (fl2Var != null && fl2Var.a.q) {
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
            x85Var = this.f;
            if (x85Var != null) {
                text = x85Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            meVar = this.N;
            if (meVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.j0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(xo6.M0(2131750079, null));
            }
            savedStarGift2 = this.j0;
            if (savedStarGift2 != null) {
                n = km3.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            fl2Var = this.r0;
            if (fl2Var != null) {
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
        x85 x85Var = this.f;
        x85Var.setColor(i);
        x85Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        x85 x85Var = this.f;
        x85Var.setVisibility(0);
        setRibbonColorKey(l8c.uj);
        x85Var.setStrokeColor(0);
        this.t0 = false;
        x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        x85Var.b(xo6.a0(null, null, 2131750014, cn.p0(i, 0)), true);
    }

    @Override // e8c
    public final void updateColors() {
        int u0;
        yg0 yg0Var;
        int u02;
        try {
            boolean o = l8c.I.o();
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
            x85 x85Var = this.f;
            h8c h8cVar = this.b;
            if (x85Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    z85 z85Var = x85Var.a;
                    ((Paint) z85Var.b).setColor(l8c.u0(i, h8cVar));
                    z85Var.invalidateSelf();
                }
                if (this.t0) {
                    x85Var.setStrokeColor(l8c.s(l8c.u0(l8c.X5, h8cVar), l8c.q1(0.04f, l8c.u0(l8c.A6, h8cVar))));
                }
                x85Var.invalidate();
            }
            if (this.u0 && (yg0Var = this.n) != null && (u02 = l8c.u0(l8c.fk, h8cVar)) != this.v0) {
                this.v0 = u02;
                yg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            t85 t85Var = this.e;
            if (t85Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && t85Var.m == iArr && (iArr[0] != (u0 = l8c.u0(l8c.vj, h8cVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    t85Var.n = null;
                }
                t85Var.invalidateSelf();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
