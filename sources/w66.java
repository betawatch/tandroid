// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w66 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public s66 E;
    public Integer E0;
    public gc F;
    public ValueAnimator F0;
    public final Rect G;
    public x3b G0;
    public ViewGroup H;
    public b4b H0;
    public final LinearLayout I;
    public boolean I0;
    public int J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public c7 K0;
    public final boolean L;
    public View L0;
    public final boolean M;
    public final int[] M0;
    public final boolean N;
    public eo0 N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public boolean Q;
    public int R;
    public boolean S;
    public byte T;
    public int U;
    public int V;
    public int W;
    public int X;
    public ArrayList Y;
    public ArrayList Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public float b0;
    public final e c;
    public boolean c0;
    public final bqd d;
    public float d0;
    public final Context e;
    public float e0;
    public final View f;
    public float f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public boolean i0;
    public boolean j;
    public int j0;
    public int k;
    public short k0;
    public int l;
    public boolean l0;
    public p66 m;
    public boolean m0;
    public za5 n;
    public boolean n0;
    public final float[] o;
    public boolean o0;
    public Runnable p;
    public int p0;
    public float q;
    public boolean q0;
    public float r;
    public boolean r0;
    public short s;
    public float s0;
    public boolean t;
    public float t0;
    public boolean u;
    public boolean u0;
    public boolean v;
    public eo0 v0;
    public boolean w;
    public boolean w0;
    public wn0 x;
    public View x0;
    public boolean y;
    public pe y0;
    public boolean z;
    public on1 z0;

    public w66(e eVar, View view, boolean z) {
        ww5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (eVar.getContext() != null) {
            wn0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).M0) || (((eVar instanceof yp3) && ((yp3) eVar).a0) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).K) || ((eVar instanceof jta) && ((jta) eVar).R)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof jw6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            bqd resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            this.s = ((double) an.B(fqd.u0(fqd.X5, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
            this.L = z;
            this.N = true;
            this.M = false;
            E();
            if (itemOptionsGlassColors != null) {
                this.x = itemOptionsGlassColors;
                this.v = true;
                this.s = (short) 26;
            }
        }
    }

    public static void D(View view, ViewGroup viewGroup, float[] fArr) {
        if (view == null || viewGroup == null) {
            return;
        }
        float f = 0.0f;
        float f2 = 0.0f;
        while (view != viewGroup) {
            float y = view.getY() + f;
            float x = view.getX() + f2;
            if ((view instanceof ScrollView) || (view instanceof HorizontalScrollView)) {
                x -= view.getScrollX();
                y -= view.getScrollY();
            }
            f2 = x;
            f = y;
            if (!(view.getParent() instanceof View)) {
                break;
            }
            view = (View) view.getParent();
            if (!(view instanceof ViewGroup)) {
                return;
            }
        }
        fArr[0] = f2 - viewGroup.getPaddingLeft();
        fArr[1] = f - viewGroup.getPaddingTop();
    }

    public static w66 I(ViewGroup viewGroup, bqd bqdVar, View view) {
        return new w66(viewGroup, bqdVar, view, false, false, false);
    }

    public static w66 J(ViewGroup viewGroup, bqd bqdVar, View view, boolean z) {
        return new w66(viewGroup, bqdVar, view, z, false, false);
    }

    public static w66 K(e eVar, View view) {
        return new w66(eVar, view, false);
    }

    public static w66 L(e eVar, View view) {
        return new w66(eVar, view, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(w66 w66Var, cob cobVar, final HashSet hashSet, boolean z, Runnable runnable, final ege egeVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = w66Var.e;
        yo3 yo3Var = new yo3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        yo3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        w66Var.r(yo3Var, hyg.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, w66Var.d, w66Var.e, false, false);
            c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
            int i = fqd.y8;
            c8Var.c(i, fqd.z8);
            c8Var.i(0.12f, i);
            c8Var.k(oo6.M0(2131744238, null), R.drawable.menu_album_add, null);
            c8Var.setOnClickListener(new ir3(runnable, (byte) 5));
            linearLayout.addView(c8Var, hyg.o(-1, -2));
        }
        ArrayList arrayList2 = cobVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final hob hobVar = (hob) obj;
            final int i3 = hobVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, w66Var.d, w66Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(an.M(f3), 0, an.M(f3), 0);
            int i4 = fqd.y8;
            c8Var2.c(i4, fqd.z8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = hobVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                c8Var2.k(hobVar.b, R.drawable.msg_folders, null);
            } else {
                c8Var2.l(hobVar.b, mz5.f(gk4.y(hobVar.c.sizes, an.M(24.0f), false, gk4.y(arrayList, 50, false, null, false), true), hobVar.c), "50_50", null, null);
            }
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: m66
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z2 = contains;
                    HashSet hashSet2 = hashSet;
                    int i5 = i3;
                    if (z2) {
                        hashSet2.remove(Integer.valueOf(i5));
                    } else {
                        hashSet2.add(Integer.valueOf(i5));
                    }
                    egeVar.a(hobVar);
                }
            });
            linearLayout.addView(c8Var2, hyg.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof t66) {
                arrayList.add(view);
            }
            if (view instanceof u66) {
                arrayList2.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    t(viewGroup.getChildAt(i), arrayList, arrayList2);
                }
            }
        }
    }

    public static View x(View view, int i, int i2) {
        if (view != null && view.getVisibility() == 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            int width = view.getWidth() + i3;
            int height = view.getHeight() + i4;
            if (i >= i3 && i < width && i2 >= i4 && i2 < height) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View x = x(viewGroup.getChildAt(childCount), i, i2);
                        if (x != null) {
                            return x;
                        }
                    }
                }
                if (view.isClickable() && view.isEnabled() && !(view instanceof l8)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int A() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        int i = 0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.H == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i2 = 0;
        while (i < this.H.getChildCount() - 1) {
            View childAt = i == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i2;
            }
            i++;
        }
        return i2;
    }

    public final c8 B() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() <= 0) {
                return null;
            }
            View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            if (childAt instanceof c8) {
                return (c8) childAt;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        View childAt2 = this.K.P.getChildAt(r1.getItemsCount() - 1);
        if (childAt2 instanceof c8) {
            return (c8) childAt2;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        return this.K.P.getChildAt(r1.getItemsCount() - 1);
    }

    public final void E() {
        o66 o66Var = new o66(this, this.e, this.d, (this.L ? 1 : 0) | (this.M ? 2 : 0) | (this.N ? 0 : 4));
        this.K = o66Var;
        o66Var.setDispatchKeyEventListener(new k66(this, (byte) 0));
        this.H = this.K;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.x0 = view;
        view.getLocationOnScreen(this.A0);
        this.y0 = new pe(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        on1 on1Var = new on1(this, (byte) 6);
        this.z0 = on1Var;
        this.x0.addOnLayoutChangeListener(on1Var);
    }

    public final boolean G() {
        p66 p66Var = this.m;
        return (p66Var != null && p66Var.isShowing()) || this.I0;
    }

    public final void H() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r1.getItemsCount() - 1);
        if (childAt instanceof c8) {
            ((c8) childAt).setMultiline(false);
        }
    }

    public final w66 M() {
        w66 w66Var = new w66(this.K, this.d);
        w66Var.J = this.K.b(w66Var.I);
        return w66Var;
    }

    public final void N(w66 w66Var) {
        this.J0 = true;
        this.K.getSwipeBack().e(w66Var.J);
    }

    public final void O() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r3.getItemsCount() - 1);
        if (childAt instanceof c8) {
            c8 c8Var = (c8) childAt;
            c8Var.setRightIcon(R.drawable.msg_text_check);
            c8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            c8Var.getRightIcon().setScaleX(0.85f);
            c8Var.getRightIcon().setScaleY(0.85f);
        }
    }

    public final void P(Runnable runnable) {
        if (runnable == null || this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r0.getItemsCount() - 1);
        if (childAt instanceof c8) {
            c8 c8Var = (c8) childAt;
            c8Var.setRightIcon(R.drawable.msg_mini_lock3);
            c8Var.getRightIcon().setAlpha(0.4f);
            c8Var.setOnClickListener(new l66(this, runnable, (byte) 2));
        }
    }

    public final void Q() {
        View view = this.x0;
        if (view != null) {
            if (this.y0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.y0);
                }
            }
            on1 on1Var = this.z0;
            if (on1Var != null) {
                this.x0.removeOnLayoutChangeListener(on1Var);
            }
        }
        this.y0 = null;
        this.z0 = null;
        this.x0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R() {
        View view;
        ViewGroup viewGroup;
        int i;
        int x;
        float width;
        float f;
        int y;
        p66 p66Var = this.m;
        if (p66Var == null || !p66Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.H == null || this.K == null) {
            return;
        }
        float[] fArr = this.o;
        D(view, viewGroup, fArr);
        float f2 = fArr[1];
        float f3 = fArr[0];
        if (this.u0) {
            viewGroup.getLocationOnScreen(new int[2]);
            f3 += r7[0];
            f2 += r7[1];
        }
        RectF rectF = new RectF();
        if (view instanceof v66) {
            ((v66) view).d(rectF);
        } else {
            int i2 = this.U;
            if (i2 == 0 || (i = this.V) == 0) {
                rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                rectF.set(0.0f, 0.0f, i2, i);
            }
        }
        float f4 = f3 + rectF.left;
        float f5 = f2 + rectF.top;
        if (this.j) {
            fArr[0] = 0.0f;
            f4 = 0.0f;
        }
        this.H.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.K.getPadding();
        rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
        if (an.S1()) {
            f5 += viewGroup.getPaddingTop();
            f4 -= viewGroup.getPaddingLeft();
        }
        byte b = this.i;
        if (b == 3) {
            x = (int) (viewGroup.getX() + f4);
        } else {
            if (b == 5) {
                width = rectF.width() + viewGroup.getX() + f4;
                f = rectF2.right;
            } else if (b == 1) {
                width = (rectF.width() / 2.0f) + viewGroup.getX() + f4;
                f = this.H.getMeasuredWidth() / 2.0f;
            } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                width = rectF.width() + viewGroup.getX() + f4;
                f = rectF2.right;
            } else {
                x = (int) ((viewGroup.getX() + f4) - rectF2.left);
            }
            x = (int) (width - f);
        }
        float height = this.q0 ? 0.0f : rectF.height();
        if (this.o0) {
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, an.q.y) - this.H.getMeasuredHeight()));
        } else {
            if (this.l0 || f5 + height + this.H.getMeasuredHeight() + an.M(16.0f) > an.q.y - an.n) {
                f5 = (f5 - height) - this.H.getMeasuredHeight();
                if (this.m0 && Math.max(0.0f, f5 + height) + this.H.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                    f5 = (((viewGroup.getHeight() - this.H.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                }
            }
            y = (int) (viewGroup.getY() + f5 + height);
        }
        float f6 = x + this.q;
        this.s0 = f6;
        float f7 = y + this.r;
        this.t0 = f7;
        this.m.update((int) f6, (int) f7, -1, -1);
    }

    public final void S(int i) {
        int i2 = 0;
        while (i2 < this.H.getChildCount()) {
            View childAt = i2 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
            i2++;
        }
    }

    public final void T(go0 go0Var, jo0 jo0Var, boolean z) {
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            eo0 c = go0Var.c(viewGroup, null, z);
            c.q(jo0Var);
            c.r(an.M(8.0f));
            c.V.e = true;
            c.s(an.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(po0 po0Var, float f, float f2) {
        Drawable e = w50.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new so0(new to0(po0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, an.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new so0(new to0(po0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, an.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        this.C0 = Integer.valueOf(i);
        this.D0 = Integer.valueOf(i2);
        int i3 = 0;
        while (i3 < this.H.getChildCount()) {
            View childAt = i3 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i3);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i4);
                    if (childAt2 instanceof c8) {
                        ((c8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof c8) {
                ((c8) childAt).d(i, i2);
            }
            i3++;
        }
    }

    public final void W(int i) {
        this.B0 = Integer.valueOf(i);
        if (this.H != null) {
            int i2 = 0;
            while (i2 < this.H.getChildCount()) {
                View childAt = i2 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
                        if (childAt2 instanceof l8) {
                            ((l8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(int i) {
        this.i = i;
        if (i == 5 && this.L) {
            ViewGroup viewGroup = this.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).c = true;
            }
        }
    }

    public final void Z(Drawable drawable) {
        this.g = drawable;
        this.h = 0;
        if (!(drawable instanceof ShapeDrawable) || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.h = ((ShapeDrawable) drawable).getPaint().getShadowLayerColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i, Drawable drawable, CharSequence charSequence, String str, int i2, int i3, Runnable runnable) {
        int intValue;
        Integer num;
        int i4;
        if (this.e == null) {
            return;
        }
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            c8Var.setText(charSequence);
        } else {
            c8Var.k(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            c8Var.setSubtext(str);
        }
        Integer num2 = this.C0;
        bqd bqdVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i3, i2);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i3);
                }
                c8Var.setOnClickListener(new l66(this, runnable, (byte) 3));
                i4 = this.j0;
                if (i4 > 0) {
                    r(c8Var, hyg.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(an.M(i4));
                    r(c8Var, hyg.o(this.j0, -2));
                    return;
                }
            }
            intValue = fqd.u0(i3, bqdVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : fqd.u0(i2, bqdVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new l66(this, runnable, (byte) 3));
        i4 = this.j0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        p66 p66Var = this.m;
        if (p66Var != null) {
            p66Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            eo0 eo0Var = this.v0;
            if (eo0Var != null) {
                eo0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = fqd.j7;
            i3 = i2;
        } else {
            i2 = fqd.z8;
            i3 = fqd.y8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.H != null) {
            int i = this.C;
            int round = i > 0 ? Math.round(i / an.p) : 12;
            int i2 = 0;
            while (i2 < this.H.getChildCount()) {
                View childAt = i2 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    tqd tqdVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = tqdVar.getChildAt(0);
                        View childAt3 = tqdVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof c8;
                        bqd bqdVar = this.d;
                        if (z) {
                            ((c8) childAt2).n(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof ii7) || (childAt2 instanceof FrameLayout)) {
                            int i3 = fqd.C5;
                            hrd.R(childAt2, fqd.W(fqd.u0(i3, bqdVar), round, childAt2 == childAt3 ? round : 0), null, hrd.M(i3), bqdVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = fqd.C5;
                            f3a W = fqd.W(fqd.u0(i4, bqdVar), round, childAt2 == childAt3 ? round : 0);
                            drd M = hrd.M(i4);
                            childAt2.setBackground(W);
                            hrd.j(childAt2, W, null, M, bqdVar);
                        }
                        if (childAt3 instanceof c8) {
                            ((c8) childAt3).n(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof ii7) || (childAt3 instanceof FrameLayout)) {
                            int i5 = fqd.C5;
                            hrd.R(childAt3, fqd.W(fqd.u0(i5, bqdVar), childAt2 == childAt3 ? round : 0, round), null, hrd.M(i5), bqdVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = fqd.C5;
                            f3a W2 = fqd.W(fqd.u0(i6, bqdVar), childAt2 == childAt3 ? round : 0, round);
                            drd M2 = hrd.M(i6);
                            childAt3.setBackground(W2);
                            hrd.j(childAt3, W2, null, M2, bqdVar);
                        }
                    }
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(c8 c8Var) {
        int intValue;
        Integer num;
        int i;
        an.F2(c8Var);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        Integer num2 = this.C0;
        bqd bqdVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(fqd.y8, fqd.z8);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, fqd.y8);
                }
                i = this.j0;
                if (i > 0) {
                    r(c8Var, hyg.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(an.M(i));
                    r(c8Var, hyg.o(this.j0, -2));
                    return;
                }
            }
            intValue = fqd.u0(fqd.y8, bqdVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : fqd.u0(fqd.z8, bqdVar));
        num = this.E0;
        if (num == null) {
        }
        i = this.j0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x078b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0771  */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        ?? r18;
        float f;
        float f2;
        int i;
        boolean z;
        int width;
        int i2;
        int height;
        boolean z2;
        boolean z3;
        float f3;
        wn0 wn0Var;
        int i3;
        eo0 c;
        float f4;
        ViewGroup viewGroup;
        s66 s66Var;
        float measuredHeight;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        float x;
        float width2;
        float f5;
        s66 s66Var2;
        if (this.m != null || this.I != null || this.I0 || A() <= 0) {
            return;
        }
        b0();
        if (this.x != null) {
            ViewGroup viewGroup2 = this.H;
            if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setEdgeRowsInset(an.M(5.0f));
            } else if (viewGroup2 != null) {
                for (int i4 = 0; i4 < this.H.getChildCount(); i4++) {
                    if (this.H.getChildAt(i4) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.H.getChildAt(i4)).setEdgeRowsInset(an.M(5.0f));
                    }
                }
            }
        }
        if (this.k0 > 0) {
            int i5 = 0;
            while (i5 < this.H.getChildCount() - 1) {
                View childAt = i5 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i5);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i6 = 0; i6 < actionBarPopupWindow$ActionBarPopupWindowLayout3.getItemsCount(); i6++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.P.getChildAt(i6).getLayoutParams().width = an.M(this.k0);
                    }
                }
                i5++;
            }
        } else if (this.j0 > 0) {
            int i7 = 0;
            while (i7 < this.H.getChildCount() - 1) {
                View childAt2 = i7 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i7);
                if (childAt2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt2;
                    for (int i8 = 0; i8 < actionBarPopupWindow$ActionBarPopupWindowLayout4.getItemsCount(); i8++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout4.P.getChildAt(i8).setMinimumWidth(an.M(this.j0));
                    }
                }
                i7++;
            }
        }
        x3b x3bVar = this.G0;
        boolean z4 = this.L;
        byte b = 2;
        if (x3bVar != null && this.H0 != null && this.H == this.K && !z4) {
            x3bVar.setOnClosed(new rq1(this, b));
            this.I0 = true;
            this.G0.h(this.H0, null, this.K);
            return;
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new za5();
        }
        ViewGroup viewGroup3 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup3 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup3;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = an.q;
        float f6 = point.y / 2.0f;
        float[] fArr = this.o;
        ?? r14 = this.f;
        if (r14 != 0) {
            D(r14, overlayContainerView, fArr);
            f6 = fArr[1];
            f2 = fArr[0];
            f = 2.0f;
            if (this.u0) {
                overlayContainerView.getLocationOnScreen(new int[2]);
                r18 = 0;
                f2 += r12[0];
                f6 += r12[1];
            } else {
                r18 = 0;
            }
        } else {
            r18 = 0;
            f = 2.0f;
            f2 = 0.0f;
        }
        RectF rectF = new RectF();
        if (r14 instanceof v66) {
            ((v66) r14).d(rectF);
        } else {
            int i9 = this.U;
            if (i9 == 0 || (i = this.V) == 0) {
                rectF.set(0.0f, 0.0f, r14.getMeasuredWidth(), r14.getMeasuredHeight());
            } else {
                rectF.set(0.0f, 0.0f, i9, i);
            }
        }
        float f7 = f2 + rectF.left;
        float f8 = f6 + rectF.top;
        if (this.j) {
            fArr[r18] = 0.0f;
            f7 = 0.0f;
        }
        this.Y = null;
        this.Z = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.Y = new ArrayList();
            this.Z = new ArrayList();
            t(overlayContainerView.getRootView(), this.Y, this.Z);
        }
        if (this.s > 0 || this.u || this.v) {
            s66 s66Var3 = new s66(this, context);
            this.E = s66Var3;
            this.F = new gc(s66Var3, (byte) 8);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.F);
            overlayContainerView.addView(this.E, hyg.c(-1.0f, -1));
            this.E.setProgress(0.0f);
            if (this.g0) {
                if (r14 instanceof v66) {
                    ((v66) r14).setScrimHidden(true);
                } else {
                    r14.setVisibility(4);
                }
            }
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.F0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.F0 = ofFloat;
            ofFloat.addUpdateListener(new fh4(this, rectF));
            this.F0.addListener(new io4(this, rectF));
            boolean z5 = this.S;
            ValueAnimator valueAnimator2 = this.F0;
            if (z5) {
                z = z4;
                valueAnimator2.setDuration(380L);
                this.F0.setInterpolator(c93.h);
            } else {
                z = z4;
                valueAnimator2.setDuration(150L);
            }
            this.F0.start();
        } else {
            z = z4;
        }
        if (this.S && (s66Var2 = this.E) != null && this.U != 0) {
            s66Var2.w = (overlayContainerView.getWidth() - this.U) / f;
            if (this.T == 3) {
                this.E.w = an.M(36.0f);
            }
            f7 = (-fArr[r18]) + this.E.w + f7;
        }
        this.H.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.K.getPadding();
        rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
        p66 p66Var = new p66(this, this.H, overlayContainerView);
        this.m = p66Var;
        p66Var.setOnDismissListener(new as(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.h0);
        boolean z6 = r18;
        this.m.setBackgroundDrawable(new ColorDrawable(z6 ? 1 : 0));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.y && this.S) {
            this.m.setAnimationStyle(z6 ? 1 : 0);
            this.m.b = z6;
        }
        if (this.r0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(z6 ? 1 : 0);
        } else if (this.h0) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z7 = this.i0;
            p66 p66Var2 = this.m;
            if (z7) {
                p66Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                p66Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (an.S1()) {
            f8 += overlayContainerView.getPaddingTop();
            f7 -= overlayContainerView.getPaddingLeft();
        }
        if (r14 != 0) {
            byte b2 = this.i;
            if (b2 == 3) {
                x = overlayContainerView.getX() + f7;
            } else {
                if (b2 == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f7;
                    f5 = rectF2.right;
                } else if (b2 == 1) {
                    width = (int) (((rectF.width() / f) + (overlayContainerView.getX() + f7)) - (this.H.getMeasuredWidth() / f));
                } else if (rectF2.width() + f7 > overlayContainerView.getWidth()) {
                    width2 = rectF.width() + overlayContainerView.getX() + f7;
                    f5 = rectF2.right;
                } else {
                    x = (overlayContainerView.getX() + f7) - rectF2.left;
                }
                width = (int) (width2 - f5);
            }
            width = (int) x;
        } else {
            width = (overlayContainerView.getWidth() - this.H.getMeasuredWidth()) / 2;
        }
        if (this.r0) {
            i2 = 0;
        } else {
            Rect rect = new Rect();
            View rootView = overlayContainerView.getRootView();
            overlayContainerView.getWindowVisibleDisplayFrame(rect);
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? an.m : 0)) - an.s1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - an.n) - i2;
        float height2 = this.q0 ? 0.0f : rectF.height();
        if (this.o0) {
            float f9 = f8 + height2;
            height = this.S ? (int) f9 : (int) (overlayContainerView.getY() + (Math.min(f9, i10) - this.H.getMeasuredHeight()));
        } else if (r14 != 0) {
            if (this.l0 || (!this.n0 && f8 + height2 + this.H.getMeasuredHeight() + an.M(16.0f) > i10)) {
                f8 = (f8 - height2) - this.H.getMeasuredHeight();
                if (!this.m0 || Math.max(0.0f, f8 + height2) + this.H.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r14.getHeight()) {
                    z2 = true;
                    int y = (int) (overlayContainerView.getY() + f8 + height2);
                    z3 = z2;
                    height = y;
                    if (z && z3 && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
                    }
                    if (this.S || (s66Var = this.E) == null) {
                        f3 = 8.0f;
                    } else {
                        float f10 = rectF.bottom;
                        float f11 = this.b0;
                        float f12 = f10 * f11;
                        this.e0 = 0.0f;
                        this.d0 = 0.0f;
                        float f13 = ((f11 + 1.0f) * rectF.right) / f;
                        s66Var.x = ((((overlayContainerView.getHeight() - this.W) - this.X) - (this.H.getMeasuredHeight() + f12)) / f) + this.W;
                        this.A = false;
                        if (this.z) {
                            float measuredHeight2 = this.H.getMeasuredHeight();
                            float f14 = this.W;
                            float height3 = overlayContainerView.getHeight() - this.X;
                            float f15 = fArr[1];
                            float f16 = f15 + f12;
                            if (f15 >= f14 && f16 <= height3) {
                                if (f16 + measuredHeight2 <= height3) {
                                    this.E.x = f15;
                                } else if (f15 - measuredHeight2 >= f14) {
                                    this.E.x = f15;
                                    this.A = true;
                                }
                            }
                            float f17 = height3 - (measuredHeight2 + f12);
                            if (f17 >= f14) {
                                this.E.x = Math.max(f14, Math.min(f17, f15));
                            }
                        }
                        if (this.c0) {
                            float measuredHeight3 = this.H.getMeasuredHeight();
                            float f18 = this.W;
                            float height4 = overlayContainerView.getHeight() - this.X;
                            this.A = false;
                            float f19 = f12 + measuredHeight3;
                            float f20 = height4 - f18;
                            f3 = 8.0f;
                            s66 s66Var4 = this.E;
                            if (f19 > f20) {
                                s66Var4.x = f18;
                                float f21 = height4 - measuredHeight3;
                                this.f0 = f21;
                                this.d0 = (f18 + f12) - f21;
                            } else {
                                s66Var4.x = Math.max(f18, Math.min((height4 - measuredHeight3) - f12, fArr[1]));
                                this.f0 = this.E.x + f12;
                            }
                        } else {
                            f3 = 8.0f;
                        }
                        boolean z8 = this.A;
                        if (z8 && z && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.K) != null) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                        }
                        if (this.c0) {
                            measuredHeight = this.f0;
                        } else {
                            s66 s66Var5 = this.E;
                            measuredHeight = z8 ? s66Var5.x - this.H.getMeasuredHeight() : f12 + s66Var5.x;
                        }
                        int i11 = (int) measuredHeight;
                        int measuredWidth = (int) (((this.E.w + f13) - this.H.getMeasuredWidth()) + an.M(4.0f));
                        if (this.T == 3) {
                            measuredWidth = (int) (this.E.w - an.M(f3));
                        }
                        height = i11;
                        width = measuredWidth;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(an.S());
                        } else if (viewGroup3 != null) {
                            overlayContainerView.dispatchTouchEvent(an.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i12 = fqd.y8;
                        bqd bqdVar = this.d;
                        W(fqd.q1(0.06f, fqd.u0(i12, bqdVar)));
                        drd K = hrd.K(0.06f, i12);
                        if (this.H != null) {
                            int i13 = 0;
                            while (i13 < this.H.getChildCount()) {
                                View childAt3 = i13 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i13);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i14 = 0; i14 < actionBarPopupWindow$ActionBarPopupWindowLayout5.getItemsCount(); i14++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout5.P.getChildAt(i14);
                                        if (childAt4 instanceof l8) {
                                            hrd.i(childAt4, K, bqdVar);
                                        }
                                    }
                                } else if (childAt3 instanceof l8) {
                                    hrd.i(childAt3, K, bqdVar);
                                }
                                i13++;
                            }
                        }
                        wn0Var = this.x;
                        if (wn0Var == null) {
                            wn0Var = d0g.k(bqdVar);
                        }
                        i3 = this.C;
                        if (i3 <= 0) {
                            i3 = an.M(this.x != null ? 22.0f : 12.0f);
                        }
                        za5 za5Var = this.n;
                        c = new go0(za5Var, za5Var, za5Var).c(this.H, null, true);
                        c.q(wn0Var);
                        c.r(an.M(f3));
                        c.V.e = true;
                        float f22 = i3;
                        c.s(f22);
                        f4 = this.D;
                        if (f4 >= 0.0f) {
                            c.a0 = f4;
                        }
                        this.v0 = c;
                        float f23 = width;
                        float f24 = height;
                        c.i(this.q + f23, this.r + f24);
                        viewGroup = this.H;
                        if (viewGroup == this.K && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f25 = f23 + this.q;
                            final float f26 = f24 + this.r;
                            for (int i15 = 0; i15 < this.H.getChildCount(); i15++) {
                                View childAt5 = this.H.getChildAt(i15);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    za5 za5Var2 = this.n;
                                    final eo0 c2 = new go0(za5Var2, za5Var2, za5Var2).c(childAt5, null, true);
                                    c2.q(wn0Var);
                                    c2.r(an.M(f3));
                                    c2.V.e = true;
                                    c2.s(f22);
                                    float f27 = this.D;
                                    if (f27 >= 0.0f) {
                                        c2.a0 = f27;
                                    }
                                    c2.i(childAt5.getLeft() + f25, childAt5.getTop() + f26);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: n66
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
                                            eo0.this.i(f25 + i16, f26 + i17);
                                        }
                                    });
                                    childAt5.setBackground(c2);
                                }
                            }
                        } else {
                            this.H.setBackground(c);
                        }
                    }
                    p66 p66Var3 = this.m;
                    p66Var3.g = this.P;
                    float f28 = width + this.q;
                    this.s0 = f28;
                    float f29 = height + this.r;
                    this.t0 = f29;
                    p66Var3.showAtLocation(overlayContainerView, 0, (int) f28, (int) f29);
                    ValueAnimator valueAnimator3 = this.F0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.y && this.S) {
                        p66 p66Var4 = this.m;
                        p66Var4.b = true;
                        p66Var4.c = (short) 120;
                    }
                    if (this.w && r14 != 0) {
                        if (r14.getParent() != null) {
                            r14.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        c7 c7Var = new c7(new WeakReference(this), (byte) 6);
                        this.K0 = c7Var;
                        r14.setOnTouchListener(c7Var);
                    }
                    if (this.S && this.d0 > 0.0f && this.E != null) {
                        View.OnTouchListener onTouchListener = this.m.k;
                        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                        OverScroller overScroller = new OverScroller(context);
                        Runnable[] runnableArr = new Runnable[1];
                        runnableArr[0] = new a56((Object) this, (Object) overScroller, (Object) runnableArr, (byte) 4);
                        this.m.setTouchInterceptor(new q66(this, overScroller, scaledTouchSlop, runnableArr, onTouchListener));
                    }
                    if (this.w0) {
                        F();
                        return;
                    }
                    return;
                }
                f8 = (((overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z2 = false;
            int y2 = (int) (overlayContainerView.getY() + f8 + height2);
            z3 = z2;
            height = y2;
            if (z) {
                actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
            }
            if (this.S) {
            }
            f3 = 8.0f;
            if (!this.w) {
            }
            if (this.v) {
                int i122 = fqd.y8;
                bqd bqdVar2 = this.d;
                W(fqd.q1(0.06f, fqd.u0(i122, bqdVar2)));
                drd K2 = hrd.K(0.06f, i122);
                if (this.H != null) {
                }
                wn0Var = this.x;
                if (wn0Var == null) {
                }
                i3 = this.C;
                if (i3 <= 0) {
                }
                za5 za5Var3 = this.n;
                c = new go0(za5Var3, za5Var3, za5Var3).c(this.H, null, true);
                c.q(wn0Var);
                c.r(an.M(f3));
                c.V.e = true;
                float f222 = i3;
                c.s(f222);
                f4 = this.D;
                if (f4 >= 0.0f) {
                }
                this.v0 = c;
                float f232 = width;
                float f242 = height;
                c.i(this.q + f232, this.r + f242);
                viewGroup = this.H;
                if (viewGroup == this.K) {
                }
                this.H.setBackground(c);
            }
            p66 p66Var32 = this.m;
            p66Var32.g = this.P;
            float f282 = width + this.q;
            this.s0 = f282;
            float f292 = height + this.r;
            this.t0 = f292;
            p66Var32.showAtLocation(overlayContainerView, 0, (int) f282, (int) f292);
            ValueAnimator valueAnimator32 = this.F0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.y) {
                p66 p66Var42 = this.m;
                p66Var42.b = true;
                p66Var42.c = (short) 120;
            }
            if (this.w) {
                if (r14.getParent() != null) {
                }
                c7 c7Var2 = new c7(new WeakReference(this), (byte) 6);
                this.K0 = c7Var2;
                r14.setOnTouchListener(c7Var2);
            }
            if (this.S) {
                View.OnTouchListener onTouchListener2 = this.m.k;
                int scaledTouchSlop2 = ViewConfiguration.get(context).getScaledTouchSlop();
                OverScroller overScroller2 = new OverScroller(context);
                Runnable[] runnableArr2 = new Runnable[1];
                runnableArr2[0] = new a56((Object) this, (Object) overScroller2, (Object) runnableArr2, (byte) 4);
                this.m.setTouchInterceptor(new q66(this, overScroller2, scaledTouchSlop2, runnableArr2, onTouchListener2));
            }
            if (this.w0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / 2;
        }
        z3 = false;
        if (z) {
        }
        if (this.S) {
        }
        f3 = 8.0f;
        if (!this.w) {
        }
        if (this.v) {
        }
        p66 p66Var322 = this.m;
        p66Var322.g = this.P;
        float f2822 = width + this.q;
        this.s0 = f2822;
        float f2922 = height + this.r;
        this.t0 = f2922;
        p66Var322.showAtLocation(overlayContainerView, 0, (int) f2822, (int) f2922);
        ValueAnimator valueAnimator322 = this.F0;
        y(valueAnimator322 != null ? ((Float) valueAnimator322.getAnimatedValue()).floatValue() : 1.0f);
        if (this.y) {
        }
        if (this.w) {
        }
        if (this.S) {
        }
        if (this.w0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, boolean z, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        Context context = this.e;
        if (context == null) {
            return;
        }
        int i3 = fqd.y8;
        int i4 = fqd.z8;
        TLRPC.User f = aee.h(i).f();
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        byte b = 0;
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.setText(nee.r(f));
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : an.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? an.M(43.0f) : 0, 0);
        vg0 vg0Var = new vg0(context);
        vg0Var.getImageReceiver().d = i;
        je0 je0Var = new je0((bqd) null);
        je0Var.q(f);
        vg0Var.setRoundRadius(an.M(34.0f));
        vg0Var.g(f, je0Var);
        vg0Var.setScaleX(z ? 0.84f : 1.0f);
        vg0Var.setScaleY(z ? 0.84f : 1.0f);
        c8Var.addView(vg0Var, hyg.d(34, 34.0f, (oo6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        bqd bqdVar = this.d;
        if (z) {
            View view = new View(context);
            int M = an.M(34.0f);
            int i5 = fqd.xi;
            vpd vpdVar = new vpd(an.M(2.0f), fqd.u0(i5, bqdVar), M);
            view.setBackground(vpdVar);
            hrd.x(view, vpdVar, i5, bqdVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, hyg.b(36.0f, 36.0f, (oo6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.C0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i3, i4);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i3);
                }
                c8Var.setOnClickListener(new l66(this, runnable, b));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, hyg.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(an.M(i2));
                    r(c8Var, hyg.o(this.j0, -2));
                    return;
                }
            }
            intValue = fqd.u0(i3, bqdVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : fqd.u0(i4, bqdVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new l66(this, runnable, b));
        i2 = this.j0;
        if (i2 > 0) {
        }
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.H, i, i2);
        View view = this.L0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.L0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.L0;
        if (view2 != null) {
            view2.getLocationOnScreen(this.M0);
            this.L0.drawableHotspotChanged(i - r1[0], i2 - r1[1]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(TLObject tLObject, boolean z, Runnable runnable) {
        int intValue;
        Integer num;
        int i;
        Context context = this.e;
        if (context == null) {
            return;
        }
        int i2 = fqd.y8;
        int i3 = fqd.z8;
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            c8Var.setText(chat.title);
            c8Var.setSubtext(xg2.V(chat) ? oo6.M0(2131751313, null) : oo6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            c8Var.setText(nee.r(user));
            if (user.id == aee.h(aee.w0).e()) {
                c8Var.setSubtext(oo6.M0(2131742794, null));
            } else if (nee.v(user)) {
                c8Var.setSubtext(oo6.M0(2131753111, null));
            }
        }
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : an.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? an.M(43.0f) : 0, 0);
        vg0 vg0Var = new vg0(context);
        je0 je0Var = new je0((bqd) null);
        je0Var.k(tLObject);
        vg0Var.setRoundRadius(an.M(34.0f));
        vg0Var.g(tLObject, je0Var);
        vg0Var.setScaleX(z ? 0.84f : 1.0f);
        vg0Var.setScaleY(z ? 0.84f : 1.0f);
        c8Var.addView(vg0Var, hyg.d(34, 34.0f, (oo6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        bqd bqdVar = this.d;
        if (z) {
            View view = new View(context);
            int M = an.M(34.0f);
            int i4 = fqd.xi;
            vpd vpdVar = new vpd(an.M(2.0f), fqd.u0(i4, bqdVar), M);
            view.setBackground(vpdVar);
            hrd.x(view, vpdVar, i4, bqdVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, hyg.b(36.0f, 36.0f, (oo6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.C0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i2, i3);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i2);
                }
                c8Var.setOnClickListener(new l66(this, runnable, (byte) 4));
                i = this.j0;
                if (i > 0) {
                    r(c8Var, hyg.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(an.M(i));
                    r(c8Var, hyg.o(this.j0, -2));
                    return;
                }
            }
            intValue = fqd.u0(i2, bqdVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : fqd.u0(i3, bqdVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new l66(this, runnable, (byte) 4));
        i = this.j0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c8 g() {
        int intValue;
        Integer num;
        int i;
        int i2 = fqd.y8;
        int i3 = fqd.z8;
        c8 c8Var = new c8(1, this.d, this.e, false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        Integer num2 = this.C0;
        bqd bqdVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i2, i3);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i2);
                }
                i = this.j0;
                if (i > 0) {
                    r(c8Var, hyg.o(-1, -2));
                    return c8Var;
                }
                c8Var.setMinimumWidth(an.M(i));
                r(c8Var, hyg.o(this.j0, -2));
                return c8Var;
            }
            intValue = fqd.u0(i2, bqdVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : fqd.u0(i3, bqdVar));
        num = this.E0;
        if (num == null) {
        }
        i = this.j0;
        if (i > 0) {
        }
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z, int i, dx9 dx9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = fqd.y8;
        int i4 = fqd.z8;
        c8 c8Var = new c8((i == 0 && dx9Var == null) ? 1 : 2, this.d, this.e, false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        if (dx9Var != null) {
            c8Var.k(str, 0, dx9Var);
        } else if (i != 0) {
            c8Var.k(str, i, null);
        } else {
            c8Var.setText(str);
        }
        c8Var.setChecked(z);
        Integer num2 = this.C0;
        bqd bqdVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i3, i4);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i3);
                }
                c8Var.setOnClickListener(new l66(this, runnable, (byte) 5));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, hyg.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(an.M(i2));
                    r(c8Var, hyg.o(this.j0, -2));
                    return;
                }
            }
            intValue = fqd.u0(i3, bqdVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : fqd.u0(i4, bqdVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new l66(this, runnable, (byte) 5));
        i2 = this.j0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject f2 = wp7.w1(i).f2(j);
        n(f2, oo6.M0(f2 instanceof TLRPC.User ? 2131742992 : (f2 instanceof TLRPC.Chat) && xg2.V((TLRPC.Chat) f2) ? 2131743006 : 2131742999, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, hyg.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, fqd.z8, fqd.y8, runnable);
        }
    }

    public final void m(int i, Runnable runnable, String str, boolean z, boolean z2) {
        if (z) {
            b(i, str, runnable, z2);
        }
    }

    public final void n(TLObject tLObject, String str, Runnable runnable) {
        Context context = this.e;
        FrameLayout frameLayout = new FrameLayout(context);
        int i = fqd.c6;
        bqd bqdVar = this.d;
        f3a W = fqd.W(fqd.u0(i, bqdVar), 0, 12);
        drd M = hrd.M(i);
        frameLayout.setBackground(W);
        hrd.j(frameLayout, W, null, M, bqdVar);
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(17.0f));
        je0 je0Var = new je0((bqd) null);
        je0Var.k(tLObject);
        vg0Var.g(tLObject, je0Var);
        frameLayout.addView(vg0Var, hyg.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        hrd.X(textView, fqd.d5, bqdVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(nee.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView m = g09.m(frameLayout, textView, hyg.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        hrd.X(m, fqd.k5, bqdVar);
        m.setTextSize(1, 13.0f);
        m.setText(an.J2(str, false, an.M(1.0f), an.M(0.66f)));
        frameLayout.addView(m, hyg.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new l66(this, runnable, b));
        r(frameLayout, hyg.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        boolean z2 = this.H instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.H = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.H;
            View view = this.K;
            int i3 = this.p0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(hyg.z(-1.0f), hyg.z(i3 > 0 ? i3 / an.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new k66(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, hyg.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        ac acVar = new ac(this.e, (byte) 22);
        acVar.setTextSize(1, i);
        hrd.X(acVar, fqd.d5, this.d);
        acVar.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        acVar.setText(o24.m(charSequence, acVar.getPaint().getFontMetricsInt(), false, null, 0));
        acVar.setTag(R.id.fit_width_tag, 1);
        acVar.setTypeface(null);
        q28.i(acVar);
        if (i2 > 0) {
            acVar.setMaxWidth(i2);
        }
        r(acVar, hyg.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, hyg.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.K.a(view, layoutParams);
        }
    }

    public final void s() {
        this.J0 = true;
        this.K.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r2.getItemsCount() - 1);
        if (childAt instanceof c8) {
            zn textView = ((c8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ls5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        x3b x3bVar;
        if (this.J0) {
            this.J0 = false;
            return;
        }
        if (this.I0 && (x3bVar = this.G0) != null) {
            x3bVar.a(true);
            return;
        }
        p66 p66Var = this.m;
        if (p66Var != null) {
            p66Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        s66 s66Var = this.E;
        if (s66Var == null) {
            return;
        }
        this.E = null;
        s66Var.a = this.B && this.S;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(s66Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new fh4((Object) s66Var, (byte) 27));
        this.F0.addListener(new k8(this, s66Var, viewGroup, (byte) 8));
        if (s66Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(c93.g);
        } else {
            boolean z = this.S;
            if (z && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(c93.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(c93.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        p66 p66Var;
        View contentView;
        if (!this.y || !this.S || (p66Var = this.m) == null || (contentView = p66Var.getContentView()) == null) {
            return;
        }
        float j = rw2.j(f, 0.35f, 0.45f, 1.0f, 0.0f);
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.A ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(j);
        float V1 = an.V1(0.94f, 1.0f, j);
        contentView.setScaleX(V1);
        contentView.setScaleY(V1);
    }

    public final View z(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.H == null) {
            return null;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
        }
        int i2 = 0;
        while (i2 < this.H.getChildCount() - 1) {
            View childAt = i2 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(i);
                if (childAt2 != null) {
                    return childAt2;
                }
                i -= actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount();
            }
            i2++;
        }
        return null;
    }

    public w66(ViewGroup viewGroup, bqd bqdVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = bqdVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) an.B(fqd.u0(fqd.X5, bqdVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public w66(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, bqd bqdVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.M0 = new int[2];
        this.O0 = new RectF();
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        this.d = bqdVar;
    }
}
