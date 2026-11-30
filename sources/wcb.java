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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wcb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ wcb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jeb jebVar2 = this.b;
                if (jebVar2.L1 != null && jebVar2.D2 == null && jebVar2.j1 != null) {
                    ValueAnimator valueAnimator = jebVar2.F2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = jebVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(jebVar2.n.getWidth(), jebVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        jebVar2.j1.setAlpha(0.0f);
                        ydb ydbVar = jebVar2.Y0;
                        if (ydbVar != null) {
                            ydbVar.h0 = true;
                        }
                        ndb ndbVar = jebVar2.w1;
                        if (ndbVar != null) {
                            ndbVar.s0 = true;
                        }
                        jebVar2.n.draw(canvas);
                        ydb ydbVar2 = jebVar2.Y0;
                        if (ydbVar2 != null) {
                            ydbVar2.h0 = false;
                        }
                        ndb ndbVar2 = jebVar2.w1;
                        if (ndbVar2 != null) {
                            ndbVar2.s0 = false;
                        }
                        jebVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        jebVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        tdb tdbVar = new tdb(jebVar2, jebVar2.b, z2, canvas, (jebVar2.j1.getMeasuredWidth() / 2.0f) + f, (jebVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        jebVar2.D2 = tdbVar;
                        tdbVar.setOnTouchListener(new e02((byte) 27));
                        jebVar2.E2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        jebVar2.F2 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(jebVar2, b2));
                        jebVar2.F2.addListener(new ldb(jebVar2, (byte) 2));
                        jebVar2.F2.setStartDelay(80L);
                        jebVar2.F2.setDuration(z2 ? 320L : 450L);
                        jebVar2.F2.setInterpolator(z2 ? t43.i : t43.h);
                        jebVar2.F2.start();
                        jebVar2.n.addView(jebVar2.D2, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new tcb(jebVar2, (byte) 2));
                        break;
                    }
                }
                break;
            case 1:
                if (!jebVar.T1) {
                    jebVar.L();
                    break;
                }
                break;
            case 2:
                rab rabVar = jebVar.L1;
                if (rabVar != null && !jebVar.T1) {
                    rabVar.Y = !rabVar.Y;
                    ArrayList arrayList = rabVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((rab) obj).Y = jebVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(jebVar.L1.y);
                    rab rabVar2 = jebVar.L1;
                    boolean z3 = rabVar2.o0 != null;
                    if (jebVar.h0 == -1) {
                        jh5 jh5Var = jebVar.l1;
                        if (rabVar2.Y) {
                            M0 = sc6.M0((!isEmpty || z3) ? 2131744238 : 2131744106, null);
                        } else {
                            M0 = sc6.M0((!isEmpty || z3) ? 2131744237 : 2131744105, null);
                        }
                        boolean z4 = jebVar.l1.W;
                        if (jh5Var.getMeasuredWidth() < 0) {
                            jh5Var.H = M0;
                        } else {
                            gn gnVar = jh5Var.I;
                            if (!sc6.a0 && z4) {
                                z = true;
                            }
                            gnVar.t(M0, z, true);
                        }
                        jebVar.l1.w();
                    }
                    jebVar.f0(jebVar.L1.Y, true);
                    jebVar.Y0.b();
                    break;
                }
                break;
            case 3:
                boolean j = jebVar.Y0.j();
                jebVar.Y0.x(-9982, j);
                ((oh8) jebVar.k1.c).a(!j, true);
                break;
            case 4:
                if (jebVar.C0 != null && !jebVar.T1) {
                    String B = jebVar.B();
                    String E = jebVar.E();
                    if (B != null && !B.equals(E)) {
                        odb odbVar = jebVar.C0;
                        if (odbVar != null && odbVar.getCameraSession() != null) {
                            if (!jebVar.C0.isFrontface() || jebVar.C0.getCameraSession().hasFlashModes()) {
                                jebVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = jebVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    jebVar.u2 = indexOf;
                                    ce7.e1().edit().putInt("frontflash", jebVar.u2).apply();
                                }
                            }
                        }
                        jebVar.e0(E);
                        break;
                    }
                }
                break;
            case 5:
                odb odbVar2 = jebVar.C0;
                if (odbVar2 != null && jebVar.g0 == 0) {
                    odbVar2.toggleDual();
                    jebVar.G0.setValue(jebVar.C0.isDual());
                    jebVar.G0.setContentDescription(sc6.M0(jebVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    jebVar.m1.f(true);
                    ce7.e1().edit().putInt("storydualhint", 2).apply();
                    if (jebVar.n1.W) {
                        ce7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    jebVar.n1.f(true);
                    break;
                }
                break;
            case 6:
                if (jebVar.g0 == 0 && !jebVar.b2) {
                    odb odbVar3 = jebVar.C0;
                    if (odbVar3 != null && odbVar3.isDual()) {
                        jebVar.C0.toggleDual();
                    }
                    if (!jebVar.J0.e && !jebVar.B0.i()) {
                        jebVar.B0.o(jebVar.A0);
                        jebVar.J0.setSelected(jebVar.A0);
                        jebVar.H0.a(new kl2(jebVar.A0, false), true);
                        jebVar.H0.setSelected(true);
                        odb odbVar4 = jebVar.C0;
                        if (odbVar4 != null) {
                            odbVar4.recordHevc = !jebVar.B0.i();
                        }
                        wu4 wu4Var = jebVar.N0;
                        if (wu4Var != null) {
                            wu4Var.setMultipleOnClick(jebVar.B0.i());
                            jebVar.N0.setMaxCount(Math.min(10, jl2.b() - jebVar.B0.getFilledCount()));
                        }
                    }
                    jebVar.J0.a(!r0.e, true);
                    jebVar.m0(true);
                    break;
                }
                break;
            case 7:
                jebVar.B0.o(null);
                jebVar.B0.b();
                jebVar.J0.setSelected((jl2) null);
                odb odbVar5 = jebVar.C0;
                if (odbVar5 != null) {
                    odbVar5.recordHevc = !jebVar.B0.i();
                }
                jebVar.J0.a(false, true);
                jebVar.m0(true);
                wu4 wu4Var2 = jebVar.N0;
                if (wu4Var2 != null) {
                    wu4Var2.setMultipleOnClick(jebVar.B0.i());
                    jebVar.N0.setMaxCount(Math.min(10, jl2.b() - jebVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 8:
                jebVar.k0();
                break;
            case 9:
                odb odbVar6 = jebVar.C0;
                if (odbVar6 != null && !jebVar.T1 && !jebVar.Q1 && odbVar6.isInited() && jebVar.g0 == 0) {
                    jebVar.C0.switchCamera();
                    jebVar.P0.d(180.0f);
                    ce7.e1().edit().putBoolean("stories_camera", jebVar.C0.isFrontface()).apply();
                    boolean q0 = jebVar.q0();
                    nl4 nl4Var = jebVar.s;
                    if (!q0) {
                        nl4Var.d();
                        break;
                    } else {
                        nl4Var.c(null);
                        break;
                    }
                }
                break;
            case 10:
                jebVar.k0();
                break;
            case 11:
                rab rabVar3 = jebVar.L1;
                if (rabVar3 != null) {
                    rabVar3.f0 = true;
                    rabVar3.e0 = jebVar.N1;
                    jebVar.X();
                    rab rabVar4 = jebVar.L1;
                    if (rabVar4 != null && !rabVar4.b0) {
                        gl.e3(new tcb(jebVar, (byte) 23), 400L);
                        break;
                    }
                }
                break;
            case 12:
                if (jebVar.t2) {
                    jebVar.a0(true);
                    break;
                }
                break;
            case 13:
                jebVar.l0(-1, false, true);
                break;
            default:
                jebVar.l0(-1, false, true);
                break;
        }
    }
}
