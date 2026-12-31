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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wx5 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public sx5 E;
    public Integer E0;
    public gc F;
    public ValueAnimator F0;
    public final Rect G;
    public yoa G0;
    public ViewGroup H;
    public cpa H0;
    public final LinearLayout I;
    public boolean I0;
    public int J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public d7 K0;
    public final boolean L;
    public View L0;
    public final boolean M;
    public final int[] M0;
    public final boolean N;
    public cn0 N0;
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
    public final wue d;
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
    public px5 m;
    public boolean m0;
    public f45 n;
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
    public cn0 v0;
    public boolean w;
    public boolean w0;
    public um0 x;
    public View x0;
    public boolean y;
    public ne y0;
    public boolean z;
    public ml1 z0;

    public wx5(e eVar, View view, boolean z) {
        fo5 parentLayout;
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
            um0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).M0) || (((eVar instanceof jl3) && ((jl3) eVar).a0) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).K) || ((eVar instanceof jfa) && ((jfa) eVar).R)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof hn6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            wue resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            this.s = ((double) pm.B(ave.u0(ave.X5, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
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

    public static wx5 I(ViewGroup viewGroup, wue wueVar, View view) {
        return new wx5(viewGroup, wueVar, view, false, false, false);
    }

    public static wx5 J(ViewGroup viewGroup, wue wueVar, View view, boolean z) {
        return new wx5(viewGroup, wueVar, view, z, false, false);
    }

    public static wx5 K(e eVar, View view) {
        return new wx5(eVar, view, false);
    }

    public static wx5 L(e eVar, View view) {
        return new wx5(eVar, view, true);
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

    public static void e(wx5 wx5Var, h8b h8bVar, final HashSet hashSet, boolean z, Runnable runnable, final yjf yjfVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = wx5Var.e;
        mk3 mk3Var = new mk3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        mk3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        wx5Var.r(mk3Var, g2i.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, wx5Var.d, wx5Var.e, false, false);
            c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
            int i = ave.y8;
            c8Var.c(i, ave.z8);
            c8Var.i(0.12f, i);
            c8Var.k(rf6.M0(2131744203, null), R.drawable.menu_album_add, null);
            c8Var.setOnClickListener(new sm3(runnable, (byte) 5));
            linearLayout.addView(c8Var, g2i.o(-1, -2));
        }
        ArrayList arrayList2 = h8bVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final m8b m8bVar = (m8b) obj;
            final int i3 = m8bVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, wx5Var.d, wx5Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(pm.M(f3), 0, pm.M(f3), 0);
            int i4 = ave.y8;
            c8Var2.c(i4, ave.z8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = m8bVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                c8Var2.k(m8bVar.b, R.drawable.msg_folders, null);
            } else {
                c8Var2.l(m8bVar.b, tq5.f(le4.y(m8bVar.c.sizes, pm.M(24.0f), false, le4.y(arrayList, 50, false, null, false), true), m8bVar.c), "50_50", null, null);
            }
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: mx5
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
                    yjfVar.a(m8bVar);
                }
            });
            linearLayout.addView(c8Var2, g2i.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof tx5) {
                arrayList.add(view);
            }
            if (view instanceof ux5) {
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
        ox5 ox5Var = new ox5(this, this.e, this.d, (this.L ? 1 : 0) | (this.M ? 2 : 0) | (this.N ? 0 : 4));
        this.K = ox5Var;
        ox5Var.setDispatchKeyEventListener(new jx5(this, (byte) 0));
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
        this.y0 = new ne(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        ml1 ml1Var = new ml1(this, (byte) 6);
        this.z0 = ml1Var;
        this.x0.addOnLayoutChangeListener(ml1Var);
    }

    public final boolean G() {
        px5 px5Var = this.m;
        return (px5Var != null && px5Var.isShowing()) || this.I0;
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

    public final wx5 M() {
        wx5 wx5Var = new wx5(this.K, this.d);
        wx5Var.J = this.K.b(wx5Var.I);
        return wx5Var;
    }

    public final void N(wx5 wx5Var) {
        this.J0 = true;
        this.K.getSwipeBack().e(wx5Var.J);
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
            c8Var.setOnClickListener(new lx5(this, runnable, (byte) 2));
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
            ml1 ml1Var = this.z0;
            if (ml1Var != null) {
                this.x0.removeOnLayoutChangeListener(ml1Var);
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
        px5 px5Var = this.m;
        if (px5Var == null || !px5Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.H == null || this.K == null) {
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
        if (view instanceof vx5) {
            ((vx5) view).c(rectF);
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
        if (pm.S1()) {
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
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, pm.q.y) - this.H.getMeasuredHeight()));
        } else {
            if (this.l0 || f5 + height + this.H.getMeasuredHeight() + pm.M(16.0f) > pm.q.y - pm.n) {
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

    public final void T(en0 en0Var, hn0 hn0Var, boolean z) {
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            cn0 c = en0Var.c(viewGroup, null, z);
            c.q(hn0Var);
            c.r(pm.M(8.0f));
            c.V.e = true;
            c.s(pm.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(nn0 nn0Var, float f, float f2) {
        Drawable e = c50.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new qn0(new rn0(nn0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, pm.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new qn0(new rn0(nn0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, pm.M(12.0f)));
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
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            c8Var.setText(charSequence);
        } else {
            c8Var.k(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            c8Var.setSubtext(str);
        }
        Integer num2 = this.C0;
        wue wueVar = this.d;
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
                c8Var.setOnClickListener(new lx5(this, runnable, (byte) 3));
                i4 = this.j0;
                if (i4 > 0) {
                    r(c8Var, g2i.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(pm.M(i4));
                    r(c8Var, g2i.o(this.j0, -2));
                    return;
                }
            }
            intValue = ave.u0(i3, wueVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : ave.u0(i2, wueVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new lx5(this, runnable, (byte) 3));
        i4 = this.j0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        px5 px5Var = this.m;
        if (px5Var != null) {
            px5Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            cn0 cn0Var = this.v0;
            if (cn0Var != null) {
                cn0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = ave.j7;
            i3 = i2;
        } else {
            i2 = ave.z8;
            i3 = ave.y8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.H != null) {
            int i = this.C;
            int round = i > 0 ? Math.round(i / pm.p) : 12;
            int i2 = 0;
            while (i2 < this.H.getChildCount()) {
                View childAt = i2 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    nve nveVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = nveVar.getChildAt(0);
                        View childAt3 = nveVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof c8;
                        wue wueVar = this.d;
                        if (z) {
                            ((c8) childAt2).n(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof x87) || (childAt2 instanceof FrameLayout)) {
                            int i3 = ave.C5;
                            bwe.R(childAt2, ave.W(ave.u0(i3, wueVar), round, childAt2 == childAt3 ? round : 0), null, bwe.M(i3), wueVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = ave.C5;
                            rq9 W = ave.W(ave.u0(i4, wueVar), round, childAt2 == childAt3 ? round : 0);
                            xve M = bwe.M(i4);
                            childAt2.setBackground(W);
                            bwe.j(childAt2, W, null, M, wueVar);
                        }
                        if (childAt3 instanceof c8) {
                            ((c8) childAt3).n(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof x87) || (childAt3 instanceof FrameLayout)) {
                            int i5 = ave.C5;
                            bwe.R(childAt3, ave.W(ave.u0(i5, wueVar), childAt2 == childAt3 ? round : 0, round), null, bwe.M(i5), wueVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = ave.C5;
                            rq9 W2 = ave.W(ave.u0(i6, wueVar), childAt2 == childAt3 ? round : 0, round);
                            xve M2 = bwe.M(i6);
                            childAt3.setBackground(W2);
                            bwe.j(childAt3, W2, null, M2, wueVar);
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
        pm.F2(c8Var);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        Integer num2 = this.C0;
        wue wueVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(ave.y8, ave.z8);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, ave.y8);
                }
                i = this.j0;
                if (i > 0) {
                    r(c8Var, g2i.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(pm.M(i));
                    r(c8Var, g2i.o(this.j0, -2));
                    return;
                }
            }
            intValue = ave.u0(ave.y8, wueVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : ave.u0(ave.z8, wueVar));
        num = this.E0;
        if (num == null) {
        }
        i = this.j0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0781 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0767  */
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
        float f3;
        um0 um0Var;
        int i3;
        cn0 c;
        float f4;
        ViewGroup viewGroup;
        sx5 sx5Var;
        float measuredHeight;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        float x;
        float f5;
        float width2;
        float f6;
        sx5 sx5Var2;
        if (this.m != null || this.I != null || this.I0 || A() <= 0) {
            return;
        }
        b0();
        if (this.x != null) {
            ViewGroup viewGroup2 = this.H;
            if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setEdgeRowsInset(pm.M(5.0f));
            } else if (viewGroup2 != null) {
                for (int i4 = 0; i4 < this.H.getChildCount(); i4++) {
                    if (this.H.getChildAt(i4) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.H.getChildAt(i4)).setEdgeRowsInset(pm.M(5.0f));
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.P.getChildAt(i6).getLayoutParams().width = pm.M(this.k0);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout4.P.getChildAt(i8).setMinimumWidth(pm.M(this.j0));
                    }
                }
                i7++;
            }
        }
        yoa yoaVar = this.G0;
        boolean z3 = this.L;
        byte b = 2;
        if (yoaVar != null && this.H0 != null && this.H == this.K && !z3) {
            yoaVar.setOnClosed(new po1(this, b));
            this.I0 = true;
            this.G0.h(this.H0, null, this.K);
            return;
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new f45();
        }
        ViewGroup viewGroup3 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup3 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup3;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = pm.q;
        float f7 = point.y / 2.0f;
        float[] fArr = this.o;
        ?? r14 = this.f;
        if (r14 != 0) {
            D(r14, overlayContainerView, fArr);
            f7 = fArr[1];
            f2 = fArr[0];
            f = 2.0f;
            if (this.u0) {
                overlayContainerView.getLocationOnScreen(new int[2]);
                r18 = 0;
                f2 += r12[0];
                f7 += r12[1];
            } else {
                r18 = 0;
            }
        } else {
            r18 = 0;
            f = 2.0f;
            f2 = 0.0f;
        }
        RectF rectF = new RectF();
        if (r14 instanceof vx5) {
            ((vx5) r14).c(rectF);
        } else {
            int i9 = this.U;
            if (i9 == 0 || (i = this.V) == 0) {
                rectF.set(0.0f, 0.0f, r14.getMeasuredWidth(), r14.getMeasuredHeight());
            } else {
                rectF.set(0.0f, 0.0f, i9, i);
            }
        }
        float f8 = f2 + rectF.left;
        float f9 = f7 + rectF.top;
        if (this.j) {
            fArr[r18] = 0.0f;
            f8 = 0.0f;
        }
        this.Y = null;
        this.Z = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.Y = new ArrayList();
            this.Z = new ArrayList();
            t(overlayContainerView.getRootView(), this.Y, this.Z);
        }
        if (this.s > 0 || this.u || this.v) {
            sx5 sx5Var3 = new sx5(this, context);
            this.E = sx5Var3;
            this.F = new gc(sx5Var3, (byte) 8);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.F);
            overlayContainerView.addView(this.E, g2i.c(-1.0f, -1));
            this.E.setProgress(0.0f);
            if (this.g0) {
                if (r14 instanceof vx5) {
                    ((vx5) r14).setScrimHidden(true);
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
            ofFloat.addUpdateListener(new nb4(this, rectF));
            this.F0.addListener(new qg4(this, rectF));
            boolean z4 = this.S;
            ValueAnimator valueAnimator2 = this.F0;
            if (z4) {
                z = z3;
                valueAnimator2.setDuration(380L);
                this.F0.setInterpolator(t43.h);
            } else {
                z = z3;
                valueAnimator2.setDuration(150L);
            }
            this.F0.start();
        } else {
            z = z3;
        }
        if (this.S && (sx5Var2 = this.E) != null && this.U != 0) {
            sx5Var2.w = (overlayContainerView.getWidth() - this.U) / f;
            if (this.T == 3) {
                this.E.w = pm.M(36.0f);
            }
            f8 = (-fArr[r18]) + this.E.w + f8;
        }
        this.H.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.K.getPadding();
        rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
        px5 px5Var = new px5(this, this.H, overlayContainerView);
        this.m = px5Var;
        px5Var.setOnDismissListener(new pr(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.h0);
        boolean z5 = r18;
        this.m.setBackgroundDrawable(new ColorDrawable(z5 ? 1 : 0));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.y && this.S) {
            this.m.setAnimationStyle(z5 ? 1 : 0);
            this.m.b = z5;
        }
        if (this.r0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(z5 ? 1 : 0);
        } else if (this.h0) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z6 = this.i0;
            px5 px5Var2 = this.m;
            if (z6) {
                px5Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                px5Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (pm.S1()) {
            f9 += overlayContainerView.getPaddingTop();
            f8 -= overlayContainerView.getPaddingLeft();
        }
        byte b2 = 5;
        if (r14 != 0) {
            byte b3 = this.i;
            if (b3 == 3) {
                width = (int) (overlayContainerView.getX() + f8);
            } else {
                if (b3 == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f8;
                    f6 = rectF2.right;
                } else {
                    if (b3 == 1) {
                        x = (rectF.width() / f) + overlayContainerView.getX() + f8;
                        f5 = this.H.getMeasuredWidth() / f;
                    } else if (rectF2.width() + f8 > overlayContainerView.getWidth()) {
                        width2 = rectF.width() + overlayContainerView.getX() + f8;
                        f6 = rectF2.right;
                    } else {
                        x = overlayContainerView.getX() + f8;
                        f5 = rectF2.left;
                    }
                    width = (int) (x - f5);
                }
                width = (int) (width2 - f6);
            }
        } else {
            width = (overlayContainerView.getWidth() - this.H.getMeasuredWidth()) / 2;
        }
        if (this.r0) {
            i2 = 0;
        } else {
            Rect rect = new Rect();
            View rootView = overlayContainerView.getRootView();
            overlayContainerView.getWindowVisibleDisplayFrame(rect);
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? pm.m : 0)) - pm.s1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - pm.n) - i2;
        float height2 = this.q0 ? 0.0f : rectF.height();
        if (this.o0) {
            float f10 = f9 + height2;
            height = this.S ? (int) f10 : (int) (overlayContainerView.getY() + (Math.min(f10, i10) - this.H.getMeasuredHeight()));
        } else if (r14 != 0) {
            if (this.l0 || (!this.n0 && f9 + height2 + this.H.getMeasuredHeight() + pm.M(16.0f) > i10)) {
                f9 = (f9 - height2) - this.H.getMeasuredHeight();
                if (!this.m0 || Math.max(0.0f, f9 + height2) + this.H.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r14.getHeight()) {
                    z2 = true;
                    height = (int) (overlayContainerView.getY() + f9 + height2);
                    if (z && z2 && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
                    }
                    if (this.S || (sx5Var = this.E) == null) {
                        f3 = 8.0f;
                    } else {
                        float f11 = rectF.bottom;
                        float f12 = this.b0;
                        float f13 = f11 * f12;
                        this.e0 = 0.0f;
                        this.d0 = 0.0f;
                        float f14 = ((f12 + 1.0f) * rectF.right) / f;
                        f3 = 8.0f;
                        sx5Var.x = ((((overlayContainerView.getHeight() - this.W) - this.X) - (this.H.getMeasuredHeight() + f13)) / f) + this.W;
                        this.A = false;
                        if (this.z) {
                            float measuredHeight2 = this.H.getMeasuredHeight();
                            float f15 = this.W;
                            float height3 = overlayContainerView.getHeight() - this.X;
                            float f16 = fArr[1];
                            float f17 = f16 + f13;
                            if (f16 >= f15 && f17 <= height3) {
                                if (f17 + measuredHeight2 <= height3) {
                                    this.E.x = f16;
                                } else if (f16 - measuredHeight2 >= f15) {
                                    this.E.x = f16;
                                    this.A = true;
                                }
                            }
                            float f18 = height3 - (measuredHeight2 + f13);
                            if (f18 >= f15) {
                                this.E.x = Math.max(f15, Math.min(f18, f16));
                            }
                        }
                        if (this.c0) {
                            float measuredHeight3 = this.H.getMeasuredHeight();
                            float f19 = this.W;
                            float height4 = overlayContainerView.getHeight() - this.X;
                            this.A = false;
                            float f20 = f13 + measuredHeight3;
                            float f21 = height4 - f19;
                            sx5 sx5Var4 = this.E;
                            if (f20 > f21) {
                                sx5Var4.x = f19;
                                float f22 = height4 - measuredHeight3;
                                this.f0 = f22;
                                this.d0 = (f19 + f13) - f22;
                            } else {
                                sx5Var4.x = Math.max(f19, Math.min((height4 - measuredHeight3) - f13, fArr[1]));
                                this.f0 = this.E.x + f13;
                            }
                        }
                        boolean z7 = this.A;
                        if (z7 && z && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.K) != null) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                        }
                        if (this.c0) {
                            measuredHeight = this.f0;
                        } else {
                            sx5 sx5Var5 = this.E;
                            measuredHeight = z7 ? sx5Var5.x - this.H.getMeasuredHeight() : sx5Var5.x + f13;
                        }
                        int i11 = (int) measuredHeight;
                        width = (int) (((this.E.w + f14) - this.H.getMeasuredWidth()) + pm.M(4.0f));
                        if (this.T == 3) {
                            width = (int) (this.E.w - pm.M(8.0f));
                        }
                        height = i11;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(pm.S());
                        } else if (viewGroup3 != null) {
                            overlayContainerView.dispatchTouchEvent(pm.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i12 = ave.y8;
                        wue wueVar = this.d;
                        W(ave.q1(0.06f, ave.u0(i12, wueVar)));
                        xve K = bwe.K(0.06f, i12);
                        if (this.H != null) {
                            int i13 = 0;
                            while (i13 < this.H.getChildCount()) {
                                View childAt3 = i13 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i13);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i14 = 0; i14 < actionBarPopupWindow$ActionBarPopupWindowLayout5.getItemsCount(); i14++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout5.P.getChildAt(i14);
                                        if (childAt4 instanceof l8) {
                                            bwe.i(childAt4, K, wueVar);
                                        }
                                    }
                                } else if (childAt3 instanceof l8) {
                                    bwe.i(childAt3, K, wueVar);
                                }
                                i13++;
                            }
                        }
                        um0Var = this.x;
                        if (um0Var == null) {
                            um0Var = u3h.k(wueVar);
                        }
                        i3 = this.C;
                        if (i3 <= 0) {
                            i3 = pm.M(this.x != null ? 22.0f : 12.0f);
                        }
                        f45 f45Var = this.n;
                        c = new en0(f45Var, f45Var, f45Var).c(this.H, null, true);
                        c.q(um0Var);
                        c.r(pm.M(f3));
                        c.V.e = true;
                        float f23 = i3;
                        c.s(f23);
                        f4 = this.D;
                        if (f4 >= 0.0f) {
                            c.a0 = f4;
                        }
                        this.v0 = c;
                        float f24 = width;
                        float f25 = height;
                        c.i(this.q + f24, this.r + f25);
                        viewGroup = this.H;
                        if (viewGroup == this.K && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f26 = f24 + this.q;
                            final float f27 = f25 + this.r;
                            for (int i15 = 0; i15 < this.H.getChildCount(); i15++) {
                                View childAt5 = this.H.getChildAt(i15);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    f45 f45Var2 = this.n;
                                    final cn0 c2 = new en0(f45Var2, f45Var2, f45Var2).c(childAt5, null, true);
                                    c2.q(um0Var);
                                    c2.r(pm.M(f3));
                                    c2.V.e = true;
                                    c2.s(f23);
                                    float f28 = this.D;
                                    if (f28 >= 0.0f) {
                                        c2.a0 = f28;
                                    }
                                    c2.i(childAt5.getLeft() + f26, childAt5.getTop() + f27);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: nx5
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
                                            cn0.this.i(f26 + i16, f27 + i17);
                                        }
                                    });
                                    childAt5.setBackground(c2);
                                }
                            }
                        } else {
                            this.H.setBackground(c);
                        }
                    }
                    px5 px5Var3 = this.m;
                    px5Var3.g = this.P;
                    float f29 = width + this.q;
                    this.s0 = f29;
                    float f30 = height + this.r;
                    this.t0 = f30;
                    px5Var3.showAtLocation(overlayContainerView, 0, (int) f29, (int) f30);
                    ValueAnimator valueAnimator3 = this.F0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.y && this.S) {
                        px5 px5Var4 = this.m;
                        px5Var4.b = true;
                        px5Var4.c = (short) 120;
                    }
                    if (this.w && r14 != 0) {
                        if (r14.getParent() != null) {
                            r14.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        d7 d7Var = new d7(new WeakReference(this), (byte) 6);
                        this.K0 = d7Var;
                        r14.setOnTouchListener(d7Var);
                    }
                    if (this.S && this.d0 > 0.0f && this.E != null) {
                        View.OnTouchListener onTouchListener = this.m.k;
                        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                        OverScroller overScroller = new OverScroller(context);
                        Runnable[] runnableArr = new Runnable[1];
                        runnableArr[0] = new vv5(this, overScroller, runnableArr, b2);
                        this.m.setTouchInterceptor(new qx5(this, overScroller, scaledTouchSlop, runnableArr, onTouchListener));
                    }
                    if (this.w0) {
                        F();
                        return;
                    }
                    return;
                }
                f9 = (((overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z2 = false;
            height = (int) (overlayContainerView.getY() + f9 + height2);
            if (z) {
                actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
            }
            if (this.S) {
            }
            f3 = 8.0f;
            if (!this.w) {
            }
            if (this.v) {
                int i122 = ave.y8;
                wue wueVar2 = this.d;
                W(ave.q1(0.06f, ave.u0(i122, wueVar2)));
                xve K2 = bwe.K(0.06f, i122);
                if (this.H != null) {
                }
                um0Var = this.x;
                if (um0Var == null) {
                }
                i3 = this.C;
                if (i3 <= 0) {
                }
                f45 f45Var3 = this.n;
                c = new en0(f45Var3, f45Var3, f45Var3).c(this.H, null, true);
                c.q(um0Var);
                c.r(pm.M(f3));
                c.V.e = true;
                float f232 = i3;
                c.s(f232);
                f4 = this.D;
                if (f4 >= 0.0f) {
                }
                this.v0 = c;
                float f242 = width;
                float f252 = height;
                c.i(this.q + f242, this.r + f252);
                viewGroup = this.H;
                if (viewGroup == this.K) {
                }
                this.H.setBackground(c);
            }
            px5 px5Var32 = this.m;
            px5Var32.g = this.P;
            float f292 = width + this.q;
            this.s0 = f292;
            float f302 = height + this.r;
            this.t0 = f302;
            px5Var32.showAtLocation(overlayContainerView, 0, (int) f292, (int) f302);
            ValueAnimator valueAnimator32 = this.F0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.y) {
                px5 px5Var42 = this.m;
                px5Var42.b = true;
                px5Var42.c = (short) 120;
            }
            if (this.w) {
                if (r14.getParent() != null) {
                }
                d7 d7Var2 = new d7(new WeakReference(this), (byte) 6);
                this.K0 = d7Var2;
                r14.setOnTouchListener(d7Var2);
            }
            if (this.S) {
                View.OnTouchListener onTouchListener2 = this.m.k;
                int scaledTouchSlop2 = ViewConfiguration.get(context).getScaledTouchSlop();
                OverScroller overScroller2 = new OverScroller(context);
                Runnable[] runnableArr2 = new Runnable[1];
                runnableArr2[0] = new vv5(this, overScroller2, runnableArr2, b2);
                this.m.setTouchInterceptor(new qx5(this, overScroller2, scaledTouchSlop2, runnableArr2, onTouchListener2));
            }
            if (this.w0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / 2;
        }
        z2 = false;
        if (z) {
        }
        if (this.S) {
        }
        f3 = 8.0f;
        if (!this.w) {
        }
        if (this.v) {
        }
        px5 px5Var322 = this.m;
        px5Var322.g = this.P;
        float f2922 = width + this.q;
        this.s0 = f2922;
        float f3022 = height + this.r;
        this.t0 = f3022;
        px5Var322.showAtLocation(overlayContainerView, 0, (int) f2922, (int) f3022);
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
        int i3 = ave.y8;
        int i4 = ave.z8;
        s8d f = zhf.h(i).f();
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        byte b = 0;
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(iif.r(f));
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : pm.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? pm.M(43.0f) : 0, 0);
        wf0 wf0Var = new wf0(context);
        wf0Var.getImageReceiver().d = i;
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(f);
        wf0Var.setRoundRadius(pm.M(34.0f));
        wf0Var.g(f, nd0Var);
        wf0Var.setScaleX(z ? 0.84f : 1.0f);
        wf0Var.setScaleY(z ? 0.84f : 1.0f);
        c8Var.addView(wf0Var, g2i.d(34, 34.0f, (rf6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        wue wueVar = this.d;
        if (z) {
            View view = new View(context);
            int M = pm.M(34.0f);
            int i5 = ave.xi;
            que queVar = new que(pm.M(2.0f), ave.u0(i5, wueVar), M);
            view.setBackground(queVar);
            bwe.x(view, queVar, i5, wueVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, g2i.b(36.0f, 36.0f, (rf6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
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
                c8Var.setOnClickListener(new lx5(this, runnable, b));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, g2i.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(pm.M(i2));
                    r(c8Var, g2i.o(this.j0, -2));
                    return;
                }
            }
            intValue = ave.u0(i3, wueVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : ave.u0(i4, wueVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new lx5(this, runnable, b));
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
        int i2 = ave.y8;
        int i3 = ave.z8;
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            c8Var.setText(iqbVar.title);
            c8Var.setSubtext(gd2.V(iqbVar) ? rf6.M0(2131751313, null) : rf6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof s8d) {
            s8d s8dVar = (s8d) tLObject;
            c8Var.setText(iif.r(s8dVar));
            if (s8dVar.id == zhf.h(zhf.w0).e()) {
                c8Var.setSubtext(rf6.M0(2131742757, null));
            } else if (iif.v(s8dVar)) {
                c8Var.setSubtext(rf6.M0(2131753111, null));
            }
        }
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : pm.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? pm.M(43.0f) : 0, 0);
        wf0 wf0Var = new wf0(context);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        wf0Var.setRoundRadius(pm.M(34.0f));
        wf0Var.g(tLObject, nd0Var);
        wf0Var.setScaleX(z ? 0.84f : 1.0f);
        wf0Var.setScaleY(z ? 0.84f : 1.0f);
        c8Var.addView(wf0Var, g2i.d(34, 34.0f, (rf6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        wue wueVar = this.d;
        if (z) {
            View view = new View(context);
            int M = pm.M(34.0f);
            int i4 = ave.xi;
            que queVar = new que(pm.M(2.0f), ave.u0(i4, wueVar), M);
            view.setBackground(queVar);
            bwe.x(view, queVar, i4, wueVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, g2i.b(36.0f, 36.0f, (rf6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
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
                c8Var.setOnClickListener(new lx5(this, runnable, (byte) 4));
                i = this.j0;
                if (i > 0) {
                    r(c8Var, g2i.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(pm.M(i));
                    r(c8Var, g2i.o(this.j0, -2));
                    return;
                }
            }
            intValue = ave.u0(i2, wueVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : ave.u0(i3, wueVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new lx5(this, runnable, (byte) 4));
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
        int i2 = ave.y8;
        int i3 = ave.z8;
        c8 c8Var = new c8(1, this.d, this.e, false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        Integer num2 = this.C0;
        wue wueVar = this.d;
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
                    r(c8Var, g2i.o(-1, -2));
                    return c8Var;
                }
                c8Var.setMinimumWidth(pm.M(i));
                r(c8Var, g2i.o(this.j0, -2));
                return c8Var;
            }
            intValue = ave.u0(i2, wueVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : ave.u0(i3, wueVar));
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
    public final void i(boolean z, int i, xk9 xk9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = ave.y8;
        int i4 = ave.z8;
        c8 c8Var = new c8((i == 0 && xk9Var == null) ? 1 : 2, this.d, this.e, false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        if (xk9Var != null) {
            c8Var.k(str, 0, xk9Var);
        } else if (i != 0) {
            c8Var.k(str, i, null);
        } else {
            c8Var.setText(str);
        }
        c8Var.setChecked(z);
        Integer num2 = this.C0;
        wue wueVar = this.d;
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
                c8Var.setOnClickListener(new lx5(this, runnable, (byte) 5));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, g2i.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(pm.M(i2));
                    r(c8Var, g2i.o(this.j0, -2));
                    return;
                }
            }
            intValue = ave.u0(i3, wueVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : ave.u0(i4, wueVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new lx5(this, runnable, (byte) 5));
        i2 = this.j0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject f2 = gg7.w1(i).f2(j);
        n(f2, rf6.M0(f2 instanceof s8d ? 2131742955 : (f2 instanceof iqb) && gd2.V((iqb) f2) ? 2131742969 : 2131742962, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, g2i.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, ave.z8, ave.y8, runnable);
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
        int i = ave.c6;
        wue wueVar = this.d;
        rq9 W = ave.W(ave.u0(i, wueVar), 0, 12);
        xve M = bwe.M(i);
        frameLayout.setBackground(W);
        bwe.j(frameLayout, W, null, M, wueVar);
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(17.0f));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        wf0Var.g(tLObject, nd0Var);
        frameLayout.addView(wf0Var, g2i.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        bwe.X(textView, ave.d5, wueVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof s8d) {
            textView.setText(iif.r((s8d) tLObject));
        } else if (tLObject instanceof iqb) {
            textView.setText(((iqb) tLObject).title);
        }
        TextView m = qp8.m(frameLayout, textView, g2i.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        bwe.X(m, ave.k5, wueVar);
        m.setTextSize(1, 13.0f);
        m.setText(pm.J2(str, false, pm.M(1.0f), pm.M(0.66f)));
        frameLayout.addView(m, g2i.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new lx5(this, runnable, b));
        r(frameLayout, g2i.o(-1, 52));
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
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g2i.z(-1.0f), g2i.z(i3 > 0 ? i3 / pm.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new jx5(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, g2i.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        ac acVar = new ac(this.e, (byte) 26);
        acVar.setTextSize(1, i);
        bwe.X(acVar, ave.d5, this.d);
        acVar.setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        acVar.setText(wx3.m(charSequence, acVar.getPaint().getFontMetricsInt(), false, null, 0));
        acVar.setTag(R.id.fit_width_tag, 1);
        acVar.setTypeface(null);
        ws7.i(acVar);
        if (i2 > 0) {
            acVar.setMaxWidth(i2);
        }
        r(acVar, g2i.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, g2i.o(-1, -2));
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
            on textView = ((c8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + wj5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        yoa yoaVar;
        if (this.J0) {
            this.J0 = false;
            return;
        }
        if (this.I0 && (yoaVar = this.G0) != null) {
            yoaVar.a(true);
            return;
        }
        px5 px5Var = this.m;
        if (px5Var != null) {
            px5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        sx5 sx5Var = this.E;
        if (sx5Var == null) {
            return;
        }
        this.E = null;
        sx5Var.a = this.B && this.S;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(sx5Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new nb4((Object) sx5Var, (byte) 27));
        this.F0.addListener(new k8(this, sx5Var, viewGroup, (byte) 9));
        if (sx5Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(t43.g);
        } else {
            boolean z = this.S;
            if (z && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(t43.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(t43.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        px5 px5Var;
        View contentView;
        if (!this.y || !this.S || (px5Var = this.m) == null || (contentView = px5Var.getContentView()) == null) {
            return;
        }
        float j = os2.j(f, 0.35f, 0.45f, 1.0f, 0.0f);
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.A ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(j);
        float V1 = pm.V1(0.94f, 1.0f, j);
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

    public wx5(ViewGroup viewGroup, wue wueVar, View view, boolean z, boolean z2, boolean z3) {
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
        this.d = wueVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) pm.B(ave.u0(ave.X5, wueVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public wx5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, wue wueVar) {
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
        this.d = wueVar;
    }
}
