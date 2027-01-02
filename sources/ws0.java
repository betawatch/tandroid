// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.PixelCopy;
import android.view.RoundedCorner;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ws0 extends e implements fq7 {
    public static final q33 I = new q33(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public x8d b;
    public ey9 c;
    public xs0 d;
    public vs0 e;
    public zja f;
    public boolean h;
    public final ss0 n;
    public float r;
    public sq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public ws0(Bundle bundle) {
        super(bundle);
        this.n = new ss0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static ws0 l0(int i, long j) {
        w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
        if (b2 == null || !b2.bot || z.a()) {
            return null;
        }
        x8d c2 = rd7.w1(i).c2(j);
        boolean z = i21.a;
        if (c2 == null || c2.bot_profile_widget == null) {
            return null;
        }
        return new ws0(s98.i(j, "user_id"));
    }

    public static void s0(View view, int[] iArr, RectF rectF) {
        if (view == null) {
            return;
        }
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        rectF.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], view.getWidth() + r2, view.getHeight() + (iArr2[1] - iArr[1]));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 10));
        zja a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(md6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, md6.M0(2131752949, null));
        this.f.e(2, R.drawable.msg_discussion, md6.M0(2131752955, null));
        this.f.e(3, R.drawable.msg_search, md6.M0(2131745365, null));
        this.f.e(4, R.drawable.msg_mute, md6.M0(2131747915, null));
        this.f.e(5, R.drawable.msg_unmute, md6.M0(2131743200, null));
        this.f.e(6, R.drawable.msg_share, md6.M0(2131752925, null));
        this.f.e(7, R.drawable.msg_block2, md6.M0(2131752950, null));
        this.f.e(8, R.drawable.msg_retry, md6.M0(2131752938, null));
        this.f.e(9, R.drawable.menu_privacy_policy, md6.M0(2131752956, null));
        this.f.e(10, R.drawable.msg_report, md6.M0(2131745760, null));
        x0();
        this.c = new ey9(this, context);
        this.d = new xs0(context, this.currentAccount, this.a, getResourceProvider(), new pk6(this, (byte) 9));
        ey9 ey9Var = this.c;
        tf0 tf0Var = new tf0(this, (byte) 14);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ey9Var, tf0Var);
        this.c.addView(this.d, f2i.c(-1.0f, -1));
        this.fragmentView = this.c;
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new wc0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        vs0 vs0Var = new vs0(this, context, baseSimpleGlass);
        this.e = vs0Var;
        this.c.addView(vs0Var, f2i.c(-1.0f, -1));
        zm0 zm0Var = this.e.a;
        zm0Var.q(n3h.m(getResourceProvider()));
        zm0Var.r(pm.M(6.0f));
        this.e.c();
        y0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xs0 xs0Var;
        if (i == jq7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (x8d) objArr[1];
                y0();
                x0();
                return;
            }
            return;
        }
        if (i == 2) {
            vs0 vs0Var = this.e;
            if (vs0Var != null) {
                vs0Var.c();
            }
            x0();
            return;
        }
        if (i != jq7.r || (xs0Var = this.d) == null) {
            return;
        }
        xs0Var.j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = pm.B(getThemedColor(eve.X5));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0() {
        if (getMessagesController().C0.indexOfKey(this.a) >= 0) {
            return true;
        }
        x8d x8dVar = this.b;
        return x8dVar != null && x8dVar.blocked;
    }

    public final void m0(int i) {
        boolean z;
        rd7 messagesController = getMessagesController();
        long j = this.a;
        w8d b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(s98.i(j, "user_id"), null));
            return;
        }
        if (i == 2 || i == 3) {
            n0(i == 3);
            return;
        }
        if (i == 4) {
            z = true;
        } else {
            if (i != 5) {
                if (i == 6) {
                    String p = b2 == null ? null : hif.p(b2);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, md6.M0(2131752925, null)), 500);
                        return;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && b2 != null) {
                    sk.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                }
                if (i == 8) {
                    ss0 ss0Var = new ss0(this, c == true ? 1 : 0);
                    if (k0()) {
                        getMessagesController().y5(ss0Var, j);
                        return;
                    } else {
                        ss0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    yu0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        ic9.A0(this.currentAccount, getParentActivity(), d41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().L(this.a, 0L, z);
        d41.A(this, z, getResourceProvider()).j();
        x0();
    }

    public final void n0(boolean z) {
        if (r0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        ku1 ku1Var = new ku1(bundle);
        presentFragment(ku1Var);
        if (z) {
            pm.i3(new h00(ku1Var, (byte) 1), 300L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        sq sqVar;
        zm0 zm0Var;
        ku1 r0 = r0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (r0 != null && this.c != null && !pm.S1()) {
            a actionBar = r0.getActionBar();
            yq1 yq1Var = r0.t1;
            Rect rect = new Rect();
            if (actionBar != null && yq1Var != null && yq1Var.getVisibility() == 0 && (zm0Var = actionBar.a) != null && !actionBar.U0 && actionBar.A1) {
                zm0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    sqVar = new sq((byte) 2);
                    RectF rectF = (RectF) sqVar.a;
                    sqVar.e = actionBar;
                    sqVar.f = yq1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    s0(yq1Var.e, iArr, (RectF) sqVar.b);
                    s0(yq1Var.getTitleTextView(), iArr, (RectF) sqVar.c);
                    s0(yq1Var.getSubtitleTextView(), iArr, (RectF) sqVar.d);
                    if (sqVar != null && this.d != null) {
                        this.s = sqVar;
                        this.w = false;
                        float f = 1.0f;
                        v0(!z ? 0.0f : 1.0f);
                        float f2 = 0.0f;
                        animatorSet = new AnimatorSet();
                        if (!z) {
                            f2 = 1.0f;
                            f = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                        ofFloat.addUpdateListener(new f0(this, (byte) 20));
                        animatorSet.playTogether(ofFloat);
                        animatorSet.setDuration(!z ? 260L : 220L);
                        animatorSet.setInterpolator(!z ? I : q33.g);
                        animatorSet.addListener(new k8(this, sqVar, runnable, b));
                        this.y = animatorSet;
                        ar6 ar6Var = new ar6((Object) this, (Object) animatorSet, (Object) sqVar, (byte) 25);
                        if (!z) {
                            pm.i3(new us0(this, animatorSet, System.currentTimeMillis(), ar6Var), 16L);
                            return animatorSet;
                        }
                        ar6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        sqVar = null;
        if (sqVar != null) {
            this.s = sqVar;
            this.w = false;
            float f3 = 1.0f;
            v0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new f0(this, (byte) 20));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? I : q33.g);
            animatorSet.addListener(new k8(this, sqVar, runnable, b));
            this.y = animatorSet;
            ar6 ar6Var2 = new ar6((Object) this, (Object) animatorSet, (Object) sqVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rd7 messagesController = getMessagesController();
        long j = this.a;
        w8d b2 = messagesController.b2(Long.valueOf(j));
        if (b2 == null) {
            return false;
        }
        x8d c2 = getMessagesController().c2(j);
        this.b = c2;
        if (c2 == null) {
            getMessagesController().i3(b2, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, jq7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, jq7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, jq7.r);
        xs0 xs0Var = this.d;
        if (xs0Var != null) {
            xs0Var.a();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        xs0 xs0Var = this.d;
        if (xs0Var != null) {
            xs0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        xs0 xs0Var = this.d;
        if (xs0Var != null) {
            xs0Var.setActive(true);
            this.d.j();
        }
        x0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            pm.i3(new ss0(this, (byte) 0), 32L);
        }
    }

    public final void p0(RectF rectF) {
        sq sqVar = this.s;
        if (sqVar != null) {
            RectF rectF2 = (RectF) sqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(pm.V1(rectF2.left, 0.0f, f), pm.V1(rectF2.top, 0.0f, f), pm.V1(rectF2.right, this.c.getWidth(), f), pm.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final ku1 r0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof ku1) {
                ku1 ku1Var = (ku1) eVar;
                if (ku1Var.a() == this.a) {
                    return ku1Var;
                }
            }
        }
        return null;
    }

    public final void t0() {
        if (Build.VERSION.SDK_INT < 26 || this.c == null || getParentActivity() == null || !this.c.isAttachedToWindow()) {
            return;
        }
        int[] iArr = new int[2];
        this.c.getLocationInWindow(iArr);
        int max = Math.max(1, this.d.x.top);
        int i = iArr[0];
        Rect rect = new Rect(i, iArr[1], this.c.getWidth() + i, iArr[1] + max);
        if (rect.width() > 0) {
            Bitmap createBitmap = Bitmap.createBitmap(16, 4, Bitmap.Config.ARGB_8888);
            try {
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new xl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public final float u0() {
        ey9 ey9Var;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (ey9Var = this.c) == null || ey9Var.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(float f) {
        this.x = f;
        ey9 ey9Var = this.c;
        if (ey9Var != null) {
            ey9Var.invalidate();
            this.d.invalidateOutline();
            xs0 xs0Var = this.d;
            sq sqVar = this.s;
            float f2 = 1.0f;
            xs0Var.setAlpha((sqVar == null || this.w) ? sqVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            sja sjaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            sjaVar.setAlpha(f2);
        }
        vs0 vs0Var = this.e;
        if (vs0Var != null) {
            vs0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void w0(int i, boolean z) {
        zja zjaVar = this.f;
        if (z) {
            zjaVar.T(i);
        } else {
            zjaVar.u(i);
        }
    }

    public final void x0() {
        if (this.f == null) {
            return;
        }
        boolean t2 = getMessagesController().t2(this.a, 0L, null);
        boolean k0 = k0();
        w0(4, !t2);
        w0(5, t2);
        w0(7, !k0);
        w0(8, k0);
    }

    public final void y0() {
        boolean z = i21.a;
        x8d x8dVar = this.b;
        ohb ohbVar = x8dVar != null ? x8dVar.bot_profile_widget : null;
        xs0 xs0Var = this.d;
        if (xs0Var != null) {
            if (ohbVar != null) {
                xs0Var.setWidget(ohbVar);
                this.d.j();
            } else {
                if (x8dVar == null || this.h || this.finishing) {
                    return;
                }
                this.h = true;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", this.a);
                presentFragment(new ProfileActivity(bundle, null), true);
            }
        }
    }
}
