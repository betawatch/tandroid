// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zi1 extends FrameLayout implements vxb {
    public final yxb a;
    public final syb b;
    public final nb6 c;
    public final int d;
    public int e;

    public zi1(int i, yxb yxbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = yxbVar;
        syb sybVar = new syb(activity, yxbVar, (byte) 1);
        this.b = sybVar;
        sybVar.setPadding(bm.M(6.0f), bm.M(5.0f), bm.M(6.0f), 0);
        sybVar.setClipToPadding(false);
        sybVar.setAdapter(new xi1(this, activity, yxbVar, i));
        nb6 nb6Var = new nb6();
        this.c = nb6Var;
        nb6Var.i1(0);
        sybVar.setLayoutManager(nb6Var);
        addView(sybVar, h3f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        bj7 bj7Var = lj7.s1(this.d).H3;
        int i2 = 0;
        if (bj7Var != null) {
            ArrayList arrayList = bj7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                if (((aj7) arrayList.get(i3)).c == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 != this.e) {
            this.e = i2;
            if (!z) {
                this.c.g1(i2, (bm.q.x - bm.M(56.0f)) / 2);
            }
            bm.e0(this.b, new va((byte) 1, this, z));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            ViewParent parent = getParent();
            boolean z = true;
            if (!canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                z = false;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // vxb
    public final void updateColors() {
        bm.e0(this.b, new y0(this, lj7.s1(this.d).H3, (byte) 16));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
