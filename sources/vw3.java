// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vw3 extends e {
    public rw3 E;
    public sw3 a;
    public lc9 b;
    public hy5 c;
    public ImageView d;
    public final ArrayList e;
    public uw3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public vw3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().i4(arrayList2, true);
        getMessagesController().b4(arrayList3, true);
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        ol.e3(new bf3(this, (byte) 22), 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(of6.M0(2131742421, null));
        } else {
            aVar.setTitle(of6.M0(2131742412, null));
        }
        this.actionBar.w().e(1, of6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 13));
        this.a = new sw3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        uub.h(wtb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.setLayoutManager(new u86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((yd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        hy5 hy5Var = new hy5(new tw3(this));
        this.c = hy5Var;
        hy5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new aj2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        fx5 fx5Var;
        int i2;
        if (i == this.h) {
            gx5 gx5Var = new gx5(context, this.currentAccount, null, 0L, this, null);
            gx5Var.c2 = new iw3(this, (byte) 1);
            ds7.f(gx5Var.a).b(gx5Var, ds7.r);
            gx5Var.d2 = new ArrayList(yg7.s1(gx5Var.a).F);
            gx5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                fx5Var = gx5Var.K1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = uh3.y(longValue);
                int i4 = gx5Var.a;
                tg5 tg5Var = new tg5(fx5Var.getContext(), y ? yg7.s1(i4).M0(Long.valueOf(-longValue)) : yg7.s1(i4).X1(l));
                fx5Var.a(tg5Var, false);
                tg5Var.setOnClickListener(gx5Var.h2);
                i3++;
            }
            gx5Var.I0(false);
            int childCount = fx5Var.getChildCount();
            Point point = ol.q;
            byte b = point.x >= point.y ? (byte) 0 : (byte) 1;
            if (ol.P1() || b != 0) {
                gx5Var.i2 = ol.M(144.0f);
            } else {
                gx5Var.i2 = ol.M(56.0f);
            }
            boolean P1 = ol.P1();
            int i5 = point.x;
            if (P1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (b == 0) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(ol.M(480.0f), point.x));
                }
                i2 = i5;
            }
            int M = i2 - ol.M(26.0f);
            int M2 = ol.M(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = fx5Var.getChildAt(i7);
                if (childAt instanceof tg5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > M) {
                        M2 = cn9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i6 = 0;
                    }
                    i6 = cn9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int M3 = ol.M(42.0f) + M2;
            int min = gx5Var.c2 != null ? gx5Var.W1 ? Math.min(gx5Var.i2, M3) : 0 : z00.d(52.0f, Math.min(gx5Var.i2, M3), 0);
            int i8 = gx5Var.k2;
            int M4 = gx5Var.V1.m() > 0 ? ol.M(56.0f) : 0;
            gx5Var.k2 = M4;
            if (min != gx5Var.e2 || i8 != M4) {
                gx5Var.e2 = min;
            }
            showDialog(gx5Var);
        }
    }

    public final void e0() {
        this.w = 2;
        this.h = true;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i = this.w;
            this.n = i;
            int size = arrayList.size() + i;
            this.w = size;
            this.r = size;
        }
        int i2 = this.w;
        this.w = i2 + 1;
        this.s = i2;
        sw3 sw3Var = this.a;
        if (sw3Var != null) {
            sw3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G8));
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.E8));
        arrayList.add(new wub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.F8));
        int i = wtb.q6;
        arrayList.add(new wub(this.b, 0, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 0, new Class[]{pqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.E != null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        c0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rl3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
