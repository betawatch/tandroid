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
import android.widget.FrameLayout;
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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class vub {
    public static final uub a = new uub();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 34, i, stbVar);
    }

    public static void B(View view, Drawable drawable, rub rubVar, stb stbVar) {
        view.setBackground(drawable);
        j(view, drawable, rubVar, null, stbVar);
    }

    public static void C(TextView textView, int i, stb stbVar) {
        n(textView, 3, i, -1, 0, 0.0f, stbVar);
    }

    public static void D(TextView textView, int i, stb stbVar) {
        n(textView, 1, i, -1, 0, 0.0f, stbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, stb stbVar) {
        editTextBoldCursor.v(xtb.v0(i, stbVar), xtb.v0(i2, stbVar), xtb.v0(i3, stbVar));
        T(editTextBoldCursor, 31, i, stbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, stbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, stbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, stb stbVar) {
        n(textView, 2, i, -1, 0, 0.0f, stbVar);
    }

    public static void H(RecyclerView recyclerView, int i, stb stbVar) {
        l(recyclerView, 21, i, stbVar);
    }

    public static void I(int i, mc5 mc5Var) {
        l(mc5Var, 20, i, null);
    }

    public static void J(mc9 mc9Var, int i, stb stbVar) {
        l(mc9Var, 20, i, stbVar);
    }

    public static rub K(float f, int i) {
        return new rub(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static uub L(boolean z, int i, HashSet hashSet) {
        uub uubVar = a;
        if (uubVar.e) {
            uubVar = new uub();
        }
        uubVar.e = true;
        uubVar.b = z;
        uubVar.c = i;
        uubVar.d = hashSet;
        uubVar.a.clear();
        return uubVar;
    }

    public static rub M(int i) {
        return new rub(i, -1, 0.0f, 0);
    }

    public static pub N(View view, int i, int i2, int i3, int i4, float f, stb stbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        pub[] pubVarArr = o(view, true).a;
        pub pubVar = pubVarArr[i];
        if (pubVar == null) {
            pubVar = new pub();
            pubVarArr[i] = pubVar;
        }
        pub pubVar2 = pubVar;
        pubVar2.c(i2, i3, i4, f, stbVar);
        pubVar2.g = i5;
        pubVar2.i = porterDuffColorFilter;
        return pubVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, stb stbVar) {
        radioButton.b(xtb.v0(i, stbVar), xtb.v0(i2, stbVar));
        l(radioButton, 23, i, stbVar);
        l(radioButton, 24, i2, stbVar);
    }

    public static int P(int i, int i2, int i3, float f, stb stbVar) {
        int v0 = xtb.v0(i, stbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? v0 : otb.b(v0) : xtb.v(v0, xtb.v0(i2, stbVar)) : lo2.f(f, v0, xtb.v0(i2, stbVar)) : xtb.p1(f, v0) : lo2.o(v0, (int) f);
    }

    public static void Q(View view, eg0 eg0Var, rub rubVar, rub rubVar2) {
        R(view, eg0Var, rubVar, rubVar2, null);
    }

    public static void R(View view, Drawable drawable, rub rubVar, rub rubVar2, stb stbVar) {
        view.setBackground(drawable);
        j(view, drawable, rubVar, rubVar2, stbVar);
    }

    public static void S(View view, pub pubVar, int i) {
        byte b2 = pubVar.l;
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
                        if (view instanceof mc9) {
                            ((mc9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = pubVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != pubVar.g) {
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
                                case es7.S /* 30 */:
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

    public static pub T(View view, int i, int i2, stb stbVar) {
        pub w = w(i, view);
        w.c(i2, -1, 0, 0.0f, stbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(un unVar, int i, stb stbVar) {
        m(unVar, i, -1, 0, 0.0f, stbVar);
    }

    public static void V(ura uraVar, int i) {
        W(uraVar, i, null);
    }

    public static void W(ura uraVar, int i, stb stbVar) {
        m(uraVar, i, -1, 0, 0.0f, stbVar);
    }

    public static void X(TextView textView, int i, stb stbVar) {
        m(textView, i, -1, 0, 0.0f, stbVar);
    }

    public static void Y(TextView textView, rub rubVar, stb stbVar) {
        m(textView, rubVar.a, rubVar.b, rubVar.c, rubVar.d, stbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = xtb.V0(context, i, xtb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        pub T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = xtb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, stb stbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, stbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int e;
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
        qub o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                pub pubVar = o.a[i2];
                if (pubVar != null && !pubVar.a()) {
                    int b4 = pubVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == pubVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                pubVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == pubVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                pubVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == pubVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                pubVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == pubVar.i) {
                                    if (b4 != pubVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, pubVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        pubVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            pubVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != pubVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        pubVar.g = b4;
                                    }
                                }
                            }
                            if ((view instanceof r6) && (aVar = ((r6) view).b) != null && aVar.M0 && (u5Var = aVar.G) != null && u5Var == view) {
                                color = u5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != pubVar.g) {
                            }
                            if (color != b4) {
                            }
                            pubVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == pubVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            pubVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof ura;
                        if (z2) {
                            textColor = ((ura) view).getTextColor();
                        } else if (view instanceof un) {
                            textColor = ((un) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (pubVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((ura) view).setTextColor(b4);
                                } else {
                                    ((un) view).setTextColor(b4);
                                }
                            }
                            pubVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    pub pubVar2 = (pub) o.b.get(i4);
                    Drawable drawable = (Drawable) pubVar2.j.get();
                    if (drawable == null || pubVar2.a() || (!(pubVar2.k || drawable.getColorFilter() == pubVar2.i) || (b3 = pubVar2.b()) == pubVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, pubVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        pubVar2.i = porterDuffColorFilter2;
                        pubVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                pub pubVar3 = o.e;
                if (pubVar3 != null && !pubVar3.a()) {
                    int b5 = pubVar3.b();
                    int t = t(o.d);
                    if (t == pubVar3.g || t == b5) {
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
                        pubVar3.g = b5;
                    }
                }
                pub pubVar4 = o.f;
                if (pubVar4 != null && !pubVar4.a() && (o.d instanceof RippleDrawable) && (b2 = pubVar4.b()) != pubVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    pubVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    pub pubVar5 = (pub) o.c.get(i5);
                    if (!pubVar5.a()) {
                        int b6 = pubVar5.b();
                        if (pubVar5.m) {
                            byte b7 = pubVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).s0;
                                        break;
                                    } else {
                                        i = pubVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = pubVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).q0;
                                        break;
                                    } else {
                                        i = pubVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).r0;
                                        break;
                                    } else {
                                        i = pubVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = pubVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = pubVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof mc9) {
                                                e = ((mc9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = pubVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = pubVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = pubVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = pubVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = pubVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = pubVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = pubVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case es7.S /* 30 */:
                                                        e = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        e = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        e = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        e = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        e = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        e = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        e = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = pubVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != pubVar5.g || e == b6) {
                                if (e != b6) {
                                    if (pubVar5.m) {
                                        S(view, pubVar5, b6);
                                    } else {
                                        tub tubVar = pubVar5.o;
                                        if (tubVar != null) {
                                            tubVar.a(b6, view);
                                        }
                                    }
                                }
                                pubVar5.g = b6;
                            }
                        } else {
                            sub subVar = pubVar5.n;
                            if (subVar != null) {
                                e = subVar.e(view);
                                if (e != pubVar5.g) {
                                }
                                if (e != b6) {
                                }
                                pubVar5.g = b6;
                            } else {
                                i = pubVar5.g;
                                e = ~i;
                                if (e != pubVar5.g) {
                                }
                                if (e != b6) {
                                }
                                pubVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, stb stbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, stbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        uub L = L(z, 0, null);
        try {
            List j = ol.j();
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

    public static void c(xb5 xb5Var, int i) {
        l(xb5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        uub L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, stb stbVar) {
        l(aVar, 5, i, stbVar);
    }

    public static rub e(int i) {
        return new rub(i, -1, 0.0f, 5);
    }

    public static void f(pub pubVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(pubVar.a));
        int i = pubVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static rub g(int i, int i2) {
        return new rub(i, -1, i2, 1);
    }

    public static void h(int i, stb stbVar, View view) {
        int P = P(i, -1, 0, 0.0f, stbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, stbVar, P, null);
    }

    public static void i(View view, rub rubVar, stb stbVar) {
        int i = rubVar.a;
        int i2 = rubVar.b;
        byte b2 = rubVar.c;
        float f = rubVar.d;
        int P = P(i, i2, b2, f, stbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, stbVar, P, null);
    }

    public static void j(View view, Drawable drawable, rub rubVar, rub rubVar2, stb stbVar) {
        qub o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (rubVar != null) {
                pub pubVar = new pub();
                o.e = pubVar;
                pubVar.c(rubVar.a, rubVar.b, rubVar.c, rubVar.d, stbVar);
                pubVar.g = t(drawable);
            }
            if (rubVar2 != null) {
                pub pubVar2 = new pub();
                o.f = pubVar2;
                pubVar2.c(rubVar2.a, rubVar2.b, rubVar2.c, rubVar2.d, stbVar);
                pubVar2.g = pubVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, stb stbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, stbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        qub o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        pub pubVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pub pubVar2 = (pub) o.b.get(size);
            Drawable drawable2 = (Drawable) pubVar2.j.get();
            if (drawable2 == drawable) {
                pubVar = pubVar2;
            } else if (drawable2 == null || (!pubVar2.k && drawable2.getColorFilter() != pubVar2.i)) {
                o.b.remove(size);
            }
        }
        if (pubVar == null) {
            pubVar = new pub();
            pubVar.j = new WeakReference(drawable);
            o.b.add(pubVar);
        }
        pub pubVar3 = pubVar;
        pubVar3.c(i, i2, i3, f, stbVar);
        pubVar3.g = P;
        pubVar3.i = porterDuffColorFilter;
        pubVar3.h = mode;
        pubVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, stb stbVar) {
        pub T = T(view, i, i2, stbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, stb stbVar) {
        int P = P(i, i2, i3, f, stbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof ura) {
            ((ura) view).setTextColor(P);
        } else {
            ((un) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, stbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, stb stbVar) {
        int P = P(i2, i3, i4, f, stbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, stbVar, P, null);
    }

    public static qub o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof qub) {
            return (qub) tag;
        }
        if (!z) {
            return null;
        }
        qub qubVar = new qub();
        view.setTag(R.id.theme_bind, qubVar);
        return qubVar;
    }

    public static rub p(int i, int i2) {
        return new rub(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        uub L = L(true, 1, hashSet);
        try {
            List j = ol.j();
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

    public static void s(ImageView imageView, int i, stb stbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, stbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, stbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 30, i, stbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pub w(int i, View view) {
        qub o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((pub) o.c.get(i2)).l == i) {
                return (pub) o.c.get(i2);
            }
        }
        pub pubVar = new pub();
        pubVar.l = i;
        o.c.add(pubVar);
        return pubVar;
    }

    public static void x(View view, Drawable drawable, int i, stb stbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, stbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 36, i, stbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 35, i, stbVar);
    }
}
