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
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zt8 {
    public final wt8 a;
    public final vg3 b;
    public byte c = 0;
    public byte d = 0;
    public nt4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public zt8(vg3 vg3Var, wt8 wt8Var) {
        this.b = vg3Var;
        this.a = wt8Var;
    }

    public final void a(yvc yvcVar) {
        nt4 nt4Var;
        if (this.c != 1 || (nt4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        nt4Var.O = true;
        nt4Var.d();
        cm.g3(new hm4(nt4Var, yvcVar, (byte) 15), 100L);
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
        nt4 nt4Var = this.e;
        vg3 vg3Var = this.b;
        wt8 wt8Var = this.a;
        if (nt4Var == null) {
            wt8Var.e0();
            vg3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(wt8Var);
        pr8 pr8Var = new pr8(wt8Var, (byte) 10);
        if (!nt4Var.O) {
            nt4Var.O = true;
            nt4Var.d();
            j7b j7bVar = nt4Var.H;
            if (j7bVar != null) {
                j7bVar.d();
                nt4Var.I.d();
            }
            if (z3 && nt4Var.i) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(i83.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5((Object) nt4Var, (Object) pr8Var, (byte) 23));
                animatorSet.start();
            } else {
                nt4Var.f(pr8Var);
            }
        }
        vg3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        nt4 nt4Var = this.e;
        if (nt4Var == null) {
            return null;
        }
        try {
            ImageView imageView = nt4Var.o;
            if (imageView != null && imageView.getVisibility() == 0 && (nt4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) nt4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            au8 au8Var = nt4Var.m;
            if (au8Var == null || !au8Var.isAvailable()) {
                return null;
            }
            return nt4Var.m.getBitmap();
        } catch (Throwable th) {
            pj4.g(th, true);
            return null;
        }
    }

    public final void e() {
        nt4 nt4Var = this.e;
        if (nt4Var != null) {
            nt4Var.l();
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

    public final au8 i(Activity activity, Bitmap bitmap, boolean z) {
        vg3 vg3Var;
        wt8 wt8Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            hpd.f(this.c, "startFloating in state ");
            return null;
        }
        vg3 vg3Var2 = this.b;
        ArrayList arrayList = (ArrayList) vg3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            zt8 zt8Var = (zt8) arrayList.get(size);
            if (zt8Var != this && zt8Var.g() && zt8Var.a.Q() == this.a.Q()) {
                zt8Var.b();
            }
        }
        final nt4 nt4Var = new nt4(this, activity);
        this.e = nt4Var;
        RectF rectF = new RectF();
        wt8 wt8Var2 = nt4Var.b;
        boolean z2 = nt4Var.d;
        if (z2) {
            float M = cm.M(126.0f);
            SharedPreferences sharedPreferences = kt4.b(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? nt4.p(f2, M) : (cm.q.x - M) - nt4.n();
            float e = (f3 != -1.0f ? nt4.e(f3, M) : nt4.e(nt4.n() + a.getCurrentActionBarHeight(), M)) + cm.m;
            rectF.set(p, e, p + M, M + e);
            nt4Var.E = 1.0f;
            nt4Var.D = 1.0f;
        } else {
            nt4.k(rectF, wt8Var2.V(), wt8Var2.i0());
            nt4Var.D = kt4.b(z2).a.getFloat("scale_factor", 1.0f);
            Point point = cm.q;
            nt4Var.E = (Math.min(point.x, point.y) - (nt4.n() * 2.0f)) / nt4Var.i();
        }
        nt4Var.B = (int) rectF.width();
        nt4Var.C = (int) rectF.height();
        nt4Var.F = rectF.left;
        nt4Var.G = rectF.top - cm.m;
        int V = wt8Var2.V();
        int i0 = wt8Var2.i0();
        float f4 = ((V <= 0 || i0 <= 0) ? 0.5625f : ((float) i0) / ((float) V)) < 1.0f ? 0.6f : 0.45f;
        iyc iycVar = nt4Var.J;
        iycVar.q = f4;
        iycVar.a();
        j7b j7bVar = new j7b(nt4Var, nt4.X);
        k7b k7bVar = new k7b();
        k7bVar.a(0.75f);
        k7bVar.b(650.0f);
        j7bVar.m = k7bVar;
        final byte b3 = 0;
        j7bVar.a(new dy3() { // from class: et4
            @Override // dy3
            public final void a(j7b j7bVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                nt4 nt4Var2 = nt4Var;
                switch (b4) {
                    case 0:
                        kt4.b(nt4Var2.d).a.edit().putFloat("x", f5).apply();
                        nt4Var2.a.b.d();
                        break;
                    default:
                        kt4.b(nt4Var2.d).a.edit().putFloat("y", f5).apply();
                        nt4Var2.a.b.d();
                        break;
                }
            }
        });
        nt4Var.H = j7bVar;
        j7b j7bVar2 = new j7b(nt4Var, nt4.Y);
        k7b k7bVar2 = new k7b();
        k7bVar2.a(0.75f);
        k7bVar2.b(650.0f);
        j7bVar2.m = k7bVar2;
        j7bVar2.a(new dy3() { // from class: et4
            @Override // dy3
            public final void a(j7b j7bVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                nt4 nt4Var2 = nt4Var;
                switch (b4) {
                    case 0:
                        kt4.b(nt4Var2.d).a.edit().putFloat("x", f5).apply();
                        nt4Var2.a.b.d();
                        break;
                    default:
                        kt4.b(nt4Var2.d).a.edit().putFloat("y", f5).apply();
                        nt4Var2.a.b.d();
                        break;
                }
            }
        });
        nt4Var.I = j7bVar2;
        Activity activity2 = nt4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new k73(nt4Var, b2));
        nt4Var.t = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        nt4Var.t.setStylusScaleEnabled(false);
        nt4Var.u = new kn4(activity2, new jt4(nt4Var, scaledTouchSlop));
        nt4Var.l = new ft4(nt4Var, activity2, b2);
        mt4 mt4Var = new mt4(nt4Var, activity2);
        nt4Var.k = mt4Var;
        mt4Var.addView(nt4Var.l, zdf.c(-1.0f, -1));
        ft4 ft4Var = nt4Var.l;
        if (z2) {
            ft4Var.setOutlineProvider(t2d.a);
        } else {
            float M2 = cm.M(10.0f);
            tj tjVar = t2d.a;
            ft4Var.setOutlineProvider(new r2d(0, M2));
            m7c.h(j6c.Pg, null, nt4Var.l);
        }
        ft4 ft4Var2 = nt4Var.l;
        boolean z3 = nt4Var.e;
        ft4Var2.setClipToOutline(!z3);
        ImageView imageView = new ImageView(activity2);
        nt4Var.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        nt4Var.o.setVisibility(8);
        nt4Var.l.addView(nt4Var.o, zdf.c(-1.0f, -1));
        byte b4 = 3;
        if (z2) {
            lt4 lt4Var = new lt4(nt4Var, activity2);
            nt4Var.s = lt4Var;
            nt4Var.l.addView(lt4Var, zdf.c(-1.0f, -1));
            vg3Var = vg3Var2;
            f = -1.0f;
            wt8Var = wt8Var2;
            i = -1;
        } else {
            iycVar.n = new ah3(nt4Var);
            nt4Var.p = new ft4(nt4Var, activity2, b3);
            ft4 ft4Var3 = nt4Var.p;
            Objects.requireNonNull(ft4Var3);
            nt4Var.K = new vfa(new cp4(ft4Var3, b4), true);
            nt4Var.p.setWillNotDraw(false);
            nt4Var.p.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            nt4Var.p.addView(view, zdf.c(-1.0f, -1));
            int M3 = cm.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = j6c.Qg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.s(imageView2, i2, null, mode);
            vg3Var = vg3Var2;
            int i3 = j6c.c6;
            wt8Var = wt8Var2;
            w2a c0 = j6c.c0(j6c.v0(null, i3, false), 1, -1);
            i7c M4 = m7c.M(i3);
            imageView2.setBackground(c0);
            m7c.j(imageView2, c0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: ct4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    nt4 nt4Var2 = nt4Var;
                    switch (b5) {
                        case 0:
                            nt4Var2.a.c(true, true);
                            break;
                        case 1:
                            zt8 zt8Var2 = nt4Var2.a;
                            if (zt8Var2.c == 1) {
                                vg3 vg3Var3 = zt8Var2.b;
                                pr8 pr8Var = new pr8(zt8Var2, (byte) 11);
                                if (vg3Var3.b && (launchActivity = (LaunchActivity) vg3Var3.f) != null && !cm.I1(launchActivity)) {
                                    pr8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) vg3Var3.d).add(pr8Var);
                                    if (((LaunchActivity) vg3Var3.f) != null && !vg3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) vg3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            nt4Var2.r();
                            break;
                    }
                }
            });
            nt4Var.p.addView(imageView2, zdf.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            m7c.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            w2a c02 = j6c.c0(j6c.v0(null, i3, false), 1, -1);
            i7c M5 = m7c.M(i3);
            imageView3.setBackground(c02);
            m7c.j(imageView3, c02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: ct4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    nt4 nt4Var2 = nt4Var;
                    switch (b52) {
                        case 0:
                            nt4Var2.a.c(true, true);
                            break;
                        case 1:
                            zt8 zt8Var2 = nt4Var2.a;
                            if (zt8Var2.c == 1) {
                                vg3 vg3Var3 = zt8Var2.b;
                                pr8 pr8Var = new pr8(zt8Var2, (byte) 11);
                                if (vg3Var3.b && (launchActivity = (LaunchActivity) vg3Var3.f) != null && !cm.I1(launchActivity)) {
                                    pr8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) vg3Var3.d).add(pr8Var);
                                    if (((LaunchActivity) vg3Var3.f) != null && !vg3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) vg3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            nt4Var2.r();
                            break;
                    }
                }
            });
            nt4Var.p.addView(imageView3, zdf.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            nt4Var.q = imageView4;
            m7c.s(imageView4, i2, null, mode);
            m7c.R(nt4Var.q, j6c.c0(j6c.v0(null, i3, false), 1, -1), null, m7c.M(i3), null);
            final byte b6 = 2;
            nt4Var.q.setOnClickListener(new View.OnClickListener() { // from class: ct4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    nt4 nt4Var2 = nt4Var;
                    switch (b52) {
                        case 0:
                            nt4Var2.a.c(true, true);
                            break;
                        case 1:
                            zt8 zt8Var2 = nt4Var2.a;
                            if (zt8Var2.c == 1) {
                                vg3 vg3Var3 = zt8Var2.b;
                                pr8 pr8Var = new pr8(zt8Var2, (byte) 11);
                                if (vg3Var3.b && (launchActivity = (LaunchActivity) vg3Var3.f) != null && !cm.I1(launchActivity)) {
                                    pr8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) vg3Var3.d).add(pr8Var);
                                    if (((LaunchActivity) vg3Var3.f) != null && !vg3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) vg3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            nt4Var2.r();
                            break;
                    }
                }
            });
            nt4Var.q.setVisibility(wt8Var.y0() ? 0 : 8);
            nt4Var.p.addView(nt4Var.q, zdf.e(38, 38, 17));
            dt1 dt1Var = new dt1(nt4Var, activity2);
            nt4Var.r = dt1Var;
            dt1Var.setVisibility(wt8Var.y0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            nt4Var.p.addView(nt4Var.r, zdf.c(-1.0f, -1));
            nt4Var.l.addView(nt4Var.p, zdf.c(-1.0f, -1));
        }
        View L = wt8Var.L();
        nt4Var.n = L;
        if (L != null) {
            cm.E2(L);
            nt4Var.l.addView(nt4Var.n, 0, zdf.c(f, i));
        } else {
            au8 au8Var = new au8(activity2);
            nt4Var.m = au8Var;
            if (z2 && !z3) {
                au8Var.setScaleX(1.0166667f);
                nt4Var.m.setScaleY(1.0166667f);
            }
            nt4Var.l.addView(nt4Var.m, 0, zdf.c(-1.0f, -1));
        }
        if (bitmap != null && nt4Var.m != null) {
            nt4Var.o.setImageBitmap(bitmap);
            nt4Var.o.setVisibility(0);
            nt4Var.m.setFirstFrameCallback(new dt4(nt4Var, (byte) 3));
        }
        nt4Var.a();
        if (z) {
            nt4Var.k.setAlpha(0.0f);
            nt4Var.k.setScaleX(0.1f);
            nt4Var.k.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(i83.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(nt4Var.k, (Property<mt4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        nt4Var.l();
        au8 au8Var2 = nt4Var.m;
        this.c = b;
        vg3Var.d();
        return au8Var2;
    }
}
