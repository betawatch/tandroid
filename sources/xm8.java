// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.Property;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xm8 {
    public final um8 a;
    public final we3 b;
    public byte c = 0;
    public byte d = 0;
    public oq4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public xm8(we3 we3Var, um8 um8Var) {
        this.b = we3Var;
        this.a = um8Var;
    }

    public final void a(d8f d8fVar) {
        oq4 oq4Var;
        if (this.c != 1 || (oq4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        oq4Var.O = true;
        oq4Var.d();
        nm.i3(new mj4(oq4Var, d8fVar, (byte) 16), 100L);
        this.b.d();
    }

    public final void b() {
        c(true, false);
    }

    public final void c(boolean z, boolean z2) {
        byte b = this.c;
        if (b == 3) {
            return;
        }
        this.c = (byte) 3;
        this.f = z2;
        oq4 oq4Var = this.e;
        we3 we3Var = this.b;
        um8 um8Var = this.a;
        if (oq4Var == null) {
            um8Var.U();
            we3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(um8Var);
        hh8 hh8Var = new hh8(um8Var, (byte) 18);
        if (!oq4Var.O) {
            oq4Var.O = true;
            oq4Var.d();
            xxa xxaVar = oq4Var.H;
            if (xxaVar != null) {
                xxaVar.d();
                oq4Var.I.d();
            }
            if (z3 && oq4Var.i) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(h63.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(oq4Var.k, (Property<nq4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(oq4Var.k, (Property<nq4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(oq4Var.k, (Property<nq4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new u5((Object) oq4Var, (Object) hh8Var, (byte) 23));
                animatorSet.start();
            } else {
                oq4Var.f(hh8Var);
            }
        }
        we3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        oq4 oq4Var = this.e;
        if (oq4Var == null) {
            return null;
        }
        try {
            ImageView imageView = oq4Var.o;
            if (imageView != null && imageView.getVisibility() == 0 && (oq4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) oq4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            ym8 ym8Var = oq4Var.m;
            if (ym8Var == null || !ym8Var.isAvailable()) {
                return null;
            }
            return oq4Var.m.getBitmap();
        } catch (Throwable th) {
            tg4.g(th, true);
            return null;
        }
    }

    public final void e() {
        oq4 oq4Var = this.e;
        if (oq4Var != null) {
            oq4Var.l();
        }
        this.b.d();
    }

    public final boolean f() {
        return this.c != 3;
    }

    public final boolean g() {
        if (this.e == null) {
            return false;
        }
        byte b = this.c;
        return b == 1 || (b == 2 && this.d == 1);
    }

    public final void h() {
        byte b = this.c;
        if (b == 3) {
            return;
        }
        if (b != 0) {
            b();
        } else {
            this.c = (byte) 3;
            this.b.g(this, 0);
        }
    }

    public final ym8 i(Activity activity, Bitmap bitmap, boolean z) {
        we3 we3Var;
        float f;
        int i;
        int i2;
        byte b;
        if (this.c != 0) {
            i1g.f(this.c, "startFloating in state ");
            return null;
        }
        we3 we3Var2 = this.b;
        ArrayList arrayList = (ArrayList) we3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xm8 xm8Var = (xm8) arrayList.get(size);
            if (xm8Var != this && xm8Var.g() && xm8Var.a.J() == this.a.J()) {
                xm8Var.b();
            }
        }
        final oq4 oq4Var = new oq4(this, activity);
        this.e = oq4Var;
        RectF rectF = new RectF();
        um8 um8Var = oq4Var.b;
        boolean z2 = oq4Var.d;
        if (z2) {
            float M = nm.M(126.0f);
            SharedPreferences sharedPreferences = lq4.c(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? oq4.p(f2, M) : (nm.q.x - M) - oq4.n();
            float e = (f3 != -1.0f ? oq4.e(f3, M) : oq4.e(oq4.n() + a.getCurrentActionBarHeight(), M)) + nm.m;
            rectF.set(p, e, p + M, M + e);
            oq4Var.E = 1.0f;
            oq4Var.D = 1.0f;
        } else {
            oq4.k(rectF, um8Var.L(), um8Var.Z());
            oq4Var.D = lq4.c(z2).a.getFloat("scale_factor", 1.0f);
            Point point = nm.q;
            oq4Var.E = (Math.min(point.x, point.y) - (oq4.n() * 2.0f)) / oq4Var.i();
        }
        oq4Var.B = (int) rectF.width();
        oq4Var.C = (int) rectF.height();
        oq4Var.F = rectF.left;
        oq4Var.G = rectF.top - nm.m;
        int L = um8Var.L();
        int Z = um8Var.Z();
        float f4 = ((L <= 0 || Z <= 0) ? 0.5625f : ((float) Z) / ((float) L)) < 1.0f ? 0.6f : 0.45f;
        jaf jafVar = oq4Var.J;
        jafVar.q = f4;
        jafVar.a();
        xxa xxaVar = new xxa(oq4Var, oq4.X);
        yxa yxaVar = new yxa();
        yxaVar.a(0.75f);
        yxaVar.b(650.0f);
        xxaVar.m = yxaVar;
        final byte b3 = 0;
        xxaVar.a(new ew3() { // from class: fq4
            @Override // ew3
            public final void a(xxa xxaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                oq4 oq4Var2 = oq4Var;
                switch (b4) {
                    case 0:
                        lq4.c(oq4Var2.d).a.edit().putFloat("x", f5).apply();
                        oq4Var2.a.b.d();
                        break;
                    default:
                        lq4.c(oq4Var2.d).a.edit().putFloat("y", f5).apply();
                        oq4Var2.a.b.d();
                        break;
                }
            }
        });
        oq4Var.H = xxaVar;
        xxa xxaVar2 = new xxa(oq4Var, oq4.Y);
        yxa yxaVar2 = new yxa();
        yxaVar2.a(0.75f);
        yxaVar2.b(650.0f);
        xxaVar2.m = yxaVar2;
        xxaVar2.a(new ew3() { // from class: fq4
            @Override // ew3
            public final void a(xxa xxaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                oq4 oq4Var2 = oq4Var;
                switch (b4) {
                    case 0:
                        lq4.c(oq4Var2.d).a.edit().putFloat("x", f5).apply();
                        oq4Var2.a.b.d();
                        break;
                    default:
                        lq4.c(oq4Var2.d).a.edit().putFloat("y", f5).apply();
                        oq4Var2.a.b.d();
                        break;
                }
            }
        });
        oq4Var.I = xxaVar2;
        Activity activity2 = oq4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new j53(oq4Var, b2));
        oq4Var.t = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        oq4Var.t.setStylusScaleEnabled(false);
        oq4Var.u = new yd3(activity2, new kq4(oq4Var, scaledTouchSlop));
        oq4Var.l = new gq4(oq4Var, activity2, b2);
        nq4 nq4Var = new nq4(oq4Var, activity2);
        oq4Var.k = nq4Var;
        nq4Var.addView(oq4Var.l, nqh.c(-1.0f, -1));
        gq4 gq4Var = oq4Var.l;
        if (z2) {
            gq4Var.setOutlineProvider(xef.a);
        } else {
            float M2 = nm.M(10.0f);
            hk hkVar = xef.a;
            gq4Var.setOutlineProvider(new vef(0, M2));
            cke.h(aje.Pg, null, oq4Var.l);
        }
        gq4 gq4Var2 = oq4Var.l;
        boolean z3 = oq4Var.e;
        gq4Var2.setClipToOutline(!z3);
        ImageView imageView = new ImageView(activity2);
        oq4Var.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        byte b4 = 8;
        oq4Var.o.setVisibility(8);
        oq4Var.l.addView(oq4Var.o, nqh.c(-1.0f, -1));
        if (z2) {
            mq4 mq4Var = new mq4(oq4Var, activity2);
            oq4Var.s = mq4Var;
            oq4Var.l.addView(mq4Var, nqh.c(-1.0f, -1));
            we3Var = we3Var2;
            f = -1.0f;
            i = -1;
        } else {
            jafVar.n = new ae3((Object) oq4Var, (byte) 6);
            oq4Var.p = new gq4(oq4Var, activity2, b3);
            gq4 gq4Var3 = oq4Var.p;
            Objects.requireNonNull(gq4Var3);
            oq4Var.K = new j7a(new zk4(gq4Var3, b4), true);
            oq4Var.p.setWillNotDraw(false);
            oq4Var.p.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            oq4Var.p.addView(view, nqh.c(-1.0f, -1));
            int M3 = nm.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i3 = aje.Qg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.s(imageView2, i3, null, mode);
            int i4 = aje.c6;
            we3Var = we3Var2;
            wu9 d0 = aje.d0(aje.v0(null, i4, false), 1, -1);
            yje M4 = cke.M(i4);
            imageView2.setBackground(d0);
            cke.j(imageView2, d0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            final byte b5 = 0;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: dq4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b6 = b5;
                    oq4 oq4Var2 = oq4Var;
                    switch (b6) {
                        case 0:
                            oq4Var2.a.c(true, true);
                            break;
                        case 1:
                            xm8 xm8Var2 = oq4Var2.a;
                            if (xm8Var2.c == 1) {
                                we3 we3Var3 = xm8Var2.b;
                                hh8 hh8Var = new hh8(xm8Var2, (byte) 19);
                                if (we3Var3.b && (launchActivity = (LaunchActivity) we3Var3.f) != null && !nm.J1(launchActivity)) {
                                    hh8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) we3Var3.d).add(hh8Var);
                                    if (((LaunchActivity) we3Var3.f) != null && !we3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) we3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            oq4Var2.r();
                            break;
                    }
                }
            });
            oq4Var.p.addView(imageView2, nqh.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            cke.s(imageView3, i3, null, mode);
            final byte b6 = 1;
            wu9 d02 = aje.d0(aje.v0(null, i4, false), 1, -1);
            yje M5 = cke.M(i4);
            imageView3.setBackground(d02);
            cke.j(imageView3, d02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: dq4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b62 = b6;
                    oq4 oq4Var2 = oq4Var;
                    switch (b62) {
                        case 0:
                            oq4Var2.a.c(true, true);
                            break;
                        case 1:
                            xm8 xm8Var2 = oq4Var2.a;
                            if (xm8Var2.c == 1) {
                                we3 we3Var3 = xm8Var2.b;
                                hh8 hh8Var = new hh8(xm8Var2, (byte) 19);
                                if (we3Var3.b && (launchActivity = (LaunchActivity) we3Var3.f) != null && !nm.J1(launchActivity)) {
                                    hh8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) we3Var3.d).add(hh8Var);
                                    if (((LaunchActivity) we3Var3.f) != null && !we3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) we3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            oq4Var2.r();
                            break;
                    }
                }
            });
            oq4Var.p.addView(imageView3, nqh.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            oq4Var.q = imageView4;
            cke.s(imageView4, i3, null, mode);
            cke.R(oq4Var.q, aje.d0(aje.v0(null, i4, false), 1, -1), null, cke.M(i4), null);
            final byte b7 = 2;
            oq4Var.q.setOnClickListener(new View.OnClickListener() { // from class: dq4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b62 = b7;
                    oq4 oq4Var2 = oq4Var;
                    switch (b62) {
                        case 0:
                            oq4Var2.a.c(true, true);
                            break;
                        case 1:
                            xm8 xm8Var2 = oq4Var2.a;
                            if (xm8Var2.c == 1) {
                                we3 we3Var3 = xm8Var2.b;
                                hh8 hh8Var = new hh8(xm8Var2, (byte) 19);
                                if (we3Var3.b && (launchActivity = (LaunchActivity) we3Var3.f) != null && !nm.J1(launchActivity)) {
                                    hh8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) we3Var3.d).add(hh8Var);
                                    if (((LaunchActivity) we3Var3.f) != null && !we3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) we3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            oq4Var2.r();
                            break;
                    }
                }
            });
            oq4Var.q.setVisibility(um8Var.k0() ? 0 : 8);
            oq4Var.p.addView(oq4Var.q, nqh.e(38, 38, 17));
            zc zcVar = new zc(oq4Var, activity2);
            oq4Var.r = zcVar;
            zcVar.setVisibility(um8Var.k0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            oq4Var.p.addView(oq4Var.r, nqh.c(-1.0f, -1));
            oq4Var.l.addView(oq4Var.p, nqh.c(-1.0f, -1));
        }
        View G = um8Var.G();
        oq4Var.n = G;
        if (G != null) {
            nm.F2(G);
            gq4 gq4Var4 = oq4Var.l;
            View view2 = oq4Var.n;
            FrameLayout.LayoutParams c = nqh.c(f, i);
            i2 = 0;
            gq4Var4.addView(view2, 0, c);
        } else {
            ym8 ym8Var = new ym8(activity2);
            oq4Var.m = ym8Var;
            if (z2 && !z3) {
                ym8Var.setScaleX(1.0166667f);
                oq4Var.m.setScaleY(1.0166667f);
            }
            i2 = 0;
            oq4Var.l.addView(oq4Var.m, 0, nqh.c(-1.0f, -1));
        }
        byte b8 = 3;
        if (bitmap != null && oq4Var.m != null) {
            oq4Var.o.setImageBitmap(bitmap);
            oq4Var.o.setVisibility(i2);
            oq4Var.m.setFirstFrameCallback(new eq4(oq4Var, b8));
        }
        oq4Var.a();
        if (z) {
            oq4Var.k.setAlpha(0.0f);
            oq4Var.k.setScaleX(0.1f);
            oq4Var.k.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(h63.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(oq4Var.k, (Property<nq4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(oq4Var.k, (Property<nq4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(oq4Var.k, (Property<nq4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        oq4Var.l();
        ym8 ym8Var2 = oq4Var.m;
        this.c = b;
        we3Var.d();
        return ym8Var2;
    }
}
