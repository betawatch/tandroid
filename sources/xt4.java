// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xt4 implements LayoutInflater.Factory2 {
    public final hu4 a;

    public xt4(hu4 hu4Var) {
        this.a = hu4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        uu4 g;
        boolean equals = it4.class.getName().equals(str);
        hu4 hu4Var = this.a;
        if (equals) {
            return new it4(context, attributeSet, hu4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uc9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = et4.class.isAssignableFrom(bu4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    et4 C = resourceId != -1 ? hu4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = hu4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = hu4Var.C(id);
                    }
                    if (C == null) {
                        bu4 H = hu4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = hu4Var;
                        gt4 gt4Var = hu4Var.w;
                        C.L = gt4Var;
                        Context context2 = gt4Var.b;
                        C.V = true;
                        if ((gt4Var == null ? null : gt4Var.a) != null) {
                            C.V = true;
                        }
                        g = hu4Var.a(C);
                        if (hu4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = hu4Var;
                        gt4 gt4Var2 = hu4Var.w;
                        C.L = gt4Var2;
                        Context context3 = gt4Var2.b;
                        C.V = true;
                        if ((gt4Var2 == null ? null : gt4Var2.a) != null) {
                            C.V = true;
                        }
                        g = hu4Var.g(C);
                        if (hu4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    vu4 vu4Var = wu4.a;
                    wu4.b(new mu4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    wu4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    cub.b(ho4.x("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
