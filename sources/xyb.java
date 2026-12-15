// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class xyb {
    public static final wyb a = new wyb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 34, i, rxbVar);
    }

    public static void B(View view, Drawable drawable, tyb tybVar, rxb rxbVar) {
        view.setBackground(drawable);
        j(view, drawable, tybVar, null, rxbVar);
    }

    public static void C(TextView textView, int i, rxb rxbVar) {
        n(textView, 3, i, -1, 0, 0.0f, rxbVar);
    }

    public static void D(TextView textView, int i, rxb rxbVar) {
        n(textView, 1, i, -1, 0, 0.0f, rxbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, rxb rxbVar) {
        editTextBoldCursor.v(vxb.u0(i, rxbVar), vxb.u0(i2, rxbVar), vxb.u0(i3, rxbVar));
        T(editTextBoldCursor, 31, i, rxbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, rxbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, rxbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, rxb rxbVar) {
        n(textView, 2, i, -1, 0, 0.0f, rxbVar);
    }

    public static void H(RecyclerView recyclerView, int i, rxb rxbVar) {
        l(recyclerView, 21, i, rxbVar);
    }

    public static void I(int i, bf5 bf5Var) {
        l(bf5Var, 20, i, null);
    }

    public static void J(ag9 ag9Var, int i, rxb rxbVar) {
        l(ag9Var, 20, i, rxbVar);
    }

    public static tyb K(float f, int i) {
        return new tyb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wyb L(boolean z, int i, HashSet hashSet) {
        wyb wybVar = a;
        if (wybVar.e) {
            wybVar = new wyb();
        }
        wybVar.e = true;
        wybVar.b = z;
        wybVar.c = i;
        wybVar.d = hashSet;
        wybVar.a.clear();
        return wybVar;
    }

    public static tyb M(int i) {
        return new tyb(i, -1, 0.0f, 0);
    }

    public static ryb N(View view, int i, int i2, int i3, int i4, float f, rxb rxbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        ryb[] rybVarArr = o(view, true).a;
        ryb rybVar = rybVarArr[i];
        if (rybVar == null) {
            rybVar = new ryb();
            rybVarArr[i] = rybVar;
        }
        ryb rybVar2 = rybVar;
        rybVar2.c(i2, i3, i4, f, rxbVar);
        rybVar2.g = i5;
        rybVar2.i = porterDuffColorFilter;
        return rybVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, rxb rxbVar) {
        radioButton.b(vxb.u0(i, rxbVar), vxb.u0(i2, rxbVar));
        l(radioButton, 23, i, rxbVar);
        l(radioButton, 24, i2, rxbVar);
    }

    public static int P(int i, int i2, int i3, float f, rxb rxbVar) {
        int u0 = vxb.u0(i, rxbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : nxb.b(u0) : vxb.s(u0, vxb.u0(i2, rxbVar)) : hp2.f(f, u0, vxb.u0(i2, rxbVar)) : vxb.p1(f, u0) : hp2.o(u0, (int) f);
    }

    public static void Q(View view, tv9 tv9Var, tyb tybVar, tyb tybVar2) {
        R(view, tv9Var, tybVar, tybVar2, null);
    }

    public static void R(View view, Drawable drawable, tyb tybVar, tyb tybVar2, rxb rxbVar) {
        view.setBackground(drawable);
        j(view, drawable, tybVar, tybVar2, rxbVar);
    }

    public static void S(View view, ryb rybVar, int i) {
        byte b2 = rybVar.l;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    ((a) view).L(i, b2 == 2);
                    break;
                }
                break;
            case 3:
            case 4:
                if (view instanceof a) {
                    ((a) view).K(i, b2 == 4);
                    break;
                }
                break;
            case 5:
                if (view instanceof a) {
                    ((a) view).setTitleColor(i);
                    break;
                }
                break;
            case 6:
                if (view instanceof a) {
                    ((a) view).setSubtitleColor(i);
                    break;
                }
                break;
            default:
                switch (b2) {
                    case 20:
                        if (view instanceof ag9) {
                            ((ag9) view).setSelectorDrawableColor(i);
                            break;
                        }
                        break;
                    case 21:
                        if (view instanceof RecyclerView) {
                            ((RecyclerView) view).setGlowColor(i);
                            break;
                        }
                        break;
                    case 22:
                        WeakReference weakReference = rybVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != rybVar.g) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                            view.invalidate();
                            break;
                        }
                        break;
                    case 23:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setBackgroundColor(i);
                            break;
                        }
                        break;
                    case 24:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setCheckedColor(i);
                            break;
                        }
                        break;
                    default:
                        if (view instanceof EditTextBoldCursor) {
                            EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                            switch (b2) {
                                case ov7.S /* 30 */:
                                    editTextBoldCursor.setCursorColor(i);
                                    break;
                                case 31:
                                    editTextBoldCursor.setLineColor(i);
                                    break;
                                case 32:
                                    editTextBoldCursor.setActiveLineColor(i);
                                    break;
                                case 33:
                                    editTextBoldCursor.setErrorLineColor(i);
                                    break;
                                case 34:
                                    editTextBoldCursor.setHintColor(i);
                                    break;
                                case 35:
                                    editTextBoldCursor.setHeaderHintColor(i);
                                    break;
                                case 36:
                                    editTextBoldCursor.setHandlesColor(i);
                                    break;
                            }
                        }
                        break;
                }
        }
    }

    public static ryb T(View view, int i, int i2, rxb rxbVar) {
        ryb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, rxbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, rxb rxbVar) {
        m(joVar, i, -1, 0, 0.0f, rxbVar);
    }

    public static void V(sva svaVar, int i) {
        W(svaVar, i, null);
    }

    public static void W(sva svaVar, int i, rxb rxbVar) {
        m(svaVar, i, -1, 0, 0.0f, rxbVar);
    }

    public static void X(TextView textView, int i, rxb rxbVar) {
        m(textView, i, -1, 0, 0.0f, rxbVar);
    }

    public static void Y(TextView textView, tyb tybVar, rxb rxbVar) {
        m(textView, tybVar.a, tybVar.b, tybVar.c, tybVar.d, rxbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = vxb.V0(context, i, vxb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        ryb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = vxb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, rxb rxbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, rxbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int g;
        int b2;
        boolean z;
        int b3;
        int textColor;
        int currentTextColor;
        int currentHintTextColor;
        int defaultColor;
        int color;
        a aVar;
        u5 u5Var;
        syb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                ryb rybVar = o.a[i2];
                if (rybVar != null && !rybVar.a()) {
                    int b4 = rybVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == rybVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                rybVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == rybVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                rybVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == rybVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                rybVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == rybVar.i) {
                                    if (b4 != rybVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, rybVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        rybVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            rybVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != rybVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        rybVar.g = b4;
                                    }
                                }
                            }
                            if ((view instanceof s6) && (aVar = ((s6) view).b) != null && aVar.M0 && (u5Var = aVar.G) != null && u5Var == view) {
                                color = u5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != rybVar.g) {
                            }
                            if (color != b4) {
                            }
                            rybVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == rybVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            rybVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof sva;
                        if (z2) {
                            textColor = ((sva) view).getTextColor();
                        } else if (view instanceof jo) {
                            textColor = ((jo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (rybVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((sva) view).setTextColor(b4);
                                } else {
                                    ((jo) view).setTextColor(b4);
                                }
                            }
                            rybVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    ryb rybVar2 = (ryb) o.b.get(i4);
                    Drawable drawable = (Drawable) rybVar2.j.get();
                    if (drawable == null || rybVar2.a() || (!(rybVar2.k || drawable.getColorFilter() == rybVar2.i) || (b3 = rybVar2.b()) == rybVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, rybVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        rybVar2.i = porterDuffColorFilter2;
                        rybVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                ryb rybVar3 = o.e;
                if (rybVar3 != null && !rybVar3.a()) {
                    int b5 = rybVar3.b();
                    int t = t(o.d);
                    if (t == rybVar3.g || t == b5) {
                        if (t != b5) {
                            Drawable drawable2 = o.d;
                            Drawable drawable3 = drawable2 instanceof InsetDrawable ? ((InsetDrawable) drawable2).getDrawable() : drawable2;
                            if (drawable3 instanceof RippleDrawable) {
                                RippleDrawable rippleDrawable = (RippleDrawable) drawable3;
                                drawable3 = (rippleDrawable.getNumberOfLayers() <= 0 || rippleDrawable.getId(0) == 16908334) ? null : rippleDrawable.getDrawable(0);
                            }
                            if (drawable3 instanceof ShapeDrawable) {
                                ((ShapeDrawable) drawable3).getPaint().setColor(b5);
                                drawable2.invalidateSelf();
                            } else if (drawable3 instanceof ColorDrawable) {
                                ((ColorDrawable) drawable3).setColor(b5);
                            }
                        }
                        rybVar3.g = b5;
                    }
                }
                ryb rybVar4 = o.f;
                if (rybVar4 != null && !rybVar4.a() && (o.d instanceof RippleDrawable) && (b2 = rybVar4.b()) != rybVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    rybVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    ryb rybVar5 = (ryb) o.c.get(i5);
                    if (!rybVar5.a()) {
                        int b6 = rybVar5.b();
                        if (rybVar5.m) {
                            byte b7 = rybVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        g = ((a) view).s0;
                                        break;
                                    } else {
                                        i = rybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        g = ((a) view).t0;
                                        break;
                                    } else {
                                        i = rybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        g = ((a) view).q0;
                                        break;
                                    } else {
                                        i = rybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        g = ((a) view).r0;
                                        break;
                                    } else {
                                        i = rybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        g = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = rybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        g = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = rybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof ag9) {
                                                g = ((ag9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = rybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                g = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = rybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = rybVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = rybVar5.g;
                                                g = ~i;
                                                break;
                                            } else {
                                                g = rybVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = rybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = rybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case ov7.S /* 30 */:
                                                        g = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        g = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        g = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        g = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        g = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        g = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        g = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = rybVar5.g;
                                            g = ~i;
                                            break;
                                    }
                            }
                            if (g != rybVar5.g || g == b6) {
                                if (g != b6) {
                                    if (rybVar5.m) {
                                        S(view, rybVar5, b6);
                                    } else {
                                        vyb vybVar = rybVar5.o;
                                        if (vybVar != null) {
                                            vybVar.e(b6, view);
                                        }
                                    }
                                }
                                rybVar5.g = b6;
                            }
                        } else {
                            uyb uybVar = rybVar5.n;
                            if (uybVar != null) {
                                g = uybVar.g(view);
                                if (g != rybVar5.g) {
                                }
                                if (g != b6) {
                                }
                                rybVar5.g = b6;
                            } else {
                                i = rybVar5.g;
                                g = ~i;
                                if (g != rybVar5.g) {
                                }
                                if (g != b6) {
                                }
                                rybVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, rxb rxbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, rxbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        wyb L = L(z, 0, null);
        try {
            List j = bm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            L.b(actionBarLayout);
        } finally {
            L.a();
        }
    }

    public static void c(me5 me5Var, int i) {
        l(me5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        wyb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, rxb rxbVar) {
        l(aVar, 5, i, rxbVar);
    }

    public static tyb e(int i) {
        return new tyb(i, -1, 0.0f, 5);
    }

    public static void f(ryb rybVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(rybVar.a));
        int i = rybVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static tyb g(int i, int i2) {
        return new tyb(i, -1, i2, 1);
    }

    public static void h(int i, rxb rxbVar, View view) {
        int P = P(i, -1, 0, 0.0f, rxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, rxbVar, P, null);
    }

    public static void i(View view, tyb tybVar, rxb rxbVar) {
        int i = tybVar.a;
        int i2 = tybVar.b;
        byte b2 = tybVar.c;
        float f = tybVar.d;
        int P = P(i, i2, b2, f, rxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, rxbVar, P, null);
    }

    public static void j(View view, Drawable drawable, tyb tybVar, tyb tybVar2, rxb rxbVar) {
        syb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (tybVar != null) {
                ryb rybVar = new ryb();
                o.e = rybVar;
                rybVar.c(tybVar.a, tybVar.b, tybVar.c, tybVar.d, rxbVar);
                rybVar.g = t(drawable);
            }
            if (tybVar2 != null) {
                ryb rybVar2 = new ryb();
                o.f = rybVar2;
                rybVar2.c(tybVar2.a, tybVar2.b, tybVar2.c, tybVar2.d, rxbVar);
                rybVar2.g = rybVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, rxb rxbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, rxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        syb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        ryb rybVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ryb rybVar2 = (ryb) o.b.get(size);
            Drawable drawable2 = (Drawable) rybVar2.j.get();
            if (drawable2 == drawable) {
                rybVar = rybVar2;
            } else if (drawable2 == null || (!rybVar2.k && drawable2.getColorFilter() != rybVar2.i)) {
                o.b.remove(size);
            }
        }
        if (rybVar == null) {
            rybVar = new ryb();
            rybVar.j = new WeakReference(drawable);
            o.b.add(rybVar);
        }
        ryb rybVar3 = rybVar;
        rybVar3.c(i, i2, i3, f, rxbVar);
        rybVar3.g = P;
        rybVar3.i = porterDuffColorFilter;
        rybVar3.h = mode;
        rybVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, rxb rxbVar) {
        ryb T = T(view, i, i2, rxbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, rxb rxbVar) {
        int P = P(i, i2, i3, f, rxbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof sva) {
            ((sva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, rxbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, rxb rxbVar) {
        int P = P(i2, i3, i4, f, rxbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, rxbVar, P, null);
    }

    public static syb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof syb) {
            return (syb) tag;
        }
        if (!z) {
            return null;
        }
        syb sybVar = new syb();
        view.setTag(R.id.theme_bind, sybVar);
        return sybVar;
    }

    public static tyb p(int i, int i2) {
        return new tyb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        wyb L = L(true, 1, hashSet);
        try {
            List j = bm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            return hashSet;
        } finally {
            L.a();
        }
    }

    public static void s(ImageView imageView, int i, rxb rxbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, rxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, rxbVar, P, porterDuffColorFilter).h = mode;
    }

    public static int t(Drawable drawable) {
        if (drawable instanceof InsetDrawable) {
            drawable = ((InsetDrawable) drawable).getDrawable();
        }
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            drawable = (rippleDrawable.getNumberOfLayers() <= 0 || rippleDrawable.getId(0) == 16908334) ? null : rippleDrawable.getDrawable(0);
        }
        if (drawable instanceof ShapeDrawable) {
            return ((ShapeDrawable) drawable).getPaint().getColor();
        }
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    public static void u(EditTextBoldCursor editTextBoldCursor, int i) {
        v(editTextBoldCursor, i, null);
    }

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 30, i, rxbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ryb w(int i, View view) {
        syb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((ryb) o.c.get(i2)).l == i) {
                return (ryb) o.c.get(i2);
            }
        }
        ryb rybVar = new ryb();
        rybVar.l = i;
        o.c.add(rybVar);
        return rybVar;
    }

    public static void x(View view, Drawable drawable, int i, rxb rxbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, rxbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 36, i, rxbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 35, i, rxbVar);
    }
}
