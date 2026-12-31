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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zs0 extends e implements ss7 {
    public static final t43 I = new t43(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public t8d b;
    public o2a c;
    public at0 d;
    public ys0 e;
    public woa f;
    public boolean h;
    public final vs0 n;
    public float r;
    public sq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public zs0(Bundle bundle) {
        super(bundle);
        this.n = new vs0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static zs0 m0(int i, long j) {
        s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
        if (b2 == null || !b2.bot || z.a()) {
            return null;
        }
        t8d c2 = gg7.w1(i).c2(j);
        boolean z = n21.a;
        if (c2 == null || c2.bot_profile_widget == null) {
            return null;
        }
        return new zs0(dd8.i(j, "user_id"));
    }

    public static void r0(View view, int[] iArr, RectF rectF) {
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
        woa a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(rf6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, rf6.M0(2131752949, null));
        this.f.e(2, R.drawable.msg_discussion, rf6.M0(2131752955, null));
        this.f.e(3, R.drawable.msg_search, rf6.M0(2131745365, null));
        this.f.e(4, R.drawable.msg_mute, rf6.M0(2131747915, null));
        this.f.e(5, R.drawable.msg_unmute, rf6.M0(2131743262, null));
        this.f.e(6, R.drawable.msg_share, rf6.M0(2131752925, null));
        this.f.e(7, R.drawable.msg_block2, rf6.M0(2131752950, null));
        this.f.e(8, R.drawable.msg_retry, rf6.M0(2131752938, null));
        this.f.e(9, R.drawable.menu_privacy_policy, rf6.M0(2131752956, null));
        this.f.e(10, R.drawable.msg_report, rf6.M0(2131745760, null));
        w0();
        this.c = new o2a(this, context);
        this.d = new at0(context, this.currentAccount, this.a, getResourceProvider(), new tm6(this, (byte) 9));
        o2a o2aVar = this.c;
        uf0 uf0Var = new uf0(this, (byte) 14);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(o2aVar, uf0Var);
        this.c.addView(this.d, g2i.c(-1.0f, -1));
        this.fragmentView = this.c;
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new xc0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        ys0 ys0Var = new ys0(this, context, baseSimpleGlass);
        this.e = ys0Var;
        this.c.addView(ys0Var, g2i.c(-1.0f, -1));
        cn0 cn0Var = this.e.a;
        cn0Var.q(u3h.m(getResourceProvider()));
        cn0Var.r(pm.M(6.0f));
        this.e.c();
        x0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        at0 at0Var;
        if (i == ws7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (t8d) objArr[1];
                x0();
                w0();
                return;
            }
            return;
        }
        if (i == 2) {
            ys0 ys0Var = this.e;
            if (ys0Var != null) {
                ys0Var.c();
            }
            w0();
            return;
        }
        if (i != ws7.r || (at0Var = this.d) == null) {
            return;
        }
        at0Var.j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = pm.B(getThemedColor(ave.X5));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean l0() {
        if (getMessagesController().C0.indexOfKey(this.a) >= 0) {
            return true;
        }
        t8d t8dVar = this.b;
        return t8dVar != null && t8dVar.blocked;
    }

    public final void n0(int i) {
        boolean z;
        gg7 messagesController = getMessagesController();
        long j = this.a;
        s8d b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(dd8.i(j, "user_id"), null));
            return;
        }
        if (i == 2 || i == 3) {
            o0(i == 3);
            return;
        }
        if (i == 4) {
            z = true;
        } else {
            if (i != 5) {
                if (i == 6) {
                    String p = b2 == null ? null : iif.p(b2);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, rf6.M0(2131752925, null)), 500);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && b2 != null) {
                    sk.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                }
                if (i == 8) {
                    vs0 vs0Var = new vs0(this, c == true ? 1 : 0);
                    if (l0()) {
                        getMessagesController().y5(vs0Var, j);
                        return;
                    } else {
                        vs0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    cv0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        bg9.z0(this.currentAccount, getParentActivity(), j41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().J(this.a, 0L, z);
        j41.A(this, z, getResourceProvider()).j();
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(boolean z) {
        if (q0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        wu1 wu1Var = new wu1(bundle);
        presentFragment(wu1Var);
        if (z) {
            pm.i3(new i00(wu1Var, (byte) 1), 300L);
        }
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
        cn0 cn0Var;
        wu1 q0 = q0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (q0 != null && this.c != null && !pm.S1()) {
            a actionBar = q0.getActionBar();
            fr1 fr1Var = q0.t1;
            Rect rect = new Rect();
            if (actionBar != null && fr1Var != null && fr1Var.getVisibility() == 0 && (cn0Var = actionBar.a) != null && !actionBar.U0 && actionBar.A1) {
                cn0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    sqVar = new sq((byte) 2);
                    RectF rectF = (RectF) sqVar.a;
                    sqVar.e = actionBar;
                    sqVar.f = fr1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    r0(fr1Var.e, iArr, (RectF) sqVar.b);
                    r0(fr1Var.getTitleTextView(), iArr, (RectF) sqVar.c);
                    r0(fr1Var.getSubtitleTextView(), iArr, (RectF) sqVar.d);
                    if (sqVar != null && this.d != null) {
                        this.s = sqVar;
                        this.w = false;
                        float f = 1.0f;
                        u0(!z ? 0.0f : 1.0f);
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
                        animatorSet.setInterpolator(!z ? I : t43.g);
                        animatorSet.addListener(new k8(this, sqVar, runnable, b));
                        this.y = animatorSet;
                        ft6 ft6Var = new ft6((Object) this, (Object) animatorSet, (Object) sqVar, (byte) 25);
                        if (!z) {
                            pm.i3(new xs0(this, animatorSet, System.currentTimeMillis(), ft6Var), 16L);
                            return animatorSet;
                        }
                        ft6Var.run();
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
            u0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new f0(this, (byte) 20));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? I : t43.g);
            animatorSet.addListener(new k8(this, sqVar, runnable, b));
            this.y = animatorSet;
            ft6 ft6Var2 = new ft6((Object) this, (Object) animatorSet, (Object) sqVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        gg7 messagesController = getMessagesController();
        long j = this.a;
        s8d b2 = messagesController.b2(Long.valueOf(j));
        if (b2 == null) {
            return false;
        }
        t8d c2 = getMessagesController().c2(j);
        this.b = c2;
        if (c2 == null) {
            getMessagesController().i3(b2, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, ws7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, ws7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.r);
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.f();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.setActive(true);
            this.d.j();
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            pm.i3(new vs0(this, (byte) 0), 32L);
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

    public final wu1 q0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof wu1) {
                wu1 wu1Var = (wu1) eVar;
                if (wu1Var.a() == this.a) {
                    return wu1Var;
                }
            }
        }
        return null;
    }

    public final void s0() {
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
                qe4.g(e, true);
            }
        }
    }

    public final float t0() {
        o2a o2aVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (o2aVar = this.c) == null || o2aVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void u0(float f) {
        this.x = f;
        o2a o2aVar = this.c;
        if (o2aVar != null) {
            o2aVar.invalidate();
            this.d.invalidateOutline();
            at0 at0Var = this.d;
            sq sqVar = this.s;
            float f2 = 1.0f;
            at0Var.setAlpha((sqVar == null || this.w) ? sqVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            poa poaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            poaVar.setAlpha(f2);
        }
        ys0 ys0Var = this.e;
        if (ys0Var != null) {
            ys0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, boolean z) {
        woa woaVar = this.f;
        if (z) {
            woaVar.T(i);
        } else {
            woaVar.u(i);
        }
    }

    public final void w0() {
        if (this.f == null) {
            return;
        }
        boolean t2 = getMessagesController().t2(this.a, 0L, null);
        boolean l0 = l0();
        v0(4, !t2);
        v0(5, t2);
        v0(7, !l0);
        v0(8, l0);
    }

    public final void x0() {
        boolean z = n21.a;
        t8d t8dVar = this.b;
        xmb xmbVar = t8dVar != null ? t8dVar.bot_profile_widget : null;
        at0 at0Var = this.d;
        if (at0Var != null) {
            if (xmbVar != null) {
                at0Var.setWidget(xmbVar);
                this.d.j();
            } else {
                if (t8dVar == null || this.h || this.finishing) {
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
