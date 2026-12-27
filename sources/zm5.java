// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zm5 extends FrameLayout implements m28, VoIPService.StateListener {
    public float H;
    public final int I;
    public final ti9 J;
    public final qi9 K;
    public boolean L;
    public final ym5[] M;
    public boolean N;
    public float O;
    public float P;
    public final OvershootInterpolator Q;
    public float R;
    public final Paint a;
    public final dn0 b;
    public final dn0 c;
    public float d;
    public float e;
    public float f;
    public ym5 h;
    public ym5 n;
    public float r;
    public boolean s;
    public float w;
    public final LinearGradient x;
    public final Matrix y;

    public zm5(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new dn0(8);
        this.c = new dn0(9);
        this.r = 1.0f;
        this.y = new Matrix();
        this.H = 0.0f;
        this.M = new ym5[4];
        this.Q = new OvershootInterpolator();
        this.I = i;
        for (int i2 = 0; i2 < 4; i2++) {
            this.M[i2] = new ym5(i2);
        }
        this.b.b = an.M(37.0f);
        this.b.a = an.M(32.0f);
        this.c.b = an.M(37.0f);
        this.c.a = an.M(32.0f);
        this.b.b();
        this.c.b();
        qi9 qi9Var = new qi9(R.raw.voice_outlined, an.M(22.0f), an.M(30.0f), true, null);
        this.K = qi9Var;
        setWillNotDraw(false);
        ti9 ti9Var = new ti9(context);
        this.J = ti9Var;
        ti9Var.setAnimation(qi9Var);
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ti9Var);
        this.x = new LinearGradient(0.0f, 0.0f, an.M(350.0f), 0.0f, new int[]{-2801343, -561538, 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private void setAmplitude(double d) {
        float min = (float) (Math.min(8500.0d, d) / 8500.0d);
        this.e = min;
        this.f = (min - this.d) / 265.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null) {
            return;
        }
        int callState = sharedInstance.getCallState();
        if (callState == 1 || callState == 2 || callState == 6 || callState == 5) {
            setState(2);
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || xg2.w(14, sharedInstance.getChat())) {
            setState(sharedInstance.isMicMute() ? 1 : 0);
            return;
        }
        if (!sharedInstance.isMicMute()) {
            sharedInstance.setMicMute(true, false, false);
        }
        setState(3);
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        if (getParent() != null) {
            ((View) getParent()).dispatchTouchEvent(obtain);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.W4) {
            setAmplitude(((Float) objArr[0]).floatValue() * 4000.0f);
        } else if (i == q28.x2) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAmplitude(0.0d);
        q28.e().b(this, q28.W4);
        q28.f(this.I).b(this, q28.x2);
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        int i = z ? 13 : 24;
        qi9 qi9Var = this.K;
        qi9Var.L(i);
        qi9Var.J(qi9Var.f - 1, false, true);
        a();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        int i = z ? 13 : 24;
        qi9 qi9Var = this.K;
        if (qi9Var.L(i)) {
            if (z) {
                qi9Var.I(0);
            } else {
                qi9Var.I(12);
            }
        }
        this.J.d();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.W4);
        q28.f(this.I).n(this, q28.x2);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e8  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.graphics.Shader, boolean[]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        super.onDraw(canvas);
        if (getAlpha() != 0.0f) {
            int i3 = 1;
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            boolean z = this.N;
            float f4 = this.O;
            if (z) {
                if (f4 != 1.0f) {
                    f4 += 0.10666667f;
                    this.O = f4;
                    if (f4 > 1.0f) {
                        this.O = 1.0f;
                        f4 = 1.0f;
                    }
                }
            } else if (f4 != 0.0f) {
                f4 -= 0.10666667f;
                this.O = f4;
                if (f4 < 0.0f) {
                    this.O = 0.0f;
                    f4 = 0.0f;
                }
            }
            float interpolation = c93.f.getInterpolation(f4) * 0.1f;
            float f5 = interpolation + 1.0f;
            ti9 ti9Var = this.J;
            ti9Var.setScaleY(f5);
            ti9Var.setScaleX(f5);
            float f6 = this.e;
            float f7 = this.d;
            if (f6 != f7) {
                float f8 = this.f;
                float f9 = (16.0f * f8) + f7;
                this.d = f9;
                if (f8 > 0.0f) {
                    if (f9 > f6) {
                        this.d = f6;
                    }
                } else if (f9 < f6) {
                    this.d = f6;
                }
            }
            ?? r10 = 0;
            if (this.n != null) {
                float f10 = this.r + 0.064f;
                this.r = f10;
                if (f10 > 1.0f) {
                    this.r = 1.0f;
                    this.n = null;
                }
            }
            boolean z2 = this.s;
            float f11 = this.w;
            if (z2) {
                if (f11 != 1.0f) {
                    float f12 = f11 + 0.045714285f;
                    this.w = f12;
                    if (f12 > 1.0f) {
                        this.w = 1.0f;
                    }
                    if (this.L) {
                        invalidate();
                    }
                }
            } else if (f11 != 0.0f) {
                float f13 = f11 - 0.045714285f;
                this.w = f13;
                if (f13 < 0.0f) {
                    this.w = 0.0f;
                }
            }
            int i4 = this.h.i;
            int i5 = 3;
            int i6 = 2;
            boolean z3 = (i4 == 3 || i4 == 2) ? false : true;
            float f14 = this.H;
            if (z3) {
                if (f14 != 1.0f) {
                    f14 += 0.045714285f;
                    this.H = f14;
                    if (f14 > 1.0f) {
                        this.H = 1.0f;
                        f14 = 1.0f;
                    }
                }
            } else if (f14 != 0.0f) {
                f14 -= 0.045714285f;
                this.H = f14;
                if (f14 < 0.0f) {
                    this.H = 0.0f;
                    f14 = 0.0f;
                }
            }
            float interpolation2 = (this.Q.getInterpolation(f14) * 0.35f) + 0.65f;
            float f15 = this.d;
            dn0 dn0Var = this.b;
            float f16 = 1.0f;
            dn0Var.e(f15, 0.8f);
            float f17 = this.d;
            float f18 = 0.0f;
            dn0 dn0Var2 = this.c;
            dn0Var2.e(f17, 0.8f);
            int i7 = 0;
            while (i7 < i5) {
                Paint paint = this.a;
                if (i7 == 0) {
                    ym5 ym5Var = this.n;
                    if (ym5Var == null) {
                        i = i6;
                        f2 = f16;
                        i2 = i3;
                    } else {
                        if (this.w != f16) {
                            f = f16 - this.r;
                            ym5Var.a(this.d);
                            ym5 ym5Var2 = this.n;
                            if (ym5Var2.i == i6) {
                                paint.setShader(r10);
                                paint.setColor(fqd.v0(r10, fqd.Kh, false));
                            } else {
                                paint.setShader(ym5Var2.g);
                            }
                            dn0Var.b = an.M(40.0f);
                            dn0Var.a = an.M(32.0f);
                            dn0Var2.b = an.M(38.0f);
                            dn0Var2.a = an.M(33.0f);
                            float f19 = this.w;
                            float f20 = 76.0f * f;
                            if (i7 != i6) {
                                paint.setAlpha((int) ((f16 - f19) * f20));
                            } else {
                                paint.setAlpha((int) (f19 * f20));
                            }
                            if (this.H != 0.0f) {
                                f3 = 32.0f;
                                f2 = f16;
                                float min = Math.min((f2 - this.P) * rw2.i(this.d, 0.3f, f2, interpolation), 1.3f) * interpolation2;
                                canvas.save();
                                canvas.scale(min, min, measuredWidth, measuredHeight);
                                dn0Var.a(measuredWidth, measuredHeight, canvas, paint);
                                canvas.restore();
                                float min2 = Math.min((f2 - this.P) * rw2.i(this.d, 0.26f, f2, interpolation), 1.3f) * interpolation2;
                                canvas.save();
                                canvas.scale(min2, min2, measuredWidth, measuredHeight);
                                dn0Var2.a(measuredWidth, measuredHeight, canvas, paint);
                                canvas.restore();
                            } else {
                                f3 = 32.0f;
                                f2 = f16;
                            }
                            i = 2;
                            if (i7 == 2) {
                                paint.setAlpha((int) (this.w * 255.0f));
                                i2 = 1;
                            } else {
                                i2 = 1;
                                if (i7 == 1) {
                                    paint.setAlpha((int) (f * 255.0f));
                                } else {
                                    paint.setAlpha(q28.d4);
                                }
                            }
                            canvas.save();
                            canvas.scale(f5, f5, measuredWidth, measuredHeight);
                            canvas.drawCircle(measuredWidth, measuredHeight, an.M(f3), paint);
                            canvas.restore();
                        }
                        i = i6;
                        f2 = f16;
                        i2 = 1;
                    }
                } else if (i7 == i3) {
                    ym5 ym5Var3 = this.h;
                    if (ym5Var3 == null) {
                        return;
                    }
                    if (this.w != f16) {
                        float f21 = this.n != null ? this.r : f16;
                        ym5Var3.a(this.d);
                        ym5 ym5Var4 = this.h;
                        if (ym5Var4.i == i6) {
                            paint.setShader(r10);
                            paint.setColor(fqd.v0(r10, fqd.Kh, false));
                        } else {
                            paint.setShader(ym5Var4.g);
                        }
                        f = f21;
                        dn0Var.b = an.M(40.0f);
                        dn0Var.a = an.M(32.0f);
                        dn0Var2.b = an.M(38.0f);
                        dn0Var2.a = an.M(33.0f);
                        float f192 = this.w;
                        float f202 = 76.0f * f;
                        if (i7 != i6) {
                        }
                        if (this.H != 0.0f) {
                        }
                        i = 2;
                        if (i7 == 2) {
                        }
                        canvas.save();
                        canvas.scale(f5, f5, measuredWidth, measuredHeight);
                        canvas.drawCircle(measuredWidth, measuredHeight, an.M(f3), paint);
                        canvas.restore();
                    }
                    i = i6;
                    f2 = f16;
                    i2 = 1;
                } else {
                    if (this.w != f18) {
                        paint.setColor(-65536);
                        Matrix matrix = this.y;
                        matrix.reset();
                        matrix.postTranslate((f16 - this.w) * (-an.M(250.0f)), f18);
                        matrix.postRotate(this.R, measuredWidth, measuredHeight);
                        LinearGradient linearGradient = this.x;
                        linearGradient.setLocalMatrix(matrix);
                        paint.setShader(linearGradient);
                        f = f16;
                        dn0Var.b = an.M(40.0f);
                        dn0Var.a = an.M(32.0f);
                        dn0Var2.b = an.M(38.0f);
                        dn0Var2.a = an.M(33.0f);
                        float f1922 = this.w;
                        float f2022 = 76.0f * f;
                        if (i7 != i6) {
                        }
                        if (this.H != 0.0f) {
                        }
                        i = 2;
                        if (i7 == 2) {
                        }
                        canvas.save();
                        canvas.scale(f5, f5, measuredWidth, measuredHeight);
                        canvas.drawCircle(measuredWidth, measuredHeight, an.M(f3), paint);
                        canvas.restore();
                    }
                    i = i6;
                    f2 = f16;
                    i2 = 1;
                }
                i7++;
                f16 = f2;
                i3 = i2;
                r10 = 0;
                i5 = 3;
                f18 = 0.0f;
                i6 = i;
            }
            if (this.L || this.H <= 0.0f) {
                return;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        um5 um5Var = um5.i0;
        if (um5Var != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, oo6.M0(um5Var.y ? 2131754897 : 2131754811, null)));
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        a();
    }

    public void setPinnedProgress(float f) {
        this.P = f;
    }

    public void setPressedState(boolean z) {
        this.N = z;
    }

    public void setRemoveAngle(double d) {
        this.R = (float) d;
    }

    public void setState(int i) {
        ym5 ym5Var = this.h;
        if (ym5Var == null || ym5Var.i != i) {
            this.n = ym5Var;
            ym5 ym5Var2 = this.M[i];
            this.h = ym5Var2;
            float f = 0.0f;
            if (ym5Var != null) {
                this.r = 0.0f;
            } else {
                this.r = 1.0f;
                int i2 = ym5Var2.i;
                if (i2 != 3 && i2 != 2) {
                    f = 1.0f;
                }
                this.H = f;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            String M0 = (sharedInstance == null || !xg2.W(sharedInstance.getChat())) ? oo6.M0(2131742751, null) : oo6.M0(2131742892, null);
            if (i == 0) {
                StringBuilder l = w50.l(M0, ", ");
                l.append(oo6.M0(2131742678, null));
                M0 = l.toString();
            } else if (i == 2) {
                StringBuilder l2 = w50.l(M0, ", ");
                l2.append(oo6.M0(2131751732, null));
                M0 = l2.toString();
            } else if (i == 3) {
                StringBuilder l3 = w50.l(M0, ", ");
                l3.append(oo6.M0(2131742737, null));
                M0 = l3.toString();
            }
            setContentDescription(M0);
            invalidate();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
