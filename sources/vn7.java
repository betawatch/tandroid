// default package

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vn7 extends hcc implements ia4 {
    public static final /* synthetic */ int u3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final go7 q3;
    public boolean r3;
    public boolean s3;
    public final /* synthetic */ zn7 t3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vn7(zn7 zn7Var, Context context, int i, f fVar, af afVar, vg vgVar) {
        super(context, r2, r3, false, fVar, afVar, vgVar, r8);
        int i2;
        int i3;
        kqb kqbVar;
        kqb kqbVar2;
        this.t3 = zn7Var;
        i2 = ((e) zn7Var).currentAccount;
        i3 = ((e) zn7Var).classGuid;
        kqbVar = ((e) zn7Var).resourceProvider;
        kqbVar2 = ((e) zn7Var).resourceProvider;
        this.q3 = new go7(zn7Var, kqbVar2, new gn6(this, (byte) 19));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // l99
    public final boolean K0(View view, float f, float f2) {
        if (!(view instanceof la4)) {
            return true;
        }
        la4 la4Var = (la4) view;
        ea4 ea4Var = la4Var.y;
        return la4Var.S <= 0.0f || ea4Var.getVisibility() != 0 || f2 < ((float) ea4Var.getTop()) || f2 > ((float) ea4Var.getBottom());
    }

    public final void O1() {
        boolean z;
        int childCount;
        float top;
        zn7 zn7Var = this.t3;
        if (!zn7Var.U.b()) {
            Iterator it = zn7Var.V.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((xn7) it.next()).b()) {
                        break;
                    }
                } else {
                    Iterator it2 = zn7Var.W.values().iterator();
                    while (it2.hasNext()) {
                        if (((xn7) it2.next()).b()) {
                        }
                    }
                    z = false;
                }
            }
        }
        z = true;
        if ((z || this.s3) && (childCount = getChildCount()) != 0) {
            if (!z) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.s3 = false;
                return;
            }
            tn7 tn7Var = zn7Var.X[this.n3];
            View m = (tn7Var == null || !tn7Var.c) ? null : this.f3.m(tn7Var.e);
            if (m != null) {
                top = (tn7Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += zn7.s0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= zn7.s0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.s3 = true;
        }
    }

    public final void P1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = sc6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z = sc6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            F(motionEvent.getX(), motionEvent.getY());
            return;
        }
        if (actionMasked != 2) {
            if ((actionMasked == 1 || actionMasked == 3) && this.o3) {
                this.o3 = false;
                throw null;
            }
            return;
        }
        float x = (motionEvent.getX() - 0.0f) * f;
        motionEvent.getY();
        if (this.o3) {
            float M = gl.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = me4.A(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.p3) {
                throw null;
            }
            this.p3 = z2;
            if (!z2) {
                throw null;
            }
            try {
                View view = this.t3.fragmentView;
                if (view == null) {
                    throw null;
                }
                view.performHapticFeedback(3, 2);
                throw null;
            } catch (Exception unused) {
                throw null;
            }
        }
    }

    public final boolean Q1(y57 y57Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        zn7 zn7Var = this.t3;
        jb4 jb4Var = zn7Var.a0;
        boolean z = clickableSpan instanceof abc;
        TLRPC.User X1 = z ? zn7Var.getMessagesController().X1(Utilities.A(((abc) clickableSpan).getURL())) : null;
        if (z) {
            if (X1 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof lp4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = sne.b(url, url != null && n01.h(url));
        boolean z2 = b != null && jb4Var.b != null && url.equals(zn7Var.b0) && SystemClock.uptimeMillis() - jb4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            zn7Var.g0(zn7Var.m0(this.n3, y57Var, str, b), false, equals ? n01.C(Uri.parse(url)).toString() : null);
            zn7Var.b0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            zn7Var.getMessagesController().I3(X1, null, zn7Var, 0);
        }
        return true;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.r3 && (view instanceof la4) && ((la4) view).n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof la4) {
            ((la4) view).s();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void j0(View view) {
        if (this.s3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m(Canvas canvas, View view, long j) {
        this.r3 = true;
        drawChild(canvas, view, j);
        this.r3 = false;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        P1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        O1();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o3) {
            P1(motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() != 0) {
            P1(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
