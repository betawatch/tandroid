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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ye5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final xe5 e;
    public final no3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ af5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye5(af5 af5Var, Context context, float f) {
        super(context);
        this.n = af5Var;
        this.h = f;
        this.e = new xe5(this);
        this.f = new no3((byte) 15);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = ul.q;
        int i3 = point.x;
        af5 af5Var = this.n;
        if (i3 == af5Var.K && af5Var.L == point.y) {
            return;
        }
        af5Var.K = i3;
        af5Var.L = point.y;
        if (af5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        af5 af5Var2 = af5.f0;
        if (af5Var2 != null) {
            af5 af5Var3 = this.n;
            float f = af5Var3.M;
            float f2 = af5Var3.N;
            float f3 = -ul.M(36.0f);
            af5Var2.s.x = (int) xg4.A(point.x - (2.0f * f3), ul.M(105.0f), f, f3);
            af5Var2.s.y = (int) ((point.y - ul.M(105.0f)) * f2);
            af5Var2.i();
            ye5 ye5Var = af5Var2.a;
            if (ye5Var.getParent() != null) {
                af5Var2.n.updateViewLayout(ye5Var, af5Var2.s);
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
        af5 af5Var;
        af5 af5Var2;
        gf5 gf5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (af5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            af5 af5Var3 = this.n;
            int i = af5Var3.I[0];
            WindowManager.LayoutParams layoutParams = af5Var3.s;
            af5Var3.S = i - layoutParams.x;
            af5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            ul.f3(this.e, 300L);
            af5 af5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = af5Var4.s;
            af5Var4.Q = layoutParams2.x;
            af5Var4.R = layoutParams2.y;
            af5Var4.Z = true;
            af5Var4.a();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float f2 = rawX - this.a;
                float f3 = rawY - this.b;
                if (!this.n.Y) {
                    float f4 = (f3 * f3) + (f2 * f2);
                    float f5 = this.h;
                    if (f4 > f5 * f5) {
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        ul.r(this.e);
                        af5 af5Var5 = this.n;
                        af5Var5.Y = true;
                        af5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                af5 af5Var6 = this.n;
                if (af5Var6.Y) {
                    af5Var6.Q += f2;
                    af5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    af5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.Q;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.R;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.P - this.n.S);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.O - this.n.T);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < ul.M(80.0f) * ul.M(80.0f)) {
                        f = 0.0f;
                        this.n.W.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < ul.M(50.0f) * ul.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            af5Var = this.n;
                            if (!af5Var.H && af5Var.c0 != z) {
                                af5Var.c0 = z;
                                valueAnimator = af5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    af5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(af5Var.d0, !z ? 1.0f : f);
                                af5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new dc4((Object) af5Var, (byte) 15));
                                af5Var.e0.addListener(new oi4((byte) 5, af5Var, z));
                                af5Var.e0.setDuration(250L);
                                af5Var.e0.setInterpolator(n63.f);
                                af5Var.e0.start();
                            }
                            af5Var2 = this.n;
                            gf5Var = af5Var2.W;
                            if (af5Var2.F != z2) {
                                af5Var2.F = z2;
                                af5Var2.c.invalidate();
                                if (!af5Var2.H) {
                                    af5Var2.x.L(z2 ? 33 : 0);
                                    af5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        gf5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (gf5Var.s != z2) {
                                gf5Var.invalidate();
                            }
                            gf5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    af5Var = this.n;
                    if (!af5Var.H) {
                        af5Var.c0 = z;
                        valueAnimator = af5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(af5Var.d0, !z ? 1.0f : f);
                        af5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new dc4((Object) af5Var, (byte) 15));
                        af5Var.e0.addListener(new oi4((byte) 5, af5Var, z));
                        af5Var.e0.setDuration(250L);
                        af5Var.e0.setInterpolator(n63.f);
                        af5Var.e0.start();
                    }
                    af5Var2 = this.n;
                    gf5Var = af5Var2.W;
                    if (af5Var2.F != z2) {
                    }
                    if (gf5Var.s != z2) {
                    }
                    gf5Var.s = z2;
                }
            }
            return true;
        }
        ul.r(this.f);
        ul.r(this.e);
        af5 af5Var7 = this.n;
        if (!af5Var7.F) {
            af5Var7.Z = false;
            af5Var7.a();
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
                if (motionEvent.getAction() == 1 && !this.n.Y) {
                    if (VoIPService.getSharedInstance() == null) {
                        return false;
                    }
                    this.n.f(!r0.y);
                    return false;
                }
                z3 = false;
            }
            if (parent != null && this.n.Y) {
                parent.requestDisallowInterceptTouchEvent(z3);
                Point point = ul.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -ul.M(36.0f);
                if (f9 < f11) {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.n.s.x, f11);
                    ofFloat3.addUpdateListener(this.n.U);
                    this.d.playTogether(ofFloat3);
                    f9 = f11;
                } else if (measuredWidth3 > i2 - f11) {
                    float measuredWidth4 = (i2 - getMeasuredWidth()) - f11;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(this.n.s.x, measuredWidth4);
                    ofFloat4.addUpdateListener(this.n.U);
                    this.d.playTogether(ofFloat4);
                    f9 = measuredWidth4;
                }
                int M = ul.M(36.0f) + i3;
                if (f10 < ul.m - ul.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = ul.m - ul.M(36.0f);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f12, f10);
                    ofFloat5.addUpdateListener(this.n.V);
                    this.d.playTogether(ofFloat5);
                } else if (measuredHeight3 > M) {
                    float f13 = this.n.s.y;
                    f10 = M - getMeasuredHeight();
                    ValueAnimator ofFloat6 = ValueAnimator.ofFloat(f13, f10);
                    ofFloat6.addUpdateListener(this.n.V);
                    this.d.playTogether(ofFloat6);
                }
                this.d.setDuration(150L).setInterpolator(n63.f);
                this.d.start();
                af5 af5Var8 = this.n;
                if (af5Var8.M >= 0.0f) {
                    float[] fArr = af5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -ul.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - ul.M(105.0f));
                    fArr[1] = f10 / (f15 - ul.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    af5 af5Var9 = this.n;
                    float f17 = af5Var9.J[0];
                    af5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    af5 af5Var10 = this.n;
                    float f18 = af5Var10.J[1];
                    af5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            af5 af5Var11 = this.n;
            af5Var11.Y = false;
            af5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        af5 af5Var12 = this.n;
        g99 g99Var = af5Var12.X;
        d99 d99Var = af5Var12.x;
        ld ldVar = af5Var12.b;
        ye5 ye5Var = af5Var12.a;
        e91 e91Var = af5Var12.c;
        af5 af5Var13 = af5.f0;
        if (af5Var13 == null) {
            return false;
        }
        af5Var12.H = true;
        af5.g0 = true;
        af5Var12.W.I = true;
        af5Var13.f(false);
        float measuredWidth5 = (ye5Var.getMeasuredWidth() / 2.0f) + af5Var12.s.x;
        float measuredWidth6 = ((ldVar.getMeasuredWidth() / 2.0f) + (af5Var12.P - af5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((ldVar.getMeasuredHeight() / 2.0f) + (af5Var12.O - af5Var12.T)) - ((ye5Var.getMeasuredHeight() / 2.0f) + af5Var12.s.y);
        af5 af5Var14 = af5.f0;
        WindowManager windowManager = af5Var14.n;
        ye5 ye5Var2 = af5Var14.a;
        ld ldVar2 = af5Var14.b;
        FrameLayout frameLayout = af5Var14.d;
        d91 d91Var = af5Var14.e;
        af5Var12.e();
        af5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = d99Var.b0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * d99Var.n()) / 2.0f) : 0L;
        float f19 = af5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(af5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        n63 n63Var = n63.f;
        duration.setInterpolator(n63Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = af5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - ul.M(30.0f), af5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(af5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(n63Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {ye5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ye5Var2, (Property<ye5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {ye5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ye5Var2, (Property<ye5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ye5Var2, (Property<ye5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        ul.f3(new no3((byte) 14), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        n63 n63Var2 = n63.j;
        ofFloat10.setInterpolator(n63Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(n63Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        n63 n63Var3 = n63.h;
        ofFloat12.setInterpolator(n63Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(n63Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) View.TRANSLATION_Y, 0.0f, ul.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(n63Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(n63Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new ze5(af5Var12, ye5Var2, ldVar2, windowManager, frameLayout, d91Var));
        animatorSet.start();
        d99Var.L(66);
        g99Var.i();
        g99Var.d();
        return false;
    }
}
