// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xt4 implements LayoutInflater.Factory2 {
    public final iu4 a;

    public xt4(iu4 iu4Var) {
        this.a = iu4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        vu4 g;
        boolean equals = it4.class.getName().equals(str);
        iu4 iu4Var = this.a;
        if (equals) {
            return new it4(context, attributeSet, iu4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xa9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = et4.class.isAssignableFrom(cu4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    et4 C = resourceId != -1 ? iu4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = iu4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = iu4Var.C(id);
                    }
                    if (C == null) {
                        cu4 H = iu4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = iu4Var;
                        gt4 gt4Var = iu4Var.w;
                        C.L = gt4Var;
                        Context context2 = gt4Var.b;
                        C.V = true;
                        if ((gt4Var == null ? null : gt4Var.a) != null) {
                            C.V = true;
                        }
                        g = iu4Var.a(C);
                        if (iu4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = iu4Var;
                        gt4 gt4Var2 = iu4Var.w;
                        C.L = gt4Var2;
                        Context context3 = gt4Var2.b;
                        C.V = true;
                        if ((gt4Var2 == null ? null : gt4Var2.a) != null) {
                            C.V = true;
                        }
                        g = iu4Var.g(C);
                        if (iu4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    wu4 wu4Var = xu4.a;
                    xu4.b(new nu4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    xu4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    trb.b(jo4.x("Fragment ", attributeValue, " did not create a view."));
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
