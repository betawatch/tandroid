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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yc5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final zq3 e;
    public final yn3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ad5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc5(ad5 ad5Var, Context context, float f) {
        super(context);
        this.n = ad5Var;
        this.h = f;
        this.e = new zq3(this, (byte) 18);
        this.f = new yn3((byte) 13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = pm.q;
        int i3 = point.x;
        ad5 ad5Var = this.n;
        if (i3 == ad5Var.N && ad5Var.O == point.y) {
            return;
        }
        ad5Var.N = i3;
        ad5Var.O = point.y;
        if (ad5Var.P < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        ad5 ad5Var2 = ad5.i0;
        if (ad5Var2 != null) {
            ad5 ad5Var3 = this.n;
            float f = ad5Var3.P;
            float f2 = ad5Var3.Q;
            float f3 = -pm.M(36.0f);
            ad5Var2.s.x = (int) vd4.A(point.x - (2.0f * f3), pm.M(105.0f), f, f3);
            ad5Var2.s.y = (int) ((point.y - pm.M(105.0f)) * f2);
            ad5Var2.i();
            yc5 yc5Var = ad5Var2.a;
            if (yc5Var.getParent() != null) {
                ad5Var2.n.updateViewLayout(yc5Var, ad5Var2.s);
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
        ad5 ad5Var;
        ad5 ad5Var2;
        ed5 ed5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (ad5.i0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.L);
            ad5 ad5Var3 = this.n;
            int i = ad5Var3.L[0];
            WindowManager.LayoutParams layoutParams = ad5Var3.s;
            ad5Var3.V = i - layoutParams.x;
            ad5Var3.W = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            pm.i3(this.e, 300L);
            ad5 ad5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = ad5Var4.s;
            ad5Var4.T = layoutParams2.x;
            ad5Var4.U = layoutParams2.y;
            ad5Var4.c0 = true;
            ad5Var4.a();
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
                        pm.r(this.e);
                        ad5 ad5Var5 = this.n;
                        ad5Var5.b0 = true;
                        ad5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                ad5 ad5Var6 = this.n;
                if (ad5Var6.b0) {
                    ad5Var6.T += f2;
                    ad5Var6.U += f3;
                    this.a = rawX;
                    this.b = rawY;
                    ad5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.T;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.U;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.S - this.n.V);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.R - this.n.W);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < pm.M(80.0f) * pm.M(80.0f)) {
                        f = 0.0f;
                        this.n.Z.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < pm.M(50.0f) * pm.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            ad5Var = this.n;
                            if (!ad5Var.K && ad5Var.f0 != z) {
                                ad5Var.f0 = z;
                                valueAnimator = ad5Var.h0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    ad5Var.h0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(ad5Var.g0, !z ? 1.0f : f);
                                ad5Var.h0 = ofFloat;
                                ofFloat.addUpdateListener(new v94((Object) ad5Var, (byte) 20));
                                ad5Var.h0.addListener(new ph4(ad5Var, z, (byte) 4));
                                ad5Var.h0.setDuration(250L);
                                ad5Var.h0.setInterpolator(q33.f);
                                ad5Var.h0.start();
                            }
                            ad5Var2 = this.n;
                            ed5Var = ad5Var2.Z;
                            if (ad5Var2.I != z2) {
                                ad5Var2.I = z2;
                                ad5Var2.c.invalidate();
                                if (!ad5Var2.K) {
                                    ad5Var2.x.L(z2 ? 33 : 0);
                                    ad5Var2.a0.d();
                                }
                                if (z2) {
                                    try {
                                        ed5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (ed5Var.s != z2) {
                                ed5Var.invalidate();
                            }
                            ed5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    ad5Var = this.n;
                    if (!ad5Var.K) {
                        ad5Var.f0 = z;
                        valueAnimator = ad5Var.h0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ad5Var.g0, !z ? 1.0f : f);
                        ad5Var.h0 = ofFloat2;
                        ofFloat2.addUpdateListener(new v94((Object) ad5Var, (byte) 20));
                        ad5Var.h0.addListener(new ph4(ad5Var, z, (byte) 4));
                        ad5Var.h0.setDuration(250L);
                        ad5Var.h0.setInterpolator(q33.f);
                        ad5Var.h0.start();
                    }
                    ad5Var2 = this.n;
                    ed5Var = ad5Var2.Z;
                    if (ad5Var2.I != z2) {
                    }
                    if (ed5Var.s != z2) {
                    }
                    ed5Var.s = z2;
                }
            }
            return true;
        }
        pm.r(this.f);
        pm.r(this.e);
        ad5 ad5Var7 = this.n;
        if (!ad5Var7.I) {
            ad5Var7.c0 = false;
            ad5Var7.a();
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
                Point point = pm.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -pm.M(36.0f);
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
                int M = pm.M(36.0f) + i3;
                if (f10 < pm.m - pm.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = pm.m - pm.M(36.0f);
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
                this.d.setDuration(150L).setInterpolator(q33.f);
                this.d.start();
                ad5 ad5Var8 = this.n;
                if (ad5Var8.P >= 0.0f) {
                    float[] fArr = ad5Var8.M;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -pm.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - pm.M(105.0f));
                    fArr[1] = f10 / (f15 - pm.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    ad5 ad5Var9 = this.n;
                    float f17 = ad5Var9.M[0];
                    ad5Var9.P = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    ad5 ad5Var10 = this.n;
                    float f18 = ad5Var10.M[1];
                    ad5Var10.Q = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            ad5 ad5Var11 = this.n;
            ad5Var11.b0 = false;
            ad5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        ad5 ad5Var12 = this.n;
        p39 p39Var = ad5Var12.a0;
        n39 n39Var = ad5Var12.x;
        ke keVar = ad5Var12.b;
        yc5 yc5Var = ad5Var12.a;
        c91 c91Var = ad5Var12.c;
        ad5 ad5Var13 = ad5.i0;
        if (ad5Var13 == null) {
            return false;
        }
        ad5Var12.K = true;
        ad5.j0 = true;
        ad5Var12.Z.L = true;
        ad5Var13.f(false);
        float measuredWidth5 = (yc5Var.getMeasuredWidth() / 2.0f) + ad5Var12.s.x;
        float measuredWidth6 = ((keVar.getMeasuredWidth() / 2.0f) + (ad5Var12.S - ad5Var12.V)) - measuredWidth5;
        float measuredHeight4 = ((keVar.getMeasuredHeight() / 2.0f) + (ad5Var12.R - ad5Var12.W)) - ((yc5Var.getMeasuredHeight() / 2.0f) + ad5Var12.s.y);
        ad5 ad5Var14 = ad5.i0;
        WindowManager windowManager = ad5Var14.n;
        yc5 yc5Var2 = ad5Var14.a;
        ke keVar2 = ad5Var14.b;
        FrameLayout frameLayout = ad5Var14.d;
        b91 b91Var = ad5Var14.e;
        ad5Var12.e();
        ad5.i0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = n39Var.e0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * n39Var.n()) / 2.0f) : 0L;
        float f19 = ad5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(ad5Var12.X);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        q33 q33Var = q33.f;
        duration.setInterpolator(q33Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = ad5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - pm.M(30.0f), ad5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(ad5Var12.Y);
        ofFloat8.setDuration(250L).setInterpolator(q33Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {yc5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(yc5Var2, (Property<yc5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {yc5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(yc5Var2, (Property<yc5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(yc5Var2, (Property<yc5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        pm.i3(new yn3((byte) 12), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        q33 q33Var2 = q33.j;
        ofFloat10.setInterpolator(q33Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(q33Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        q33 q33Var3 = q33.h;
        ofFloat12.setInterpolator(q33Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(q33Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) View.TRANSLATION_Y, 0.0f, pm.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(q33Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(q33Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new zc5(ad5Var12, yc5Var2, keVar2, windowManager, frameLayout, b91Var));
        animatorSet.start();
        n39Var.L(66);
        p39Var.i();
        p39Var.d();
        return false;
    }
}
