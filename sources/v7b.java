// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v7b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ v7b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.l0(-1, false, true);
                break;
            case 1:
                e9bVar.l0(-1, false, true);
                break;
            case 2:
                if (!e9bVar.W1) {
                    e9bVar.L();
                    break;
                }
                break;
            case 3:
                s5b s5bVar = e9bVar.O1;
                if (s5bVar != null && !e9bVar.W1) {
                    s5bVar.Y = !s5bVar.Y;
                    ArrayList arrayList = s5bVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((s5b) obj).Y = e9bVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(e9bVar.O1.y);
                    s5b s5bVar2 = e9bVar.O1;
                    boolean z = s5bVar2.o0 != null;
                    if (e9bVar.k0 == -1) {
                        yh5 yh5Var = e9bVar.o1;
                        if (s5bVar2.Y) {
                            M0 = md6.M0((!isEmpty || z) ? 2131743971 : 2131743821, null);
                        } else {
                            M0 = md6.M0((!isEmpty || z) ? 2131743970 : 2131743820, null);
                        }
                        yh5Var.w(M0, e9bVar.o1.c0);
                        e9bVar.o1.y();
                    }
                    e9bVar.f0(e9bVar.O1.Y, true);
                    e9bVar.b1.b();
                    break;
                }
                break;
            case 4:
                boolean j = e9bVar.b1.j();
                e9bVar.b1.x(-9982, j);
                ((bi8) e9bVar.n1.c).a(!j, true);
                break;
            case 5:
                if (e9bVar.F0 != null && !e9bVar.W1) {
                    String B = e9bVar.B();
                    String E = e9bVar.E();
                    if (B != null && !B.equals(E)) {
                        k8b k8bVar = e9bVar.F0;
                        if (k8bVar != null && k8bVar.getCameraSession() != null) {
                            if (!e9bVar.F0.isFrontface() || e9bVar.F0.getCameraSession().hasFlashModes()) {
                                e9bVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = e9bVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    e9bVar.x2 = indexOf;
                                    rd7.g1().edit().putInt("frontflash", e9bVar.x2).apply();
                                }
                            }
                        }
                        e9bVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                k8b k8bVar2 = e9bVar.F0;
                if (k8bVar2 != null && e9bVar.j0 == 0) {
                    k8bVar2.toggleDual();
                    e9bVar.J0.setValue(e9bVar.F0.isDual());
                    e9bVar.J0.setContentDescription(md6.M0(e9bVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    e9bVar.p1.f(true);
                    rd7.g1().edit().putInt("storydualhint", 2).apply();
                    if (e9bVar.q1.c0) {
                        rd7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    e9bVar.q1.f(true);
                    break;
                }
                break;
            case 7:
                if (e9bVar.j0 == 0 && !e9bVar.e2) {
                    k8b k8bVar3 = e9bVar.F0;
                    if (k8bVar3 != null && k8bVar3.isDual()) {
                        e9bVar.F0.toggleDual();
                    }
                    if (!e9bVar.M0.e && !e9bVar.E0.i()) {
                        e9bVar.E0.o(e9bVar.D0);
                        e9bVar.M0.setSelected(e9bVar.D0);
                        e9bVar.K0.a(new nk2(e9bVar.D0, false), true);
                        e9bVar.K0.setSelected(true);
                        k8b k8bVar4 = e9bVar.F0;
                        if (k8bVar4 != null) {
                            k8bVar4.recordHevc = !e9bVar.E0.i();
                        }
                        av4 av4Var = e9bVar.Q0;
                        if (av4Var != null) {
                            av4Var.setMultipleOnClick(e9bVar.E0.i());
                            e9bVar.Q0.setMaxCount(Math.min(10, mk2.b() - e9bVar.E0.getFilledCount()));
                        }
                    }
                    e9bVar.M0.a(!r0.e, true);
                    e9bVar.m0(true);
                    break;
                }
                break;
            case 8:
                e9bVar.E0.o(null);
                e9bVar.E0.b();
                e9bVar.M0.setSelected((mk2) null);
                k8b k8bVar5 = e9bVar.F0;
                if (k8bVar5 != null) {
                    k8bVar5.recordHevc = !e9bVar.E0.i();
                }
                e9bVar.M0.a(false, true);
                e9bVar.m0(true);
                av4 av4Var2 = e9bVar.Q0;
                if (av4Var2 != null) {
                    av4Var2.setMultipleOnClick(e9bVar.E0.i());
                    e9bVar.Q0.setMaxCount(Math.min(10, mk2.b() - e9bVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                e9bVar.k0();
                break;
            case 10:
                k8b k8bVar6 = e9bVar.F0;
                if (k8bVar6 != null && !e9bVar.W1 && !e9bVar.T1 && k8bVar6.isInited() && e9bVar.j0 == 0) {
                    e9bVar.F0.switchCamera();
                    e9bVar.S0.d(180.0f);
                    rd7.g1().edit().putBoolean("stories_camera", e9bVar.F0.isFrontface()).apply();
                    boolean q0 = e9bVar.q0();
                    dl4 dl4Var = e9bVar.s;
                    if (!q0) {
                        dl4Var.d();
                        break;
                    } else {
                        dl4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                e9bVar.k0();
                break;
            case 12:
                s5b s5bVar3 = e9bVar.O1;
                if (s5bVar3 != null) {
                    s5bVar3.f0 = true;
                    s5bVar3.e0 = e9bVar.Q1;
                    e9bVar.X();
                    s5b s5bVar4 = e9bVar.O1;
                    if (s5bVar4 != null && !s5bVar4.b0) {
                        pm.i3(new n7b(e9bVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (e9bVar.w2) {
                    e9bVar.a0(true);
                    break;
                }
                break;
            default:
                e9b e9bVar2 = this.b;
                if (e9bVar2.O1 != null && e9bVar2.H2 == null && e9bVar2.m1 != null) {
                    ValueAnimator valueAnimator = e9bVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = e9bVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(e9bVar2.n.getWidth(), e9bVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        e9bVar2.m1.setAlpha(0.0f);
                        u8b u8bVar = e9bVar2.b1;
                        if (u8bVar != null) {
                            u8bVar.k0 = true;
                        }
                        j8b j8bVar = e9bVar2.z1;
                        if (j8bVar != null) {
                            j8bVar.m0 = true;
                        }
                        e9bVar2.n.draw(canvas);
                        u8b u8bVar2 = e9bVar2.b1;
                        if (u8bVar2 != null) {
                            u8bVar2.k0 = false;
                        }
                        j8b j8bVar2 = e9bVar2.z1;
                        if (j8bVar2 != null) {
                            j8bVar2.m0 = false;
                        }
                        e9bVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        e9bVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        p8b p8bVar = new p8b(e9bVar2, e9bVar2.b, z2, canvas, (e9bVar2.m1.getMeasuredWidth() / 2.0f) + f, (e9bVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        e9bVar2.H2 = p8bVar;
                        p8bVar.setOnTouchListener(new a42((byte) 23));
                        e9bVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        e9bVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new zh1(e9bVar2, b2));
                        e9bVar2.J2.addListener(new h8b(e9bVar2, (byte) 2));
                        e9bVar2.J2.setStartDelay(80L);
                        e9bVar2.J2.setDuration(z2 ? 320L : 450L);
                        e9bVar2.J2.setInterpolator(z2 ? q33.i : q33.h);
                        e9bVar2.J2.start();
                        e9bVar2.n.addView(e9bVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new n7b(e9bVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
