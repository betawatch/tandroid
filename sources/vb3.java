// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vb3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {cyb.Qj, cyb.Rj, cyb.Uj, cyb.Tj, cyb.Sj, cyb.Yj, cyb.Zj};
    public static final int[] w = {R.drawable.msg_filled_data_videos, R.drawable.msg_filled_data_files, R.drawable.msg_filled_data_photos, R.drawable.msg_filled_data_messages, R.drawable.msg_filled_data_music, R.drawable.msg_filled_data_voice, R.drawable.msg_filled_data_calls};
    public static final int[] x = {2131748477, 2131748486, 2131748481, 2131748160, 2131748483, 2131748493, 2131752570};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public dtc a;
    public ctc b;
    public FrameLayout c;
    public View d;
    public final qh9 e;
    public boolean f;
    public int h;
    public int n;

    public vb3() {
        super(null);
        this.e = new qh9(0, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131748009, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        ezb.h(cyb.U6, null, b6Var);
        dtc dtcVar = new dtc(context, null);
        this.a = dtcVar;
        dtcVar.setAdapter(new yo2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.l(-2, true);
        b6Var.addView(this.a, h3f.e(-1, -1, rv7.D1));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, h3f.e(-1, 0, 48));
        this.d.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(oh0.h(this.h) - bm.M(9.66f));
        this.c.addView(this.b, h3f.c(48.0f, -1));
        this.c.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        FrameLayout frameLayout = this.c;
        rm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(q4e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        dtc dtcVar2 = this.a;
        bva bvaVar = this.simpleActionBar;
        yxb yxbVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = dtcVar2;
        baseSimpleGlass.a.c(dtcVar2);
        baseSimpleGlass.l(b6Var, bvaVar, yxbVar);
        getBaseSimpleGlass().p = new nh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, h3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yxb getResourceProvider() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.f ? super.isLightStatusBar() : bm.B(cyb.v0(null, cyb.q8, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= bm.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        return this.a.getCurrentPosition() == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(oh0.h(i2) - bm.M(9.66f));
        this.d.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            sb3 sb3Var = (sb3) it.next();
            vb3 vb3Var = sb3Var.x3;
            oh0.i(sb3Var, vb3Var.h, vb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            rv7.e().k(rv7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void y0() {
        View currentView = this.a.getCurrentView();
        if (currentView instanceof sb3) {
            sb3 sb3Var = (sb3) currentView;
            sb3Var.j1(new ob3(sb3Var));
        }
    }
}
