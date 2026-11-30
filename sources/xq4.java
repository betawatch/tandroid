// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xq4 implements LayoutInflater.Factory2 {
    public final hr4 a;

    public xq4(hr4 hr4Var) {
        this.a = hr4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        ur4 g;
        boolean equals = iq4.class.getName().equals(str);
        hr4 hr4Var = this.a;
        if (equals) {
            return new iq4(context, attributeSet, hr4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c49.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = eq4.class.isAssignableFrom(br4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    eq4 C = resourceId != -1 ? hr4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = hr4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = hr4Var.C(id);
                    }
                    if (C == null) {
                        br4 H = hr4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = hr4Var;
                        gq4 gq4Var = hr4Var.w;
                        C.L = gq4Var;
                        Context context2 = gq4Var.b;
                        C.V = true;
                        if ((gq4Var == null ? null : gq4Var.a) != null) {
                            C.V = true;
                        }
                        g = hr4Var.a(C);
                        if (hr4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = hr4Var;
                        gq4 gq4Var2 = hr4Var.w;
                        C.L = gq4Var2;
                        Context context3 = gq4Var2.b;
                        C.V = true;
                        if ((gq4Var2 == null ? null : gq4Var2.a) != null) {
                            C.V = true;
                        }
                        g = hr4Var.g(C);
                        if (hr4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    vr4 vr4Var = wr4.a;
                    wr4.b(new mr4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    wr4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    wtb.i(me4.y("Fragment ", attributeValue, " did not create a view."));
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
