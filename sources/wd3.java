// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wd3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {fqd.Qj, fqd.Rj, fqd.Uj, fqd.Tj, fqd.Sj, fqd.Yj, fqd.Zj};
    public static final int[] w = {R.drawable.msg_filled_data_videos, R.drawable.msg_filled_data_files, R.drawable.msg_filled_data_photos, R.drawable.msg_filled_data_messages, R.drawable.msg_filled_data_music, R.drawable.msg_filled_data_voice, R.drawable.msg_filled_data_calls};
    public static final int[] x = {2131748398, 2131748407, 2131748402, 2131748083, 2131748404, 2131748414, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public qne a;
    public pne b;
    public FrameLayout c;
    public View d;
    public final cp9 e;
    public boolean f;
    public int h;
    public int n;

    public wd3() {
        super(null);
        this.e = new cp9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (currentView instanceof td3) {
            td3 td3Var = (td3) currentView;
            td3Var.k1(new pd3(td3Var));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131747932, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 11);
        hrd.h(fqd.U6, null, b6Var);
        qne qneVar = new qne(context, null);
        this.a = qneVar;
        qneVar.setAdapter(new wq2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, hyg.e(-1, -1, q28.D1));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, hyg.e(-1, 0, 48));
        this.d.getLayoutParams().height = an.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(wi0.h(this.h) - an.M(9.66f));
        this.c.addView(this.b, hyg.c(48.0f, -1));
        this.c.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        FrameLayout frameLayout = this.c;
        eo0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(d0g.m(this.resourceProvider));
        c.r(an.M(9.66f));
        c.s(an.M(18.0f));
        frameLayout.setBackground(c);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        qne qneVar2 = this.a;
        o3b o3bVar = this.simpleActionBar;
        bqd bqdVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = qneVar2;
        baseSimpleGlass.a.c(qneVar2);
        baseSimpleGlass.l(b6Var, o3bVar, bqdVar);
        getBaseSimpleGlass().p = new vi0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, hyg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.f ? super.isLightStatusBar() : an.B(fqd.v0(null, fqd.q8, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= an.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        return this.a.getCurrentPosition() == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(wi0.h(i2) - an.M(9.66f));
        this.d.getLayoutParams().height = an.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            td3 td3Var = (td3) it.next();
            wd3 wd3Var = td3Var.z3;
            wi0.i(td3Var, wd3Var.h, wd3Var.n, an.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            q28.e().k(q28.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
