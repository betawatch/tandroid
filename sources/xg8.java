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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xg8 {
    public final ug8 a;
    public final nd3 b;
    public byte c = 0;
    public byte d = 0;
    public an4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public xg8(nd3 nd3Var, ug8 ug8Var) {
        this.b = nd3Var;
        this.a = ug8Var;
    }

    public final void a(rfc rfcVar) {
        an4 an4Var;
        if (this.c != 1 || (an4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        an4Var.N = true;
        an4Var.d();
        hm.d3(new vf4(an4Var, rfcVar, (byte) 9), 100L);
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
        an4 an4Var = this.e;
        nd3 nd3Var = this.b;
        ug8 ug8Var = this.a;
        if (an4Var == null) {
            ug8Var.e0();
            nd3Var.j(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(ug8Var);
        z48 z48Var = new z48(ug8Var, (byte) 27);
        if (!an4Var.N) {
            an4Var.N = true;
            an4Var.d();
            qsa qsaVar = an4Var.G;
            if (qsaVar != null) {
                qsaVar.d();
                an4Var.H.d();
            }
            if (z3 && an4Var.h) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(r53.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(an4Var.j, (Property<zm4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(an4Var.j, (Property<zm4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(an4Var.j, (Property<zm4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new v5(an4Var, z48Var, (byte) 21));
                animatorSet.start();
            } else {
                an4Var.f(z48Var);
            }
        }
        nd3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        an4 an4Var = this.e;
        if (an4Var == null) {
            return null;
        }
        try {
            ImageView imageView = an4Var.n;
            if (imageView != null && imageView.getVisibility() == 0 && (an4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) an4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            yg8 yg8Var = an4Var.l;
            if (yg8Var == null || !yg8Var.isAvailable()) {
                return null;
            }
            return an4Var.l.getBitmap();
        } catch (Throwable th) {
            fd4.g(th, true);
            return null;
        }
    }

    public final void e() {
        an4 an4Var = this.e;
        if (an4Var != null) {
            an4Var.l();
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
            this.b.j(this, 0);
        }
    }

    public final yg8 i(Activity activity, Bitmap bitmap, boolean z) {
        nd3 nd3Var;
        float f;
        int i;
        byte b;
        if (this.c != 0) {
            w3d.g(this.c, "startFloating in state ");
            return null;
        }
        nd3 nd3Var2 = this.b;
        ArrayList arrayList = (ArrayList) nd3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xg8 xg8Var = (xg8) arrayList.get(size);
            if (xg8Var != this && xg8Var.g() && xg8Var.a.R() == this.a.R()) {
                xg8Var.b();
            }
        }
        final an4 an4Var = new an4(this, activity);
        this.e = an4Var;
        RectF rectF = new RectF();
        ug8 ug8Var = an4Var.b;
        boolean z2 = an4Var.d;
        if (z2) {
            float L = hm.L(126.0f);
            SharedPreferences sharedPreferences = (SharedPreferences) ci4.K(true).b;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? an4.p(f2, L) : (hm.q.x - L) - an4.n();
            float e = (f3 != -1.0f ? an4.e(f3, L) : an4.e(an4.n() + a.getCurrentActionBarHeight(), L)) + hm.m;
            rectF.set(p, e, p + L, L + e);
            an4Var.D = 1.0f;
            an4Var.C = 1.0f;
        } else {
            an4.k(rectF, ug8Var.T(), ug8Var.o0());
            an4Var.C = ((SharedPreferences) ci4.K(z2).b).getFloat("scale_factor", 1.0f);
            Point point = hm.q;
            an4Var.D = (Math.min(point.x, point.y) - (an4.n() * 2.0f)) / an4Var.i();
        }
        an4Var.A = (int) rectF.width();
        an4Var.B = (int) rectF.height();
        an4Var.E = rectF.left;
        an4Var.F = rectF.top - hm.m;
        int T = ug8Var.T();
        int o0 = ug8Var.o0();
        float f4 = ((T <= 0 || o0 <= 0) ? 0.5625f : ((float) o0) / ((float) T)) < 1.0f ? 0.6f : 0.45f;
        thc thcVar = an4Var.I;
        thcVar.q = f4;
        thcVar.a();
        qsa qsaVar = new qsa(an4Var, an4.W);
        rsa rsaVar = new rsa();
        rsaVar.a(0.75f);
        rsaVar.b(650.0f);
        qsaVar.m = rsaVar;
        final byte b3 = 0;
        qsaVar.a(new yt3() { // from class: sm4
            @Override // yt3
            public final void a(qsa qsaVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                an4 an4Var2 = an4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("x", f5).apply();
                        an4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("y", f5).apply();
                        an4Var2.a.b.d();
                        break;
                }
            }
        });
        an4Var.G = qsaVar;
        qsa qsaVar2 = new qsa(an4Var, an4.X);
        rsa rsaVar2 = new rsa();
        rsaVar2.a(0.75f);
        rsaVar2.b(650.0f);
        qsaVar2.m = rsaVar2;
        qsaVar2.a(new yt3() { // from class: sm4
            @Override // yt3
            public final void a(qsa qsaVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                an4 an4Var2 = an4Var;
                switch (b4) {
                    case 0:
                        ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("x", f5).apply();
                        an4Var2.a.b.d();
                        break;
                    default:
                        ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("y", f5).apply();
                        an4Var2.a.b.d();
                        break;
                }
            }
        });
        an4Var.H = qsaVar2;
        Activity activity2 = an4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new t43(an4Var, b2));
        an4Var.s = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        an4Var.s.setStylusScaleEnabled(false);
        an4Var.t = new tk3(activity2, new xm4(an4Var, scaledTouchSlop));
        an4Var.k = new tm4(an4Var, activity2, b2);
        zm4 zm4Var = new zm4(an4Var, activity2);
        an4Var.j = zm4Var;
        zm4Var.addView(an4Var.k, dve.c(-1.0f, -1));
        tm4 tm4Var = an4Var.k;
        if (z2) {
            tm4Var.setOutlineProvider(blc.a);
        } else {
            float L2 = hm.L(10.0f);
            yj yjVar = blc.a;
            tm4Var.setOutlineProvider(new zkc(0, L2));
            asb.h(brb.Xg, null, an4Var.k);
        }
        an4Var.k.setClipToOutline(true);
        ImageView imageView = new ImageView(activity2);
        an4Var.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        an4Var.n.setVisibility(8);
        an4Var.k.addView(an4Var.n, dve.c(-1.0f, -1));
        byte b4 = 3;
        if (z2) {
            ym4 ym4Var = new ym4(an4Var, activity2);
            an4Var.r = ym4Var;
            an4Var.k.addView(ym4Var, dve.c(-1.0f, -1));
            nd3Var = nd3Var2;
            f = -1.0f;
            i = -1;
        } else {
            thcVar.n = new a54(an4Var, b4);
            an4Var.o = new tm4(an4Var, activity2, b3);
            tm4 tm4Var2 = an4Var.o;
            Objects.requireNonNull(tm4Var2);
            an4Var.J = new v1a(new qi4(tm4Var2, b4), true);
            an4Var.o.setWillNotDraw(false);
            an4Var.o.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            an4Var.o.addView(view, dve.c(-1.0f, -1));
            int L3 = hm.L(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = brb.Yg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.s(imageView2, i2, null, mode);
            int i3 = brb.i6;
            nd3Var = nd3Var2;
            hg0 f0 = brb.f0(brb.w0(null, i3, false), 1, -1);
            wrb M = asb.M(i3);
            imageView2.setBackground(f0);
            asb.j(imageView2, f0, null, M, null);
            imageView2.setPadding(L3, L3, L3, L3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: qm4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b5 = b3;
                    an4 an4Var2 = an4Var;
                    switch (b5) {
                        case 0:
                            an4Var2.a.c(true, true);
                            break;
                        case 1:
                            xg8 xg8Var2 = an4Var2.a;
                            if (xg8Var2.c == 1) {
                                nd3 nd3Var3 = xg8Var2.b;
                                z48 z48Var = new z48(xg8Var2, (byte) 28);
                                if (nd3Var3.b && (launchActivity = (LaunchActivity) nd3Var3.f) != null && !hm.F1(launchActivity)) {
                                    z48Var.run();
                                    break;
                                } else {
                                    ((ArrayList) nd3Var3.d).add(z48Var);
                                    if (((LaunchActivity) nd3Var3.f) != null && !nd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) nd3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            an4Var2.r();
                            break;
                    }
                }
            });
            an4Var.o.addView(imageView2, dve.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            asb.s(imageView3, i2, null, mode);
            final byte b5 = 1;
            hg0 f02 = brb.f0(brb.w0(null, i3, false), 1, -1);
            wrb M2 = asb.M(i3);
            imageView3.setBackground(f02);
            asb.j(imageView3, f02, null, M2, null);
            imageView3.setPadding(L3, L3, L3, L3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: qm4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b5;
                    an4 an4Var2 = an4Var;
                    switch (b52) {
                        case 0:
                            an4Var2.a.c(true, true);
                            break;
                        case 1:
                            xg8 xg8Var2 = an4Var2.a;
                            if (xg8Var2.c == 1) {
                                nd3 nd3Var3 = xg8Var2.b;
                                z48 z48Var = new z48(xg8Var2, (byte) 28);
                                if (nd3Var3.b && (launchActivity = (LaunchActivity) nd3Var3.f) != null && !hm.F1(launchActivity)) {
                                    z48Var.run();
                                    break;
                                } else {
                                    ((ArrayList) nd3Var3.d).add(z48Var);
                                    if (((LaunchActivity) nd3Var3.f) != null && !nd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) nd3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            an4Var2.r();
                            break;
                    }
                }
            });
            an4Var.o.addView(imageView3, dve.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            an4Var.p = imageView4;
            asb.s(imageView4, i2, null, mode);
            asb.R(an4Var.p, brb.f0(brb.w0(null, i3, false), 1, -1), null, asb.M(i3), null);
            final byte b6 = 2;
            an4Var.p.setOnClickListener(new View.OnClickListener() { // from class: qm4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b52 = b6;
                    an4 an4Var2 = an4Var;
                    switch (b52) {
                        case 0:
                            an4Var2.a.c(true, true);
                            break;
                        case 1:
                            xg8 xg8Var2 = an4Var2.a;
                            if (xg8Var2.c == 1) {
                                nd3 nd3Var3 = xg8Var2.b;
                                z48 z48Var = new z48(xg8Var2, (byte) 28);
                                if (nd3Var3.b && (launchActivity = (LaunchActivity) nd3Var3.f) != null && !hm.F1(launchActivity)) {
                                    z48Var.run();
                                    break;
                                } else {
                                    ((ArrayList) nd3Var3.d).add(z48Var);
                                    if (((LaunchActivity) nd3Var3.f) != null && !nd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) nd3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            an4Var2.r();
                            break;
                    }
                }
            });
            an4Var.p.setVisibility(ug8Var.z0() ? 0 : 8);
            an4Var.o.addView(an4Var.p, dve.e(38, 38, 17));
            zc zcVar = new zc(an4Var, activity2);
            an4Var.q = zcVar;
            zcVar.setVisibility(ug8Var.z0() ? 0 : 8);
            f = -1.0f;
            i = -1;
            an4Var.o.addView(an4Var.q, dve.c(-1.0f, -1));
            an4Var.k.addView(an4Var.o, dve.c(-1.0f, -1));
        }
        View O = ug8Var.O();
        an4Var.m = O;
        if (O != null) {
            hm.B2(O);
            an4Var.k.addView(an4Var.m, 0, dve.c(f, i));
        } else {
            yg8 yg8Var = new yg8(activity2);
            an4Var.l = yg8Var;
            if (z2) {
                yg8Var.setScaleX(1.0166667f);
                an4Var.l.setScaleY(1.0166667f);
            }
            an4Var.k.addView(an4Var.l, 0, dve.c(-1.0f, -1));
        }
        if (bitmap != null && an4Var.l != null) {
            an4Var.n.setImageBitmap(bitmap);
            an4Var.n.setVisibility(0);
            an4Var.l.setFirstFrameCallback(new rm4(an4Var, (byte) 3));
        }
        an4Var.a();
        if (z) {
            an4Var.j.setAlpha(0.0f);
            an4Var.j.setScaleX(0.1f);
            an4Var.j.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(r53.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(an4Var.j, (Property<zm4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(an4Var.j, (Property<zm4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(an4Var.j, (Property<zm4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        an4Var.l();
        yg8 yg8Var2 = an4Var.l;
        this.c = b;
        nd3Var.d();
        return yg8Var2;
    }
}
