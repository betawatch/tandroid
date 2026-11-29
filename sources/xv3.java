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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xv3 extends e {
    public uh2 E;
    public uv3 a;
    public u99 b;
    public hw5 c;
    public ImageView d;
    public final ArrayList e;
    public wv3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public xv3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().k4(arrayList2, true);
        getMessagesController().d4(arrayList3, true);
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        hm.d3(new ke3(this, (byte) 22), 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(nd6.M0(2131742476, null));
        } else {
            aVar.setTitle(nd6.M0(2131742467, null));
        }
        this.actionBar.u().e(1, nd6.M0(2131751287, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 14));
        this.a = new uv3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        asb.h(brb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.setLayoutManager(new v66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((hd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        hw5 hw5Var = new hw5(new vv3(this));
        this.c = hw5Var;
        hw5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new si2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        fv5 fv5Var;
        int i2;
        if (i == this.h) {
            gv5 gv5Var = new gv5(context, this.currentAccount, null, 0L, this, null);
            gv5Var.g2 = new ks3(this, (byte) 3);
            op7.f(gv5Var.a).b(gv5Var, op7.r);
            gv5Var.h2 = new ArrayList(ye7.t1(gv5Var.a).F);
            gv5Var.P0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                fv5Var = gv5Var.O1;
                if (i3 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i3);
                long longValue = l.longValue();
                boolean y = fh3.y(longValue);
                int i4 = gv5Var.a;
                te5 te5Var = new te5(fv5Var.getContext(), y ? ye7.t1(i4).N0(Long.valueOf(-longValue)) : ye7.t1(i4).Y1(l));
                fv5Var.a(te5Var, false);
                te5Var.setOnClickListener(gv5Var.l2);
                i3++;
            }
            gv5Var.O0(false);
            int childCount = fv5Var.getChildCount();
            Point point = hm.q;
            boolean z = point.x < point.y;
            if (hm.O1() || z) {
                gv5Var.m2 = hm.L(144.0f);
            } else {
                gv5Var.m2 = hm.L(56.0f);
            }
            boolean O1 = hm.O1();
            int i5 = point.x;
            if (O1) {
                i2 = (int) (Math.min(i5, point.y) * 0.8f);
            } else {
                if (!z) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(hm.L(480.0f), point.x));
                }
                i2 = i5;
            }
            int L = i2 - hm.L(26.0f);
            int L2 = hm.L(10.0f);
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = fv5Var.getChildAt(i7);
                if (childAt instanceof te5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), TLObject.FLAG_30));
                    if (childAt.getMeasuredWidth() + i6 > L) {
                        L2 = mk9.w(8.0f, childAt.getMeasuredHeight(), L2);
                        i6 = 0;
                    }
                    i6 = mk9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
            }
            int L3 = hm.L(42.0f) + L2;
            int min = gv5Var.g2 != null ? gv5Var.a2 ? Math.min(gv5Var.m2, L3) : 0 : b10.d(52.0f, Math.min(gv5Var.m2, L3), 0);
            int i8 = gv5Var.o2;
            int L4 = gv5Var.Z1.m() > 0 ? hm.L(56.0f) : 0;
            gv5Var.o2 = L4;
            if (min != gv5Var.i2 || i8 != L4) {
                gv5Var.i2 = min;
            }
            showDialog(gv5Var);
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
        uv3 uv3Var = this.a;
        if (uv3Var != null) {
            uv3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        int i = brb.q6;
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, i));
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
        bl3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
