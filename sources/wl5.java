// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wl5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final vl5 e;
    public final ur3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ yl5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl5(yl5 yl5Var, Context context, float f) {
        super(context);
        this.n = yl5Var;
        this.h = f;
        this.e = new vl5(this);
        this.f = new ur3((byte) 14);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = cm.q;
        int i3 = point.x;
        yl5 yl5Var = this.n;
        if (i3 == yl5Var.N && yl5Var.O == point.y) {
            return;
        }
        yl5Var.N = i3;
        yl5Var.O = point.y;
        if (yl5Var.P < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        yl5 yl5Var2 = yl5.i0;
        if (yl5Var2 != null) {
            yl5 yl5Var3 = this.n;
            float f = yl5Var3.P;
            float f2 = yl5Var3.Q;
            float f3 = -cm.M(36.0f);
            yl5Var2.s.x = (int) nk4.z(point.x - (2.0f * f3), cm.M(105.0f), f, f3);
            yl5Var2.s.y = (int) ((point.y - cm.M(105.0f)) * f2);
            yl5Var2.i();
            wl5 wl5Var = yl5Var2.a;
            if (wl5Var.getParent() != null) {
                yl5Var2.n.updateViewLayout(wl5Var, yl5Var2.s);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r5 != 3) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0196  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        boolean z;
        boolean z2;
        yl5 yl5Var;
        yl5 yl5Var2;
        dm5 dm5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (yl5.i0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.L);
            yl5 yl5Var3 = this.n;
            int i = yl5Var3.L[0];
            WindowManager.LayoutParams layoutParams = yl5Var3.s;
            yl5Var3.V = i - layoutParams.x;
            yl5Var3.W = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            cm.g3(this.e, 300L);
            yl5 yl5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = yl5Var4.s;
            yl5Var4.T = layoutParams2.x;
            yl5Var4.U = layoutParams2.y;
            yl5Var4.c0 = true;
            yl5Var4.a();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float f2 = rawX - this.a;
                float f3 = rawY - this.b;
                if (!this.n.b0) {
                    float f4 = (f3 * f3) + (f2 * f2);
                    float f5 = this.h;
                    if (f4 > f5 * f5) {
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        cm.r(this.e);
                        yl5 yl5Var5 = this.n;
                        yl5Var5.b0 = true;
                        yl5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                yl5 yl5Var6 = this.n;
                if (yl5Var6.b0) {
                    yl5Var6.T += f2;
                    yl5Var6.U += f3;
                    this.a = rawX;
                    this.b = rawY;
                    yl5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.T;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.U;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.S - this.n.V);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.R - this.n.W);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < cm.M(80.0f) * cm.M(80.0f)) {
                        f = 0.0f;
                        this.n.Z.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < cm.M(50.0f) * cm.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            yl5Var = this.n;
                            if (!yl5Var.K && yl5Var.f0 != z) {
                                yl5Var.f0 = z;
                                valueAnimator = yl5Var.h0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    yl5Var.h0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(yl5Var.g0, !z ? 1.0f : f);
                                yl5Var.h0 = ofFloat;
                                ofFloat.addUpdateListener(new kg4((Object) yl5Var, (byte) 18));
                                yl5Var.h0.addListener(new ro4((byte) 4, yl5Var, z));
                                yl5Var.h0.setDuration(250L);
                                yl5Var.h0.setInterpolator(i83.f);
                                yl5Var.h0.start();
                            }
                            yl5Var2 = this.n;
                            dm5Var = yl5Var2.Z;
                            if (yl5Var2.I != z2) {
                                yl5Var2.I = z2;
                                yl5Var2.c.invalidate();
                                if (!yl5Var2.K) {
                                    yl5Var2.x.L(z2 ? 33 : 0);
                                    yl5Var2.a0.d();
                                }
                                if (z2) {
                                    try {
                                        dm5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (dm5Var.s != z2) {
                                dm5Var.invalidate();
                            }
                            dm5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    yl5Var = this.n;
                    if (!yl5Var.K) {
                        yl5Var.f0 = z;
                        valueAnimator = yl5Var.h0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yl5Var.g0, !z ? 1.0f : f);
                        yl5Var.h0 = ofFloat2;
                        ofFloat2.addUpdateListener(new kg4((Object) yl5Var, (byte) 18));
                        yl5Var.h0.addListener(new ro4((byte) 4, yl5Var, z));
                        yl5Var.h0.setDuration(250L);
                        yl5Var.h0.setInterpolator(i83.f);
                        yl5Var.h0.start();
                    }
                    yl5Var2 = this.n;
                    dm5Var = yl5Var2.Z;
                    if (yl5Var2.I != z2) {
                    }
                    if (dm5Var.s != z2) {
                    }
                    dm5Var.s = z2;
                }
            }
            return true;
        }
        cm.r(this.f);
        cm.r(this.e);
        yl5 yl5Var7 = this.n;
        if (!yl5Var7.I) {
            yl5Var7.c0 = false;
            yl5Var7.a();
            if (this.c) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, false, false);
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                this.c = false;
            } else {
                if (motionEvent.getAction() == 1 && !this.n.b0) {
                    if (VoIPService.getSharedInstance() == null) {
                        return false;
                    }
                    this.n.f(!r0.y);
                    return false;
                }
                z3 = false;
            }
            if (parent != null && this.n.b0) {
                parent.requestDisallowInterceptTouchEvent(z3);
                Point point = cm.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -cm.M(36.0f);
                if (f9 < f11) {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.n.s.x, f11);
                    ofFloat3.addUpdateListener(this.n.X);
                    this.d.playTogether(ofFloat3);
                    f9 = f11;
                } else if (measuredWidth3 > i2 - f11) {
                    float measuredWidth4 = (i2 - getMeasuredWidth()) - f11;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(this.n.s.x, measuredWidth4);
                    ofFloat4.addUpdateListener(this.n.X);
                    this.d.playTogether(ofFloat4);
                    f9 = measuredWidth4;
                }
                int M = cm.M(36.0f) + i3;
                if (f10 < cm.m - cm.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = cm.m - cm.M(36.0f);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f12, f10);
                    ofFloat5.addUpdateListener(this.n.Y);
                    this.d.playTogether(ofFloat5);
                } else if (measuredHeight3 > M) {
                    float f13 = this.n.s.y;
                    f10 = M - getMeasuredHeight();
                    ValueAnimator ofFloat6 = ValueAnimator.ofFloat(f13, f10);
                    ofFloat6.addUpdateListener(this.n.Y);
                    this.d.playTogether(ofFloat6);
                }
                this.d.setDuration(150L).setInterpolator(i83.f);
                this.d.start();
                yl5 yl5Var8 = this.n;
                if (yl5Var8.P >= 0.0f) {
                    float[] fArr = yl5Var8.M;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -cm.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - cm.M(105.0f));
                    fArr[1] = f10 / (f15 - cm.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    yl5 yl5Var9 = this.n;
                    float f17 = yl5Var9.M[0];
                    yl5Var9.P = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    yl5 yl5Var10 = this.n;
                    float f18 = yl5Var10.M[1];
                    yl5Var10.Q = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            yl5 yl5Var11 = this.n;
            yl5Var11.b0 = false;
            yl5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        yl5 yl5Var12 = this.n;
        ei9 ei9Var = yl5Var12.a0;
        bi9 bi9Var = yl5Var12.x;
        ld ldVar = yl5Var12.b;
        wl5 wl5Var = yl5Var12.a;
        ea1 ea1Var = yl5Var12.c;
        yl5 yl5Var13 = yl5.i0;
        if (yl5Var13 == null) {
            return false;
        }
        yl5Var12.K = true;
        yl5.j0 = true;
        yl5Var12.Z.L = true;
        yl5Var13.f(false);
        float measuredWidth5 = (wl5Var.getMeasuredWidth() / 2.0f) + yl5Var12.s.x;
        float measuredWidth6 = ((ldVar.getMeasuredWidth() / 2.0f) + (yl5Var12.S - yl5Var12.V)) - measuredWidth5;
        float measuredHeight4 = ((ldVar.getMeasuredHeight() / 2.0f) + (yl5Var12.R - yl5Var12.W)) - ((wl5Var.getMeasuredHeight() / 2.0f) + yl5Var12.s.y);
        yl5 yl5Var14 = yl5.i0;
        WindowManager windowManager = yl5Var14.n;
        wl5 wl5Var2 = yl5Var14.a;
        ld ldVar2 = yl5Var14.b;
        FrameLayout frameLayout = yl5Var14.d;
        da1 da1Var = yl5Var14.e;
        yl5Var12.e();
        yl5.i0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = bi9Var.e0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * bi9Var.n()) / 2.0f) : 0L;
        float f19 = yl5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(yl5Var12.X);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        i83 i83Var = i83.f;
        duration.setInterpolator(i83Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = yl5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - cm.M(30.0f), yl5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(yl5Var12.Y);
        ofFloat8.setDuration(250L).setInterpolator(i83Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {wl5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(wl5Var2, (Property<wl5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {wl5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(wl5Var2, (Property<wl5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(wl5Var2, (Property<wl5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        cm.g3(new ur3((byte) 13), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        i83 i83Var2 = i83.j;
        ofFloat10.setInterpolator(i83Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(i83Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        i83 i83Var3 = i83.h;
        ofFloat12.setInterpolator(i83Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(i83Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) View.TRANSLATION_Y, 0.0f, cm.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(i83Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(i83Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new xl5(yl5Var12, wl5Var2, ldVar2, windowManager, frameLayout, da1Var));
        animatorSet.start();
        bi9Var.L(66);
        ei9Var.i();
        ei9Var.d();
        return false;
    }
}
