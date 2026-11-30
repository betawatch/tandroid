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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class vsb {
    public static final usb a = new usb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, trb trbVar) {
        l(editTextBoldCursor, 34, i, trbVar);
    }

    public static void B(View view, Drawable drawable, rsb rsbVar, trb trbVar) {
        view.setBackground(drawable);
        j(view, drawable, rsbVar, null, trbVar);
    }

    public static void C(TextView textView, int i, trb trbVar) {
        n(textView, 3, i, -1, 0, 0.0f, trbVar);
    }

    public static void D(TextView textView, int i, trb trbVar) {
        n(textView, 1, i, -1, 0, 0.0f, trbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, trb trbVar) {
        editTextBoldCursor.u(xrb.v0(i, trbVar), xrb.v0(i2, trbVar), xrb.v0(i3, trbVar));
        T(editTextBoldCursor, 31, i, trbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, trbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, trbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, trb trbVar) {
        n(textView, 2, i, -1, 0, 0.0f, trbVar);
    }

    public static void H(RecyclerView recyclerView, int i, trb trbVar) {
        l(recyclerView, 21, i, trbVar);
    }

    public static void I(int i, ua5 ua5Var) {
        l(ua5Var, 20, i, null);
    }

    public static void J(ra9 ra9Var, int i, trb trbVar) {
        l(ra9Var, 20, i, trbVar);
    }

    public static rsb K(float f, int i) {
        return new rsb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static usb L(boolean z, int i, HashSet hashSet) {
        usb usbVar = a;
        if (usbVar.e) {
            usbVar = new usb();
        }
        usbVar.e = true;
        usbVar.b = z;
        usbVar.c = i;
        usbVar.d = hashSet;
        usbVar.a.clear();
        return usbVar;
    }

    public static rsb M(int i) {
        return new rsb(i, -1, 0.0f, 0);
    }

    public static psb N(View view, int i, int i2, int i3, int i4, float f, trb trbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        psb[] psbVarArr = o(view, true).a;
        psb psbVar = psbVarArr[i];
        if (psbVar == null) {
            psbVar = new psb();
            psbVarArr[i] = psbVar;
        }
        psb psbVar2 = psbVar;
        psbVar2.c(i2, i3, i4, f, trbVar);
        psbVar2.g = i5;
        psbVar2.i = porterDuffColorFilter;
        return psbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, trb trbVar) {
        radioButton.b(xrb.v0(i, trbVar), xrb.v0(i2, trbVar));
        l(radioButton, 23, i, trbVar);
        l(radioButton, 24, i2, trbVar);
    }

    public static int P(int i, int i2, int i3, float f, trb trbVar) {
        int v0 = xrb.v0(i, trbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? v0 : prb.b(v0) : xrb.v(v0, xrb.v0(i2, trbVar)) : fn2.f(f, v0, xrb.v0(i2, trbVar)) : xrb.p1(f, v0) : fn2.o(v0, (int) f);
    }

    public static void Q(View view, hf0 hf0Var, rsb rsbVar, rsb rsbVar2) {
        R(view, hf0Var, rsbVar, rsbVar2, null);
    }

    public static void R(View view, Drawable drawable, rsb rsbVar, rsb rsbVar2, trb trbVar) {
        view.setBackground(drawable);
        j(view, drawable, rsbVar, rsbVar2, trbVar);
    }

    public static void S(View view, psb psbVar, int i) {
        byte b2 = psbVar.l;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    ((a) view).H(i, b2 == 2);
                    break;
                }
                break;
            case 3:
            case 4:
                if (view instanceof a) {
                    ((a) view).G(i, b2 == 4);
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
                        if (view instanceof ra9) {
                            ((ra9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = psbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != psbVar.g) {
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
                                case lq7.S /* 30 */:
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

    public static psb T(View view, int i, int i2, trb trbVar) {
        psb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, trbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(in inVar, int i, trb trbVar) {
        m(inVar, i, -1, 0, 0.0f, trbVar);
    }

    public static void V(xpa xpaVar, int i) {
        W(xpaVar, i, null);
    }

    public static void W(xpa xpaVar, int i, trb trbVar) {
        m(xpaVar, i, -1, 0, 0.0f, trbVar);
    }

    public static void X(TextView textView, int i, trb trbVar) {
        m(textView, i, -1, 0, 0.0f, trbVar);
    }

    public static void Y(TextView textView, rsb rsbVar, trb trbVar) {
        m(textView, rsbVar.a, rsbVar.b, rsbVar.c, rsbVar.d, trbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = xrb.V0(context, i, xrb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        psb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = xrb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, trb trbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, trbVar);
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
        qsb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                psb psbVar = o.a[i2];
                if (psbVar != null && !psbVar.a()) {
                    int b4 = psbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == psbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                psbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == psbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                psbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == psbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                psbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == psbVar.i) {
                                    if (b4 != psbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, psbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        psbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            psbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != psbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        psbVar.g = b4;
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
                            if (color != psbVar.g) {
                            }
                            if (color != b4) {
                            }
                            psbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == psbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            psbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof xpa;
                        if (z2) {
                            textColor = ((xpa) view).getTextColor();
                        } else if (view instanceof in) {
                            textColor = ((in) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (psbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((xpa) view).setTextColor(b4);
                                } else {
                                    ((in) view).setTextColor(b4);
                                }
                            }
                            psbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    psb psbVar2 = (psb) o.b.get(i4);
                    Drawable drawable = (Drawable) psbVar2.j.get();
                    if (drawable == null || psbVar2.a() || (!(psbVar2.k || drawable.getColorFilter() == psbVar2.i) || (b3 = psbVar2.b()) == psbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, psbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        psbVar2.i = porterDuffColorFilter2;
                        psbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                psb psbVar3 = o.e;
                if (psbVar3 != null && !psbVar3.a()) {
                    int b5 = psbVar3.b();
                    int t = t(o.d);
                    if (t == psbVar3.g || t == b5) {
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
                        psbVar3.g = b5;
                    }
                }
                psb psbVar4 = o.f;
                if (psbVar4 != null && !psbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = psbVar4.b()) != psbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    psbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    psb psbVar5 = (psb) o.c.get(i5);
                    if (!psbVar5.a()) {
                        int b6 = psbVar5.b();
                        if (psbVar5.m) {
                            byte b7 = psbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).s0;
                                        break;
                                    } else {
                                        i = psbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = psbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).q0;
                                        break;
                                    } else {
                                        i = psbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).r0;
                                        break;
                                    } else {
                                        i = psbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = psbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = psbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof ra9) {
                                                e = ((ra9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = psbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = psbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = psbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = psbVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = psbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = psbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = psbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case lq7.S /* 30 */:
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
                                            i = psbVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != psbVar5.g || e == b6) {
                                if (e != b6) {
                                    if (psbVar5.m) {
                                        S(view, psbVar5, b6);
                                    } else {
                                        tsb tsbVar = psbVar5.o;
                                        if (tsbVar != null) {
                                            tsbVar.a(b6, view);
                                        }
                                    }
                                }
                                psbVar5.g = b6;
                            }
                        } else {
                            ssb ssbVar = psbVar5.n;
                            if (ssbVar != null) {
                                e = ssbVar.e(view);
                                if (e != psbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                psbVar5.g = b6;
                            } else {
                                i = psbVar5.g;
                                e = ~i;
                                if (e != psbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                psbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, trb trbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, trbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        usb L = L(z, 0, null);
        try {
            List j = hl.j();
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

    public static void c(fa5 fa5Var, int i) {
        l(fa5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        usb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, trb trbVar) {
        l(aVar, 5, i, trbVar);
    }

    public static rsb e(int i) {
        return new rsb(i, -1, 0.0f, 5);
    }

    public static void f(psb psbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(psbVar.a));
        int i = psbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static rsb g(int i, int i2) {
        return new rsb(i, -1, i2, 1);
    }

    public static void h(int i, trb trbVar, View view) {
        int P = P(i, -1, 0, 0.0f, trbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, trbVar, P, null);
    }

    public static void i(View view, rsb rsbVar, trb trbVar) {
        int i = rsbVar.a;
        int i2 = rsbVar.b;
        byte b2 = rsbVar.c;
        float f = rsbVar.d;
        int P = P(i, i2, b2, f, trbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, trbVar, P, null);
    }

    public static void j(View view, Drawable drawable, rsb rsbVar, rsb rsbVar2, trb trbVar) {
        qsb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (rsbVar != null) {
                psb psbVar = new psb();
                o.e = psbVar;
                psbVar.c(rsbVar.a, rsbVar.b, rsbVar.c, rsbVar.d, trbVar);
                psbVar.g = t(drawable);
            }
            if (rsbVar2 != null) {
                psb psbVar2 = new psb();
                o.f = psbVar2;
                psbVar2.c(rsbVar2.a, rsbVar2.b, rsbVar2.c, rsbVar2.d, trbVar);
                psbVar2.g = psbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, trb trbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, trbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        qsb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        psb psbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            psb psbVar2 = (psb) o.b.get(size);
            Drawable drawable2 = (Drawable) psbVar2.j.get();
            if (drawable2 == drawable) {
                psbVar = psbVar2;
            } else if (drawable2 == null || (!psbVar2.k && drawable2.getColorFilter() != psbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (psbVar == null) {
            psbVar = new psb();
            psbVar.j = new WeakReference(drawable);
            o.b.add(psbVar);
        }
        psb psbVar3 = psbVar;
        psbVar3.c(i, i2, i3, f, trbVar);
        psbVar3.g = P;
        psbVar3.i = porterDuffColorFilter;
        psbVar3.h = mode;
        psbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, trb trbVar) {
        psb T = T(view, i, i2, trbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, trb trbVar) {
        int P = P(i, i2, i3, f, trbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof xpa) {
            ((xpa) view).setTextColor(P);
        } else {
            ((in) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, trbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, trb trbVar) {
        int P = P(i2, i3, i4, f, trbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, trbVar, P, null);
    }

    public static qsb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof qsb) {
            return (qsb) tag;
        }
        if (!z) {
            return null;
        }
        qsb qsbVar = new qsb();
        view.setTag(R.id.theme_bind, qsbVar);
        return qsbVar;
    }

    public static rsb p(int i, int i2) {
        return new rsb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        usb L = L(true, 1, hashSet);
        try {
            List j = hl.j();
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

    public static void s(ImageView imageView, int i, trb trbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, trbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, trbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, trb trbVar) {
        l(editTextBoldCursor, 30, i, trbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static psb w(int i, View view) {
        qsb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((psb) o.c.get(i2)).l == i) {
                return (psb) o.c.get(i2);
            }
        }
        psb psbVar = new psb();
        psbVar.l = i;
        o.c.add(psbVar);
        return psbVar;
    }

    public static void x(View view, Drawable drawable, int i, trb trbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, trbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, trb trbVar) {
        l(editTextBoldCursor, 36, i, trbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, trb trbVar) {
        l(editTextBoldCursor, 35, i, trbVar);
    }
}
