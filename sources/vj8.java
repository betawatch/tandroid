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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class vj8 {
    public final sj8 a;
    public final gd3 b;
    public byte c = 0;
    public byte d = 0;
    public do4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public vj8(gd3 gd3Var, sj8 sj8Var) {
        this.b = gd3Var;
        this.a = sj8Var;
    }

    public final void a(yjf yjfVar) {
        do4 do4Var;
        if (this.c != 1 || (do4Var = this.e) == null) {
            return;
        }
        this.e = null;
        this.c = (byte) 0;
        do4Var.O = true;
        do4Var.d();
        pm.i3(new hh4(do4Var, yjfVar, (byte) 16), 100L);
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
        do4 do4Var = this.e;
        gd3 gd3Var = this.b;
        sj8 sj8Var = this.a;
        if (do4Var == null) {
            sj8Var.f0();
            gd3Var.g(this, b);
            return;
        }
        this.e = null;
        boolean z3 = z && b == 1;
        Objects.requireNonNull(sj8Var);
        ke8 ke8Var = new ke8(sj8Var, (byte) 17);
        if (!do4Var.O) {
            do4Var.O = true;
            do4Var.d();
            ata ataVar = do4Var.H;
            if (ataVar != null) {
                ataVar.d();
                do4Var.I.d();
            }
            if (z3 && do4Var.i) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(t43.f);
                animatorSet.playTogether(ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.SCALE_Y, 0.1f));
                animatorSet.addListener(new w5((Object) do4Var, (Object) ke8Var, (byte) 23));
                animatorSet.start();
            } else {
                do4Var.f(ke8Var);
            }
        }
        gd3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        do4 do4Var = this.e;
        if (do4Var == null) {
            return null;
        }
        try {
            ImageView imageView = do4Var.o;
            if (imageView != null && imageView.getVisibility() == 0 && (do4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) do4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap.copy(bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888, false);
            }
            wj8 wj8Var = do4Var.m;
            if (wj8Var == null || !wj8Var.isAvailable()) {
                return null;
            }
            return do4Var.m.getBitmap();
        } catch (Throwable th) {
            qe4.g(th, true);
            return null;
        }
    }

    public final void e() {
        do4 do4Var = this.e;
        if (do4Var != null) {
            do4Var.l();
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

    public final wj8 i(Activity activity, Bitmap bitmap, boolean z) {
        gd3 gd3Var;
        sj8 sj8Var;
        int i;
        float f;
        byte b;
        if (this.c != 0) {
            scg.f(this.c, "startFloating in state ");
            return null;
        }
        gd3 gd3Var2 = this.b;
        ArrayList arrayList = (ArrayList) gd3Var2.c;
        final byte b2 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vj8 vj8Var = (vj8) arrayList.get(size);
            if (vj8Var != this && vj8Var.g() && vj8Var.a.S() == this.a.S()) {
                vj8Var.b();
            }
        }
        final do4 do4Var = new do4(this, activity);
        this.e = do4Var;
        RectF rectF = new RectF();
        sj8 sj8Var2 = do4Var.b;
        boolean z2 = do4Var.d;
        if (z2) {
            float M = pm.M(126.0f);
            SharedPreferences sharedPreferences = ao4.c(true).a;
            float f2 = sharedPreferences.getFloat("x", -1.0f);
            float f3 = sharedPreferences.getFloat("y", -1.0f);
            float p = f2 != -1.0f ? do4.p(f2, M) : (pm.q.x - M) - do4.n();
            float e = (f3 != -1.0f ? do4.e(f3, M) : do4.e(do4.n() + a.getCurrentActionBarHeight(), M)) + pm.m;
            rectF.set(p, e, p + M, M + e);
            do4Var.E = 1.0f;
            do4Var.D = 1.0f;
        } else {
            do4.k(rectF, sj8Var2.X(), sj8Var2.m0());
            do4Var.D = ao4.c(z2).a.getFloat("scale_factor", 1.0f);
            Point point = pm.q;
            do4Var.E = (Math.min(point.x, point.y) - (do4.n() * 2.0f)) / do4Var.i();
        }
        do4Var.B = (int) rectF.width();
        do4Var.C = (int) rectF.height();
        do4Var.F = rectF.left;
        do4Var.G = rectF.top - pm.m;
        int X = sj8Var2.X();
        int m0 = sj8Var2.m0();
        float f4 = ((X <= 0 || m0 <= 0) ? 0.5625f : ((float) m0) / ((float) X)) < 1.0f ? 0.6f : 0.45f;
        imf imfVar = do4Var.J;
        imfVar.q = f4;
        imfVar.a();
        ata ataVar = new ata(do4Var, do4.X);
        bta btaVar = new bta();
        btaVar.a(0.75f);
        btaVar.b(650.0f);
        ataVar.m = btaVar;
        final byte b3 = 0;
        ataVar.a(new pu3() { // from class: un4
            @Override // pu3
            public final void a(ata ataVar2, boolean z3, float f5, float f6) {
                byte b4 = b3;
                do4 do4Var2 = do4Var;
                switch (b4) {
                    case 0:
                        ao4.c(do4Var2.d).a.edit().putFloat("x", f5).apply();
                        do4Var2.a.b.d();
                        break;
                    default:
                        ao4.c(do4Var2.d).a.edit().putFloat("y", f5).apply();
                        do4Var2.a.b.d();
                        break;
                }
            }
        });
        do4Var.H = ataVar;
        ata ataVar2 = new ata(do4Var, do4.Y);
        bta btaVar2 = new bta();
        btaVar2.a(0.75f);
        btaVar2.b(650.0f);
        ataVar2.m = btaVar2;
        ataVar2.a(new pu3() { // from class: un4
            @Override // pu3
            public final void a(ata ataVar22, boolean z3, float f5, float f6) {
                byte b4 = b2;
                do4 do4Var2 = do4Var;
                switch (b4) {
                    case 0:
                        ao4.c(do4Var2.d).a.edit().putFloat("x", f5).apply();
                        do4Var2.a.b.d();
                        break;
                    default:
                        ao4.c(do4Var2.d).a.edit().putFloat("y", f5).apply();
                        do4Var2.a.b.d();
                        break;
                }
            }
        });
        do4Var.I = ataVar2;
        Activity activity2 = do4Var.c;
        int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new v33(do4Var, b2));
        do4Var.t = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        do4Var.t.setStylusScaleEnabled(false);
        do4Var.u = new b93(activity2, new zn4(do4Var, scaledTouchSlop));
        do4Var.l = new vn4(do4Var, activity2, b2);
        co4 co4Var = new co4(do4Var, activity2);
        do4Var.k = co4Var;
        co4Var.addView(do4Var.l, g2i.c(-1.0f, -1));
        vn4 vn4Var = do4Var.l;
        if (z2) {
            vn4Var.setOutlineProvider(yqf.a);
        } else {
            float M2 = pm.M(10.0f);
            jk jkVar = yqf.a;
            vn4Var.setOutlineProvider(new wqf(0, M2));
            bwe.h(ave.Pg, null, do4Var.l);
        }
        vn4 vn4Var2 = do4Var.l;
        boolean z3 = do4Var.e;
        vn4Var2.setClipToOutline(!z3);
        ImageView imageView = new ImageView(activity2);
        do4Var.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        do4Var.o.setVisibility(8);
        do4Var.l.addView(do4Var.o, g2i.c(-1.0f, -1));
        if (z2) {
            bo4 bo4Var = new bo4(do4Var, activity2);
            do4Var.s = bo4Var;
            do4Var.l.addView(bo4Var, g2i.c(-1.0f, -1));
            gd3Var = gd3Var2;
            f = -1.0f;
            sj8Var = sj8Var2;
            i = -1;
        } else {
            imfVar.n = new ej4(do4Var, b2);
            do4Var.p = new vn4(do4Var, activity2, b3);
            vn4 vn4Var3 = do4Var.p;
            Objects.requireNonNull(vn4Var3);
            do4Var.K = new d3a(new lj4(vn4Var3, (byte) 5), true);
            do4Var.p.setWillNotDraw(false);
            do4Var.p.setAlpha(0.0f);
            View view = new View(activity2);
            view.setBackgroundColor(1275068416);
            do4Var.p.addView(view, g2i.c(-1.0f, -1));
            int M3 = pm.M(8.0f);
            ImageView imageView2 = new ImageView(activity2);
            imageView2.setImageResource(R.drawable.pip_video_close);
            int i2 = ave.Qg;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView2, i2, null, mode);
            gd3Var = gd3Var2;
            int i3 = ave.c6;
            sj8Var = sj8Var2;
            rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
            xve M4 = bwe.M(i3);
            imageView2.setBackground(d0);
            bwe.j(imageView2, d0, null, M4, null);
            imageView2.setPadding(M3, M3, M3, M3);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: sn4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b4 = b3;
                    do4 do4Var2 = do4Var;
                    switch (b4) {
                        case 0:
                            do4Var2.a.c(true, true);
                            break;
                        case 1:
                            vj8 vj8Var2 = do4Var2.a;
                            if (vj8Var2.c == 1) {
                                gd3 gd3Var3 = vj8Var2.b;
                                ke8 ke8Var = new ke8(vj8Var2, (byte) 18);
                                if (gd3Var3.b && (launchActivity = (LaunchActivity) gd3Var3.f) != null && !pm.J1(launchActivity)) {
                                    ke8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) gd3Var3.d).add(ke8Var);
                                    if (((LaunchActivity) gd3Var3.f) != null && !gd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) gd3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            do4Var2.r();
                            break;
                    }
                }
            });
            do4Var.p.addView(imageView2, g2i.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView3 = new ImageView(activity2);
            imageView3.setImageResource(R.drawable.pip_video_expand);
            bwe.s(imageView3, i2, null, mode);
            final byte b4 = 1;
            rq9 d02 = ave.d0(ave.v0(null, i3, false), 1, -1);
            xve M5 = bwe.M(i3);
            imageView3.setBackground(d02);
            bwe.j(imageView3, d02, null, M5, null);
            imageView3.setPadding(M3, M3, M3, M3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: sn4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b4;
                    do4 do4Var2 = do4Var;
                    switch (b42) {
                        case 0:
                            do4Var2.a.c(true, true);
                            break;
                        case 1:
                            vj8 vj8Var2 = do4Var2.a;
                            if (vj8Var2.c == 1) {
                                gd3 gd3Var3 = vj8Var2.b;
                                ke8 ke8Var = new ke8(vj8Var2, (byte) 18);
                                if (gd3Var3.b && (launchActivity = (LaunchActivity) gd3Var3.f) != null && !pm.J1(launchActivity)) {
                                    ke8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) gd3Var3.d).add(ke8Var);
                                    if (((LaunchActivity) gd3Var3.f) != null && !gd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) gd3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            do4Var2.r();
                            break;
                    }
                }
            });
            do4Var.p.addView(imageView3, g2i.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
            ImageView imageView4 = new ImageView(activity2);
            do4Var.q = imageView4;
            bwe.s(imageView4, i2, null, mode);
            bwe.R(do4Var.q, ave.d0(ave.v0(null, i3, false), 1, -1), null, bwe.M(i3), null);
            final byte b5 = 2;
            do4Var.q.setOnClickListener(new View.OnClickListener() { // from class: sn4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaunchActivity launchActivity;
                    byte b42 = b5;
                    do4 do4Var2 = do4Var;
                    switch (b42) {
                        case 0:
                            do4Var2.a.c(true, true);
                            break;
                        case 1:
                            vj8 vj8Var2 = do4Var2.a;
                            if (vj8Var2.c == 1) {
                                gd3 gd3Var3 = vj8Var2.b;
                                ke8 ke8Var = new ke8(vj8Var2, (byte) 18);
                                if (gd3Var3.b && (launchActivity = (LaunchActivity) gd3Var3.f) != null && !pm.J1(launchActivity)) {
                                    ke8Var.run();
                                    break;
                                } else {
                                    ((ArrayList) gd3Var3.d).add(ke8Var);
                                    if (((LaunchActivity) gd3Var3.f) != null && !gd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) gd3Var3.f).getClass());
                                            intent.addFlags(TLObject.FLAG_28);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            break;
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            do4Var2.r();
                            break;
                    }
                }
            });
            do4Var.q.setVisibility(sj8Var.y0() ? 0 : 8);
            do4Var.p.addView(do4Var.q, g2i.e(38, 38, 17));
            bd bdVar = new bd(do4Var, activity2);
            do4Var.r = bdVar;
            bdVar.setVisibility(sj8Var.y0() ? 0 : 8);
            i = -1;
            f = -1.0f;
            do4Var.p.addView(do4Var.r, g2i.c(-1.0f, -1));
            do4Var.l.addView(do4Var.p, g2i.c(-1.0f, -1));
        }
        View O = sj8Var.O();
        do4Var.n = O;
        if (O != null) {
            pm.F2(O);
            do4Var.l.addView(do4Var.n, 0, g2i.c(f, i));
        } else {
            wj8 wj8Var = new wj8(activity2);
            do4Var.m = wj8Var;
            if (z2 && !z3) {
                wj8Var.setScaleX(1.0166667f);
                do4Var.m.setScaleY(1.0166667f);
            }
            do4Var.l.addView(do4Var.m, 0, g2i.c(-1.0f, -1));
        }
        byte b6 = 3;
        if (bitmap != null && do4Var.m != null) {
            do4Var.o.setImageBitmap(bitmap);
            do4Var.o.setVisibility(0);
            do4Var.m.setFirstFrameCallback(new tn4(do4Var, b6));
        }
        do4Var.a();
        if (z) {
            do4Var.k.setAlpha(0.0f);
            do4Var.k.setScaleX(0.1f);
            do4Var.k.setScaleY(0.1f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(t43.f);
            b = 1;
            animatorSet.playTogether(ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(do4Var.k, (Property<co4, Float>) View.SCALE_Y, 1.0f));
            animatorSet.start();
        } else {
            b = 1;
        }
        do4Var.l();
        wj8 wj8Var2 = do4Var.m;
        this.c = b;
        gd3Var.d();
        return wj8Var2;
    }
}
