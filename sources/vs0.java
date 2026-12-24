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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vs0 extends e implements tw7 {
    public static final a73 F = new a73(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public k9a c;
    public ws0 d;
    public us0 e;
    public kxa f;
    public boolean h;
    public final qs0 n;
    public float r;
    public eq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public vs0(Bundle bundle) {
        super(bundle);
        this.n = new qs0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static vs0 f0(int i, long j) {
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
        if (Z1 == null || !Z1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull a2 = pk7.u1(i).a2(j);
        boolean z = l21.a;
        if (a2 == null || a2.bot_profile_widget == null) {
            return null;
        }
        return new vs0(j47.k(j, "user_id"));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 10));
        kxa a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(wi6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, wi6.M0(2131752981, null));
        this.f.e(2, R.drawable.msg_discussion, wi6.M0(2131752987, null));
        this.f.e(3, R.drawable.msg_search, wi6.M0(2131745426, null));
        this.f.e(4, R.drawable.msg_mute, wi6.M0(2131747976, null));
        this.f.e(5, R.drawable.msg_unmute, wi6.M0(2131743326, null));
        this.f.e(6, R.drawable.msg_share, wi6.M0(2131752957, null));
        this.f.e(7, R.drawable.msg_block2, wi6.M0(2131752982, null));
        this.f.e(8, R.drawable.msg_retry, wi6.M0(2131752970, null));
        this.f.e(9, R.drawable.menu_privacy_policy, wi6.M0(2131752988, null));
        this.f.e(10, R.drawable.msg_report, wi6.M0(2131745821, null));
        q0();
        this.c = new k9a(this, context);
        this.d = new ws0(context, this.currentAccount, this.a, getResourceProvider(), new ss0(this));
        k9a k9aVar = this.c;
        mh0 mh0Var = new mh0(this, (byte) 12);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(k9aVar, mh0Var);
        this.c.addView(this.d, n6f.c(-1.0f, -1));
        this.fragmentView = this.c;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new jc0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        us0 us0Var = new us0(this, context, baseSimpleGlass);
        this.e = us0Var;
        this.c.addView(us0Var, n6f.c(-1.0f, -1));
        qm0 qm0Var = this.e.a;
        qm0Var.q(v7e.m(getResourceProvider()));
        qm0Var.r(bm.M(6.0f));
        this.e.c();
        r0();
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ws0 ws0Var;
        if (i == xw7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                r0();
                q0();
                return;
            }
            return;
        }
        if (i == 2) {
            us0 us0Var = this.e;
            if (us0Var != null) {
                us0Var.c();
            }
            q0();
            return;
        }
        if (i != xw7.r || (ws0Var = this.d) == null) {
            return;
        }
        ws0Var.k();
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
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User Z1 = messagesController.Z1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(j47.k(j, "user_id"), null));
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
                    String p = Z1 == null ? null : moc.p(Z1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().P2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, wi6.M0(2131752957, null)), 500);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && Z1 != null) {
                    dk.r(this, false, null, Z1, false, true, false, true, new o(this, Z1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    qs0 qs0Var = new qs0(this, c == true ? 1 : 0);
                    if (e0()) {
                        getMessagesController().w5(qs0Var, j);
                        return;
                    } else {
                        qs0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    bv0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        mm9.A0(this.currentAccount, getParentActivity(), j41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        j41.A(this, z, getResourceProvider()).j();
        q0();
    }

    public final void h0(boolean z) {
        if (j0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        zv1 zv1Var = new zv1(bundle);
        presentFragment(zv1Var);
        if (z) {
            bm.h3(new yz(zv1Var, (byte) 1), 300L);
        }
    }

    public final void i0(RectF rectF) {
        eq eqVar = this.s;
        if (eqVar != null) {
            RectF rectF2 = (RectF) eqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(bm.V1(rectF2.left, 0.0f, f), bm.V1(rectF2.top, 0.0f, f), bm.V1(rectF2.right, this.c.getWidth(), f), bm.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = bm.B(getThemedColor(p0c.X5));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final zv1 j0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                if (zv1Var.a() == this.a) {
                    return zv1Var;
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
                zf4.g(e, true);
            }
        }
    }

    public final float m0() {
        k9a k9aVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (k9aVar = this.c) == null || k9aVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void n0(float f) {
        this.x = f;
        k9a k9aVar = this.c;
        if (k9aVar != null) {
            k9aVar.invalidate();
            this.d.invalidateOutline();
            ws0 ws0Var = this.d;
            eq eqVar = this.s;
            float f2 = 1.0f;
            ws0Var.setAlpha((eqVar == null || this.w) ? eqVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            dxa dxaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            dxaVar.setAlpha(f2);
        }
        us0 us0Var = this.e;
        if (us0Var != null) {
            us0Var.invalidate();
        }
        this.glassEngine.g();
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
        eq eqVar;
        qm0 qm0Var;
        zv1 j0 = j0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (j0 != null && this.c != null && !bm.S1()) {
            a actionBar = j0.getActionBar();
            sr1 sr1Var = j0.q1;
            Rect rect = new Rect();
            if (actionBar != null && sr1Var != null && sr1Var.getVisibility() == 0 && (qm0Var = actionBar.a) != null && !actionBar.R0 && actionBar.x1) {
                qm0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    eqVar = new eq((byte) 2);
                    RectF rectF = (RectF) eqVar.a;
                    eqVar.e = actionBar;
                    eqVar.f = sr1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    k0(sr1Var.e, iArr, (RectF) eqVar.b);
                    k0(sr1Var.getTitleTextView(), iArr, (RectF) eqVar.c);
                    k0(sr1Var.getSubtitleTextView(), iArr, (RectF) eqVar.d);
                    if (eqVar != null && this.d != null) {
                        this.s = eqVar;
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
                        ofFloat.addUpdateListener(new g0(this, (byte) 19));
                        animatorSet.playTogether(ofFloat);
                        animatorSet.setDuration(!z ? 260L : 220L);
                        animatorSet.setInterpolator(!z ? F : a73.g);
                        animatorSet.addListener(new k8(this, eqVar, runnable, b));
                        this.y = animatorSet;
                        lz6 lz6Var = new lz6((Object) this, (Object) animatorSet, (Object) eqVar, (byte) 24);
                        if (!z) {
                            bm.h3(new ts0(this, animatorSet, System.currentTimeMillis(), lz6Var), 16L);
                            return animatorSet;
                        }
                        lz6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        eqVar = null;
        if (eqVar != null) {
            this.s = eqVar;
            this.w = false;
            float f3 = 1.0f;
            n0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new g0(this, (byte) 19));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? F : a73.g);
            animatorSet.addListener(new k8(this, eqVar, runnable, b));
            this.y = animatorSet;
            lz6 lz6Var2 = new lz6((Object) this, (Object) animatorSet, (Object) eqVar, (byte) 24);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User Z1 = messagesController.Z1(Long.valueOf(j));
        if (Z1 == null) {
            return false;
        }
        TLRPC.UserFull a2 = getMessagesController().a2(j);
        this.b = a2;
        if (a2 == null) {
            getMessagesController().h3(Z1, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, xw7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, xw7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.r);
        ws0 ws0Var = this.d;
        if (ws0Var != null) {
            ws0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ws0 ws0Var = this.d;
        if (ws0Var != null) {
            ws0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ws0 ws0Var = this.d;
        if (ws0Var != null) {
            ws0Var.setActive(true);
            this.d.k();
        }
        q0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            bm.h3(new qs0(this, (byte) 0), 32L);
        }
    }

    public final void p0(int i, boolean z) {
        kxa kxaVar = this.f;
        if (z) {
            kxaVar.S(i);
        } else {
            kxaVar.u(i);
        }
    }

    public final void q0() {
        if (this.f == null) {
            return;
        }
        boolean r2 = getMessagesController().r2(this.a, 0L, null);
        boolean e0 = e0();
        p0(4, !r2);
        p0(5, r2);
        p0(7, !e0);
        p0(8, e0);
    }

    public final void r0() {
        boolean z = l21.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        ws0 ws0Var = this.d;
        if (ws0Var != null) {
            if (tL_botProfileWidget != null) {
                ws0Var.setWidget(tL_botProfileWidget);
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
