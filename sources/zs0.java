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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zs0 extends e implements zu7 {
    public static final t63 F = new t63(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public pu c;
    public at0 d;
    public ys0 e;
    public eua f;
    public boolean h;
    public final ts0 n;
    public float r;
    public dq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public zs0(Bundle bundle) {
        super(bundle);
        this.n = new ts0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static zs0 f0(int i, long j) {
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
        if (X1 == null || !X1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull Y1 = xi7.s1(i).Y1(j);
        boolean z = o21.a;
        if (Y1 == null || Y1.bot_profile_widget == null) {
            return null;
        }
        return new zs0(j07.k(j, "user_id"));
    }

    public static void k0(View view, int[] iArr, RectF rectF) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 9));
        eua a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(kh6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, kh6.M0(2131752980, null));
        this.f.e(2, R.drawable.msg_discussion, kh6.M0(2131752986, null));
        this.f.e(3, R.drawable.msg_search, kh6.M0(2131745500, null));
        this.f.e(4, R.drawable.msg_mute, kh6.M0(2131748049, null));
        this.f.e(5, R.drawable.msg_unmute, kh6.M0(2131743437, null));
        this.f.e(6, R.drawable.msg_share, kh6.M0(2131752956, null));
        this.f.e(7, R.drawable.msg_block2, kh6.M0(2131752981, null));
        this.f.e(8, R.drawable.msg_retry, kh6.M0(2131752969, null));
        this.f.e(9, R.drawable.menu_privacy_policy, kh6.M0(2131752987, null));
        this.f.e(10, R.drawable.msg_report, kh6.M0(2131745895, null));
        p0();
        this.c = new pu(this, context);
        this.d = new at0(context, this.currentAccount, this.a, getResourceProvider(), new ws0(this));
        pu puVar = this.c;
        lh0 lh0Var = new lh0(this, (byte) 12);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(puVar, lh0Var);
        this.c.addView(this.d, k1f.c(-1.0f, -1));
        this.fragmentView = this.c;
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new us0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        ys0 ys0Var = new ys0(this, context, baseSimpleGlass);
        this.e = ys0Var;
        this.c.addView(ys0Var, k1f.c(-1.0f, -1));
        qm0 qm0Var = this.e.a;
        qm0Var.q(v2e.l(getResourceProvider()));
        qm0Var.r(bm.M(6.0f));
        this.e.c();
        q0();
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        at0 at0Var;
        if (i == dv7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                q0();
                p0();
                return;
            }
            return;
        }
        if (i == 2) {
            ys0 ys0Var = this.e;
            if (ys0Var != null) {
                ys0Var.c();
            }
            p0();
            return;
        }
        if (i != dv7.r || (at0Var = this.d) == null) {
            return;
        }
        at0Var.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final boolean e0() {
        if (getMessagesController().z0.indexOfKey(this.a) >= 0) {
            return true;
        }
        TLRPC.UserFull userFull = this.b;
        return userFull != null && userFull.blocked;
    }

    public final void g0(int i) {
        boolean z;
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(j07.k(j, "user_id"), null));
            return;
        }
        if (i == 2 || i == 3) {
            h0(i == 3);
            return;
        }
        if (i == 4) {
            z = true;
        } else {
            if (i != 5) {
                if (i == 6) {
                    String p = X1 == null ? null : bkc.p(X1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().P2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, kh6.M0(2131752956, null)), 500);
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && X1 != null) {
                    dk.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    ts0 ts0Var = new ts0(this, c == true ? 1 : 0);
                    if (e0()) {
                        getMessagesController().u5(ts0Var, j);
                        return;
                    } else {
                        ts0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    fv0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        tj9.z0(this.currentAccount, getParentActivity(), m41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        m41.A(this, z, getResourceProvider()).j();
        p0();
    }

    public final void h0(boolean z) {
        if (j0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        kw1 kw1Var = new kw1(bundle);
        presentFragment(kw1Var);
        if (z) {
            bm.g3(new xz(kw1Var, (byte) 1), 300L);
        }
    }

    public final void i0(RectF rectF) {
        dq dqVar = this.s;
        if (dqVar != null) {
            RectF rectF2 = (RectF) dqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(bm.U1(rectF2.left, 0.0f, f), bm.U1(rectF2.top, 0.0f, f), bm.U1(rectF2.right, this.c.getWidth(), f), bm.U1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = bm.B(getThemedColor(nwb.d6));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final kw1 j0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof kw1) {
                kw1 kw1Var = (kw1) eVar;
                if (kw1Var.a() == this.a) {
                    return kw1Var;
                }
            }
        }
        return null;
    }

    public final void l0() {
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new jl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final float m0() {
        pu puVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (puVar = this.c) == null || puVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void n0(float f) {
        this.x = f;
        pu puVar = this.c;
        if (puVar != null) {
            puVar.invalidate();
            this.d.invalidateOutline();
            at0 at0Var = this.d;
            dq dqVar = this.s;
            float f2 = 1.0f;
            at0Var.setAlpha((dqVar == null || this.w) ? dqVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            xta xtaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            xtaVar.setAlpha(f2);
        }
        ys0 ys0Var = this.e;
        if (ys0Var != null) {
            ys0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i, boolean z) {
        eua euaVar = this.f;
        if (z) {
            euaVar.S(i);
        } else {
            euaVar.u(i);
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
        dq dqVar;
        qm0 qm0Var;
        kw1 j0 = j0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (j0 != null && this.c != null && !bm.R1()) {
            a actionBar = j0.getActionBar();
            cs1 cs1Var = j0.p1;
            Rect rect = new Rect();
            if (actionBar != null && cs1Var != null && cs1Var.getVisibility() == 0 && (qm0Var = actionBar.a) != null && !actionBar.R0 && actionBar.x1) {
                qm0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    dqVar = new dq((byte) 2);
                    RectF rectF = (RectF) dqVar.a;
                    dqVar.e = actionBar;
                    dqVar.f = cs1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    k0(cs1Var.e, iArr, (RectF) dqVar.b);
                    k0(cs1Var.getTitleTextView(), iArr, (RectF) dqVar.c);
                    k0(cs1Var.getSubtitleTextView(), iArr, (RectF) dqVar.d);
                    if (dqVar != null && this.d != null) {
                        this.s = dqVar;
                        this.w = false;
                        float f = 1.0f;
                        n0(!z ? 0.0f : 1.0f);
                        float f2 = 0.0f;
                        animatorSet = new AnimatorSet();
                        if (!z) {
                            f2 = 1.0f;
                            f = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                        ofFloat.addUpdateListener(new g0(this, (byte) 20));
                        animatorSet.playTogether(ofFloat);
                        animatorSet.setDuration(!z ? 260L : 220L);
                        animatorSet.setInterpolator(!z ? F : t63.g);
                        animatorSet.addListener(new k8(this, dqVar, runnable, b));
                        this.y = animatorSet;
                        wx6 wx6Var = new wx6((Object) this, (Object) animatorSet, (Object) dqVar, (byte) 25);
                        if (!z) {
                            bm.g3(new xs0(this, animatorSet, System.currentTimeMillis(), wx6Var), 16L);
                            return animatorSet;
                        }
                        wx6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        dqVar = null;
        if (dqVar != null) {
            this.s = dqVar;
            this.w = false;
            float f3 = 1.0f;
            n0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new g0(this, (byte) 20));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? F : t63.g);
            animatorSet.addListener(new k8(this, dqVar, runnable, b));
            this.y = animatorSet;
            wx6 wx6Var2 = new wx6((Object) this, (Object) animatorSet, (Object) dqVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 == null) {
            return false;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        this.b = Y1;
        if (Y1 == null) {
            getMessagesController().f3(X1, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, dv7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, dv7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.r);
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.c();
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
            this.d.k();
        }
        p0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            bm.g3(new ts0(this, (byte) 0), 32L);
        }
    }

    public final void p0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean e0 = e0();
        o0(4, !p2);
        o0(5, p2);
        o0(7, !e0);
        o0(8, e0);
    }

    public final void q0() {
        boolean z = o21.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        at0 at0Var = this.d;
        if (at0Var != null) {
            if (tL_botProfileWidget != null) {
                at0Var.setWidget(tL_botProfileWidget);
                this.d.k();
            } else {
                if (userFull == null || this.h || this.finishing) {
                    return;
                }
                this.h = true;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", this.a);
                presentFragment(new ProfileActivity(bundle, null), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
