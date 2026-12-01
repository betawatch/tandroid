// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zr4 implements LayoutInflater.Factory2 {
    public final js4 a;

    public zr4(js4 js4Var) {
        this.a = js4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        ws4 g;
        boolean equals = kr4.class.getName().equals(str);
        js4 js4Var = this.a;
        if (equals) {
            return new kr4(context, attributeSet, js4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k69.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = gr4.class.isAssignableFrom(ds4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    gr4 C = resourceId != -1 ? js4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = js4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = js4Var.C(id);
                    }
                    if (C == null) {
                        ds4 H = js4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = js4Var;
                        ir4 ir4Var = js4Var.w;
                        C.L = ir4Var;
                        Context context2 = ir4Var.b;
                        C.V = true;
                        if ((ir4Var == null ? null : ir4Var.a) != null) {
                            C.V = true;
                        }
                        g = js4Var.a(C);
                        if (js4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = js4Var;
                        ir4 ir4Var2 = js4Var.w;
                        C.L = ir4Var2;
                        Context context3 = ir4Var2.b;
                        C.V = true;
                        if ((ir4Var2 == null ? null : ir4Var2.a) != null) {
                            C.V = true;
                        }
                        g = js4Var.g(C);
                        if (js4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    xs4 xs4Var = ys4.a;
                    ys4.b(new os4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    ys4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    qmb.g(sw6.o("Fragment ", attributeValue, " did not create a view."));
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
