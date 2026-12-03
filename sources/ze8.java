// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ze8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        llc llcVar;
        int i2;
        Bitmap bitmap;
        Bitmap bitmap2;
        d51 d51Var;
        s87 s87Var;
        db7 b;
        gi8 gi8Var;
        byte b2 = 3;
        byte b3 = 2;
        char c = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.e();
                photoViewer.o2(0);
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.J1.a()) {
                    photoViewer2.o2(0);
                    break;
                } else {
                    Activity activity = photoViewer2.E;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.w2, activity);
                        alertDialog$Builder.a.U = of6.M0(2131751362, "DiscardChanges");
                        alertDialog$Builder.a.S = of6.M0(R.string.AppName, "AppName");
                        alertDialog$Builder.j(of6.M0(2131747545, "OK"), new ff8(photoViewer2));
                        alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
                        photoViewer2.b2(alertDialog$Builder);
                        break;
                    }
                }
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer3.e8 = photoViewer3.g8;
                photoViewer3.O();
                photoViewer3.h2(false);
                photoViewer3.x1(2);
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                Object obj = photoViewer4.g7.get(photoViewer4.O4);
                if (obj instanceof ds6) {
                    ((ds6) obj).s = photoViewer4.l0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                s87 s87Var2 = photoViewer5.S4;
                if (s87Var2 != null && s87Var2.q4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof bw1) {
                        ((bw1) eVar).Y9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.z(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        k11.t(context, Uri.parse(str), true, false, false, null, null, false, yg7.s1(photoViewer5.U).l4.K2.f, false, false);
                        break;
                    }
                }
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                photoViewer6.u5.m(false, true);
                photoViewer6.v5.m(false, true);
                photoViewer6.o2(0);
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.e9;
                photoViewer7.u5.m(false, true);
                photoViewer7.v5.m(false, true);
                photoViewer7.e();
                photoViewer7.o2(0);
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer8.F1(false, 0, 0, false, false, false);
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                photoViewer9.o2(5);
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.e9;
                photoViewer10.y();
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.e9;
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.g7.size() && (photoViewer11.g7.get(photoViewer11.O4) instanceof ks6)) {
                    ks6 ks6Var = (ks6) photoViewer11.g7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String x0 = PhotoViewer.x0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.c(new ee7((Object) photoViewer11, (Object) x0, (Object) ks6Var, time, (byte) 28));
                    break;
                }
                break;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.e9;
                if (!photoViewer12.K0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.i1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ((ek5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final ek5 ek5Var = new ek5(photoViewer12.E, 3);
                        ek5Var.q(true);
                        ek5Var.u(of6.M0(2131751166, null));
                        ek5Var.h = ek5.a(ek5Var.getText(), ek5Var.getTextPaint());
                        ek5Var.setPadding(ol.M(6.0f), 0, ol.M(6.0f), 0);
                        ek5Var.o(0.0f, 22.0f);
                        ek5Var.r0 = new Runnable() { // from class: xe8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                ek5 ek5Var2 = ek5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b5) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.e9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(ek5Var2);
                                            break;
                                        }
                                        break;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.e9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(ek5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(ek5Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(ek5Var, sye.e(-1, ds7.d3, 83));
                        photoViewer12.i1.add(ek5Var);
                        ek5Var.w();
                    }
                    photoViewer12.J2();
                    photoViewer12.P2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.O0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            break;
                        }
                    }
                    Object obj3 = photoViewer12.g7.get(photoViewer12.O4);
                    if (obj3 instanceof ds6) {
                        ((ds6) obj3).s = photoViewer12.l0();
                        break;
                    }
                }
                break;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.e9;
                boolean U0 = photoViewer13.U0();
                boolean z = !U0;
                int i4 = photoViewer13.O4;
                if (i4 >= 0 && i4 < photoViewer13.g7.size()) {
                    Object obj4 = photoViewer13.g7.get(photoViewer13.O4);
                    if (obj4 instanceof ks6) {
                        ((ks6) obj4).O = Boolean.valueOf(z);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        lka.d1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        gi8 gi8Var2 = photoViewer13.d;
                        if (gi8Var2 != null) {
                            gi8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.U0(), true);
                photoViewer13.Y7.animate().alpha(photoViewer13.U0() ? 0.45f : 1.0f).start();
                if (photoViewer13.U0() && (llcVar = photoViewer13.G2) != null) {
                    llcVar.f0();
                }
                photoViewer13.f0.invalidate();
                if (photoViewer13.i1 == null) {
                    photoViewer13.i1 = new ArrayList();
                }
                if (photoViewer13.j1 == null) {
                    photoViewer13.j1 = new ArrayList();
                }
                ArrayList arrayList2 = photoViewer13.i1;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj5 = arrayList2.get(i5);
                    i5++;
                    ((ek5) obj5).f(true);
                }
                final ek5 ek5Var2 = new ek5(photoViewer13.E, 3);
                ek5Var2.u(ol.T2(of6.M0(photoViewer13.U0() ? 2131748579 : 2131748578, null)));
                ek5Var2.setPadding(ol.M(6.0f), 0, ol.M(6.0f), ol.M(6.0f));
                ek5Var2.o(0.0f, 28.0f);
                final char c2 = c == true ? 1 : 0;
                ek5Var2.r0 = new Runnable() { // from class: xe8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = c2;
                        ek5 ek5Var22 = ek5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b5) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.e9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(ek5Var22);
                                    break;
                                }
                                break;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.e9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(ek5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(ek5Var22);
                                    break;
                                }
                                break;
                        }
                    }
                };
                photoViewer13.f0.addView(ek5Var2, sye.e(-1, ds7.d3, 83));
                photoViewer13.i1.add(ek5Var2);
                photoViewer13.j1.add(ek5Var2);
                ek5Var2.w();
                break;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.e9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.z(true, false);
                    break;
                }
                break;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.e9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.z(true, false);
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.e9;
                if (!photoViewer16.B7) {
                    uh8 uh8Var = photoViewer16.s5;
                    if (!uh8Var.R && uh8Var.o0 != 1 && (i2 = photoViewer16.O4) >= 0 && i2 < photoViewer16.g7.size() && !photoViewer16.o5.W) {
                        ds6 ds6Var = (ds6) photoViewer16.g7.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(ds6Var.i);
                        boolean z2 = !isEmpty;
                        uh8 uh8Var2 = photoViewer16.s5;
                        byte b5 = uh8Var2.o0;
                        if (b5 != 0) {
                            if (b5 != 2) {
                                photoViewer16.o5.l();
                                photoViewer16.o5.getThanosEffect();
                                e9b e9bVar = photoViewer16.o5;
                                e9bVar.M = false;
                                e9bVar.F = null;
                                ImageReceiver imageReceiver = photoViewer16.B4;
                                if (isEmpty || (bitmap = e9bVar.L) == null) {
                                    bitmap = e9bVar.J;
                                }
                                imageReceiver.f0(bitmap);
                                photoViewer16.s5.setCutOutState(true);
                                photoViewer16.g2(false, true);
                                photoViewer16.e();
                                break;
                            } else {
                                uh8Var2.setCutOutState(true);
                                photoViewer16.g2(false, true);
                                photoViewer16.o5.g();
                                photoViewer16.f0.invalidate();
                                break;
                            }
                        } else {
                            uh8Var2.setCancelState(true);
                            e9b e9bVar2 = photoViewer16.o5;
                            o62 o62Var = new o62(photoViewer16, z2, ds6Var, b2);
                            e9bVar2.getClass();
                            e9bVar2.setOnClickListener(new v29(e9bVar2, o62Var, (byte) 25));
                            TextView textView = e9bVar2.N;
                            textView.setText(of6.M0(2131745390, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(j63.h).start();
                            ValueAnimator valueAnimator = e9bVar2.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            e9bVar2.R = e9bVar2.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            e9bVar2.O = ofFloat;
                            ofFloat.addUpdateListener(new cja(e9bVar2, (byte) 16));
                            e9bVar2.O.setRepeatCount(-1);
                            e9bVar2.O.setRepeatMode(1);
                            e9bVar2.O.setDuration(2400L);
                            e9bVar2.O.setInterpolator(new LinearInterpolator());
                            e9bVar2.O.start();
                            photoViewer16.f0.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.e9;
                photoViewer17.u5.m(true, true);
                photoViewer17.v5.m(false, true);
                e9b e9bVar3 = photoViewer17.o5;
                if (e9bVar3 != null) {
                    e9bVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                ih8 ih8Var = photoViewer17.O1;
                if (ih8Var != null) {
                    ih8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.e9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                e9b e9bVar4 = photoViewer18.o5;
                if (e9bVar4 != null) {
                    e9bVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                ih8 ih8Var2 = photoViewer18.O1;
                if (ih8Var2 != null) {
                    ih8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.e9;
                ih8 ih8Var3 = photoViewer19.O1;
                if (ih8Var3 != null) {
                    afc afcVar = ih8Var3.b;
                    if (afcVar.a()) {
                        afcVar.c();
                        break;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((ds6) photoViewer19.g7.get(photoViewer19.O4)).i);
                e9b e9bVar5 = photoViewer19.o5;
                if (e9bVar5 != null && !e9bVar5.H) {
                    e9bVar5.M = false;
                    e9bVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = e9bVar5.L) == null) {
                    bitmap2 = e9bVar5.J;
                }
                imageReceiver2.f0(bitmap2);
                e9b e9bVar6 = photoViewer19.o5;
                if (e9bVar6 == null || !e9bVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
                break;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.e9;
                if (photoViewer20.o5 != null) {
                    photoViewer20.x5.m(!r14.u0, true);
                    photoViewer20.o5.setOutlineVisible((!photoViewer20.x5.u0 || photoViewer20.u5.u0 || photoViewer20.v5.u0) ? false : true);
                    break;
                }
                break;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.e9;
                bw1 bw1Var = photoViewer21.k4;
                if (bw1Var != null && (s87Var = bw1Var.H5) != null && s87Var.p5() && !ne2.z(photoViewer21.U, 24, s87.B0(photoViewer21.k4.H5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.y5) == null) {
                        b = db7.b(photoViewer21.k4.H5.k.suggested_post);
                    }
                    if (!b3b.R(photoViewer21.U, b.a)) {
                        bw1 bw1Var2 = photoViewer21.k4;
                        if (bw1Var2 != null) {
                            bw1Var2.wc(b);
                            break;
                        }
                    }
                }
                if (!photoViewer21.V1.o()) {
                    bw1 bw1Var3 = photoViewer21.k4;
                    if (bw1Var3 == null || !bw1Var3.W7() || ((d51Var = photoViewer21.k4.Y1) != null && d51Var.L2 != null)) {
                        photoViewer21.F1(true, 0, 0, false, false, false);
                        break;
                    } else {
                        photoViewer21.i2();
                        break;
                    }
                } else {
                    un unVar = photoViewer21.V1.w;
                    float f = -photoViewer21.X1;
                    photoViewer21.X1 = f;
                    ol.B3(f, unVar, null);
                    vx0.E.a();
                    if (!yg7.s1(photoViewer21.U).L3() && yg7.s1(photoViewer21.U).l4.r1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.f0);
                        break;
                    }
                }
                break;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.e9;
                photoViewer22.a.a(false, true);
                break;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.e9;
                if (photoViewer23.E != null && (gi8Var = photoViewer23.d) != null) {
                    gi8Var.W();
                    photoViewer23.z(true, false);
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.e9;
                photoViewer24.l();
                if (!photoViewer24.K0()) {
                    if (photoViewer24.s1) {
                        if (photoViewer24.q8) {
                            TextureView textureView = photoViewer24.C2;
                            if (textureView instanceof kkc) {
                                kkc kkcVar = (kkc) textureView;
                                if (kkcVar.getVideoWidth() <= 0 || kkcVar.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer24.o2(1);
                    break;
                }
                break;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.e9;
                photoViewer25.L(-90.0f, false, null);
                break;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.e9;
                photoViewer26.K();
                break;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.e9;
                photoViewer27.l();
                if (!photoViewer27.K0()) {
                    if (photoViewer27.s1) {
                        if (photoViewer27.q8) {
                            TextureView textureView2 = photoViewer27.C2;
                            if (textureView2 instanceof kkc) {
                                kkc kkcVar2 = (kkc) textureView2;
                                if (kkcVar2.getVideoWidth() <= 0 || kkcVar2.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer27.o2(3);
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.e9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.l();
                    if (!photoViewer28.K0()) {
                        if (photoViewer28.s1) {
                            if (photoViewer28.q8) {
                                TextureView textureView3 = photoViewer28.C2;
                                if (textureView3 instanceof kkc) {
                                    kkc kkcVar3 = (kkc) textureView3;
                                    if (kkcVar3.getVideoWidth() <= 0 || kkcVar3.getVideoHeight() <= 0) {
                                    }
                                }
                            }
                        }
                        photoViewer28.o2(2);
                        break;
                    }
                }
                break;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.e9;
                if (photoViewer29.o6 == null) {
                    ye8 ye8Var = new ye8(photoViewer29, b3);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer29.L(stateOrientation, photoViewer29.D1.b.getStateMirror(), ye8Var);
                        break;
                    } else {
                        ye8Var.run();
                        break;
                    }
                }
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.e9;
                if (photoViewer30.t4 == 1) {
                    a63 a63Var = photoViewer30.D1.b;
                    m53 m53Var = a63Var.H;
                    if (m53Var.a.isInProgress() || m53Var.h || a63Var.a.f0) {
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                break;
        }
    }
}
