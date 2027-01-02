// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.Choreographer;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yx9 extends Dialog {
    public TextView H;
    public final st3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public ave P;
    public n57 Q;
    public xx9 R;
    public nb2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public jn9 X;
    public float Y;
    public float Z;
    public final Activity a;
    public l60 a0;
    public final ks5 b;
    public boolean b0;
    public final wx9 c;
    public rm1 c0;
    public nue d;
    public ge2 d0;
    public wr5 e;
    public final sx9 e0;
    public Bitmap f;
    public float f0;
    public boolean g0;
    public BitmapShader h;
    public bf h0;
    public ValueAnimator i0;
    public ValueAnimator j0;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public aof x;
    public yh5 y;

    public yx9(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = wr5.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        byte b = 0;
        this.e0 = new sx9(this, b);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        pm.T(getWindow());
        ks5 ks5Var = new ks5((byte) 24, activity, this);
        this.b = ks5Var;
        ks5Var.setOnClickListener(new tx9(this, b));
        wx9 wx9Var = new wx9(this, activity);
        this.c = wx9Var;
        wx9Var.setClipToPadding(false);
        ks5Var.addView(wx9Var, f2i.e(-1, -1, jq7.D1));
        ux9 ux9Var = new ux9(this, b);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ks5Var, ux9Var);
        if (yda.n0) {
            this.I = new st3();
        }
    }

    public final void a(boolean z, sx9 sx9Var) {
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.j0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        byte b = 0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z ? 1.0f : 0.0f);
        this.i0 = ofFloat;
        ofFloat.addUpdateListener(new y30(this, z, (byte) 8));
        this.i0.addListener(new ux((Object) this, z, (Object) sx9Var, (byte) 12));
        long j = (z || this.d0 != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.i0;
        q33 q33Var = q33.h;
        valueAnimator3.setInterpolator(q33Var);
        this.i0.setDuration(j);
        this.i0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new vx9(this, b));
        this.j0.addListener(new ph4(this, z, (byte) 27));
        this.j0.setDuration((long) (j * 1.5f));
        this.j0.setInterpolator(q33Var);
        this.j0.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.L) {
            return;
        }
        ks5 ks5Var = this.b;
        if (ks5Var.getWidth() > 0) {
            nb2 nb2Var = this.S;
            if (nb2Var != null) {
                int[] iArr = new int[2];
                nb2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = ks5Var.getWidth();
                wr5 wr5Var = this.e;
                this.J = f - ((((width - wr5Var.a) - wr5Var.c) - this.S.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = ks5Var.getHeight();
                wr5 wr5Var2 = this.e;
                this.K = vd4.z(((height - wr5Var2.b) - wr5Var2.d) - this.S.getHeight(), this.O, 2.0f, f2);
                if (!this.N) {
                    this.N = true;
                    float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], ks5Var.getHeight() * 0.7f, ks5Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((ks5Var.getHeight() - this.S.getHeight()) / 2.0f);
                    this.M = i;
                    if (this.W) {
                        this.M = 0.0f;
                    } else {
                        this.M = pm.V1(0.0f, i, 0.78f);
                    }
                }
                e();
            } else {
                this.K = 0.0f;
                this.J = 0.0f;
            }
            this.L = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        xx9 xx9Var;
        if (this.g0) {
            return;
        }
        bf bfVar = this.h0;
        if (bfVar != null) {
            bfVar.dismiss();
            this.h0 = null;
        }
        byte b = 1;
        this.g0 = true;
        yh5 yh5Var = this.y;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
        aof aofVar = this.x;
        if (aofVar != null) {
            aofVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.W && (xx9Var = this.R) != null && xx9Var.getSeekBarWaveform() != null) {
            oy9 seekBarWaveform = this.R.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            nb2 nb2Var = seekBarWaveform.n;
            if (nb2Var != null) {
                nb2Var.invalidate();
            }
        }
        this.L = false;
        d();
        a(false, new sx9(this, (byte) 3));
        ks5 ks5Var = this.b;
        ks5Var.invalidate();
        ge2 ge2Var = this.d0;
        if (ge2Var != null) {
            nb2 nb2Var2 = this.S;
            if (nb2Var2 != null) {
                nb2Var2.bc = true;
            }
            pm.h3(ge2Var);
            this.d0 = null;
            nue nueVar = new nue(this.a, null);
            this.d = nueVar;
            ks5Var.addView(nueVar, f2i.e(-1, -1, jq7.D1));
            nue nueVar2 = this.d;
            xx9 xx9Var2 = this.R;
            sx9 sx9Var = new sx9(this, b);
            lue lueVar = nueVar2.a;
            if (lueVar != null) {
                lueVar.b(1.5f, xx9Var2, sx9Var);
                Choreographer.getInstance().postFrameCallback(nueVar2.b);
            } else {
                mue mueVar = new mue(xx9Var2, sx9Var);
                mueVar.g = 1.5f;
                nueVar2.c.add(mueVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        st3 st3Var = this.I;
        if (st3Var != null) {
            PowerManager.WakeLock wakeLock = st3Var.h;
            SensorManager sensorManager = st3Var.a;
            if (st3Var.n) {
                Sensor sensor = st3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(st3Var, sensor);
                }
                Sensor sensor2 = st3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(st3Var, sensor2);
                }
                Sensor sensor3 = st3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(st3Var, sensor3);
                }
                sensorManager.unregisterListener(st3Var, st3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                st3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(pm.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(pm.V1(this.K, this.M, this.s));
            yh5 yh5Var = this.y;
            if (yh5Var != null) {
                yh5Var.setTranslationX(pm.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(pm.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        n57 n57Var;
        bf bfVar = this.h0;
        if (bfVar != null) {
            bfVar.dismiss();
            this.h0 = null;
            return;
        }
        if (this.g0 || (n57Var = this.Q) == null || n57Var.c4()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
        String M0 = md6.M0(this.W ? 2131742943 : 2131742864, null);
        bf bfVar2 = alertDialog$Builder.a;
        bfVar2.V = M0;
        bfVar2.X = md6.M0(this.W ? 2131742944 : 2131742865, null);
        alertDialog$Builder.j(md6.M0(2131751694, null), new ux9(this, (byte) 1));
        alertDialog$Builder.g(md6.M0(2131751521, null), new ux9(this, (byte) 2));
        this.h0 = bfVar2;
        bfVar2.show();
        TextView textView = (TextView) this.h0.d(-2);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ks5 ks5Var = this.b;
        setContentView(ks5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = jq7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = i21.a;
        attributes.flags = i | (-2013060864);
        pm.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        ks5Var.setSystemUiVisibility(1284);
        pm.o3(ks5Var, !eve.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
            nb2 nb2Var = this.S;
            if (nb2Var != null) {
                nb2Var.setVisibility(4);
            }
            pm.n2(new qe9(this, nb2Var, (byte) 6), 14.0f);
            this.b0 = true;
            a(true, null);
            rm1 rm1Var = this.c0;
            if (rm1Var != null) {
                pm.h3(rm1Var);
                this.c0 = null;
            }
            st3 st3Var = this.I;
            if (st3Var != null) {
                PowerManager.WakeLock wakeLock = st3Var.h;
                SensorManager sensorManager = st3Var.a;
                if (st3Var.n) {
                    return;
                }
                Sensor sensor = st3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(st3Var, sensor, 30000);
                }
                Sensor sensor2 = st3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(st3Var, sensor2, 30000);
                }
                Sensor sensor3 = st3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(st3Var, sensor3, 30000);
                }
                sensorManager.registerListener(st3Var, st3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                st3Var.n = true;
            }
        }
    }
}
