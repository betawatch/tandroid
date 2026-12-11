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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z5a extends Dialog {
    public TextView E;
    public final mv3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public ewb M;
    public ca7 N;
    public y5a O;
    public td2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public w50 W;
    public boolean X;
    public on1 Y;
    public sg2 Z;
    public final Activity a;
    public final u5a a0;
    public final u76 b;
    public float b0;
    public final x5a c;
    public boolean c0;
    public rvb d;
    public ce d0;
    public xv5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public tnc x;
    public xl5 y;

    public z5a(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = xv5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        byte b = 0;
        this.a0 = new u5a(this, b);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        am.T(getWindow());
        u76 u76Var = new u76((byte) 20, activity, this);
        this.b = u76Var;
        u76Var.setOnClickListener(new v5a(this, b));
        x5a x5aVar = new x5a(this, activity);
        this.c = x5aVar;
        x5aVar.setClipToPadding(false);
        u76Var.addView(x5aVar, b1f.e(-1, -1, ru7.D1));
        w5a w5aVar = new w5a(this, b);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(u76Var, w5aVar);
        if (uma.o0) {
            this.F = new mv3();
        }
    }

    public final void a(boolean z, u5a u5aVar) {
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z ? 1.0f : 0.0f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new k30((byte) 8, this, z));
        this.e0.addListener(new mx((Object) this, z, (Object) u5aVar, (byte) 12));
        long j = (z || this.Z != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.e0;
        r63 r63Var = r63.h;
        valueAnimator3.setInterpolator(r63Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new e39(this, (byte) 26));
        this.f0.addListener(new ri4((byte) 29, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(r63Var);
        this.f0.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.I) {
            return;
        }
        u76 u76Var = this.b;
        if (u76Var.getWidth() > 0) {
            td2 td2Var = this.P;
            if (td2Var != null) {
                int[] iArr = new int[2];
                td2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = u76Var.getWidth();
                xv5 xv5Var = this.e;
                this.G = f - ((((width - xv5Var.a) - xv5Var.c) - this.P.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = u76Var.getHeight();
                xv5 xv5Var2 = this.e;
                this.H = ah4.x(((height - xv5Var2.b) - xv5Var2.d) - this.P.getHeight(), this.L, 2.0f, f2);
                if (!this.K) {
                    this.K = true;
                    float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], u76Var.getHeight() * 0.7f, u76Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((u76Var.getHeight() - this.P.getHeight()) / 2.0f);
                    this.J = i;
                    if (this.T) {
                        this.J = 0.0f;
                    } else {
                        this.J = am.U1(0.0f, i, 0.78f);
                    }
                }
                e();
            } else {
                this.H = 0.0f;
                this.G = 0.0f;
            }
            this.I = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        y5a y5aVar;
        if (this.c0) {
            return;
        }
        ce ceVar = this.d0;
        if (ceVar != null) {
            ceVar.dismiss();
            this.d0 = null;
        }
        byte b = 1;
        this.c0 = true;
        xl5 xl5Var = this.y;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        tnc tncVar = this.x;
        if (tncVar != null) {
            tncVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.T && (y5aVar = this.O) != null && y5aVar.getSeekBarWaveform() != null) {
            o6a seekBarWaveform = this.O.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            td2 td2Var = seekBarWaveform.n;
            if (td2Var != null) {
                td2Var.invalidate();
            }
        }
        this.I = false;
        d();
        a(false, new u5a(this, (byte) 3));
        u76 u76Var = this.b;
        u76Var.invalidate();
        sg2 sg2Var = this.Z;
        if (sg2Var != null) {
            td2 td2Var2 = this.P;
            if (td2Var2 != null) {
                td2Var2.Db = true;
            }
            am.f3(sg2Var);
            this.Z = null;
            rvb rvbVar = new rvb(this.a, null);
            this.d = rvbVar;
            u76Var.addView(rvbVar, b1f.e(-1, -1, ru7.D1));
            rvb rvbVar2 = this.d;
            y5a y5aVar2 = this.O;
            u5a u5aVar = new u5a(this, b);
            pvb pvbVar = rvbVar2.a;
            if (pvbVar != null) {
                pvbVar.b(1.5f, y5aVar2, u5aVar);
                Choreographer.getInstance().postFrameCallback(rvbVar2.b);
            } else {
                qvb qvbVar = new qvb(y5aVar2, u5aVar);
                qvbVar.g = 1.5f;
                rvbVar2.c.add(qvbVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        mv3 mv3Var = this.F;
        if (mv3Var != null) {
            PowerManager.WakeLock wakeLock = mv3Var.h;
            SensorManager sensorManager = mv3Var.a;
            if (mv3Var.n) {
                Sensor sensor = mv3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(mv3Var, sensor);
                }
                Sensor sensor2 = mv3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(mv3Var, sensor2);
                }
                Sensor sensor3 = mv3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(mv3Var, sensor3);
                }
                sensorManager.unregisterListener(mv3Var, mv3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                mv3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(am.U1(this.G, 0.0f, this.s));
            this.O.setTranslationY(am.U1(this.H, this.J, this.s));
            xl5 xl5Var = this.y;
            if (xl5Var != null) {
                xl5Var.setTranslationX(am.U1(this.G, 0.0f, this.s));
                this.y.setTranslationY(am.U1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ca7 ca7Var;
        ce ceVar = this.d0;
        if (ceVar != null) {
            ceVar.dismiss();
            this.d0 = null;
            return;
        }
        if (this.c0 || (ca7Var = this.N) == null || ca7Var.P3()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
        String M0 = jh6.M0(this.T ? 2131743166 : 2131743088, null);
        ce ceVar2 = alertDialog$Builder.a;
        ceVar2.S = M0;
        ceVar2.U = jh6.M0(this.T ? 2131743167 : 2131743089, null);
        alertDialog$Builder.j(jh6.M0(2131751730, null), new w5a(this, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131751557, null), new w5a(this, (byte) 2));
        this.d0 = ceVar2;
        ceVar2.show();
        TextView textView = (TextView) this.d0.d(-2);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        u76 u76Var = this.b;
        setContentView(u76Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ru7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = o21.a;
        attributes.flags = i | (-2013060864);
        am.i2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        u76Var.setSystemUiVisibility(1284);
        am.m3(u76Var, !jwb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (am.N1(getContext())) {
            super.show();
            td2 td2Var = this.P;
            byte b = 4;
            if (td2Var != null) {
                td2Var.setVisibility(4);
            }
            am.m2(new yn9(this, td2Var, b), 14.0f);
            this.X = true;
            a(true, null);
            on1 on1Var = this.Y;
            if (on1Var != null) {
                am.f3(on1Var);
                this.Y = null;
            }
            mv3 mv3Var = this.F;
            if (mv3Var != null) {
                PowerManager.WakeLock wakeLock = mv3Var.h;
                SensorManager sensorManager = mv3Var.a;
                if (mv3Var.n) {
                    return;
                }
                Sensor sensor = mv3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(mv3Var, sensor, 30000);
                }
                Sensor sensor2 = mv3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(mv3Var, sensor2, 30000);
                }
                Sensor sensor3 = mv3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(mv3Var, sensor3, 30000);
                }
                sensorManager.registerListener(mv3Var, mv3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                mv3Var.n = true;
            }
        }
    }
}
