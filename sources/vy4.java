// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vy4 implements LayoutInflater.Factory2 {
    public final fz4 a;

    public vy4(fz4 fz4Var) {
        this.a = fz4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        sz4 g;
        boolean equals = gy4.class.getName().equals(str);
        fz4 fz4Var = this.a;
        if (equals) {
            return new gy4(context, attributeSet, fz4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oi9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = cy4.class.isAssignableFrom(zy4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    cy4 C = resourceId != -1 ? fz4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = fz4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = fz4Var.C(id);
                    }
                    if (C == null) {
                        zy4 H = fz4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = fz4Var;
                        ey4 ey4Var = fz4Var.w;
                        C.O = ey4Var;
                        Context context2 = ey4Var.b;
                        C.Y = true;
                        if ((ey4Var == null ? null : ey4Var.a) != null) {
                            C.Y = true;
                        }
                        g = fz4Var.a(C);
                        if (fz4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = fz4Var;
                        ey4 ey4Var2 = fz4Var.w;
                        C.O = ey4Var2;
                        Context context3 = ey4Var2.b;
                        C.Y = true;
                        if ((ey4Var2 == null ? null : ey4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = fz4Var.g(C);
                        if (fz4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    tz4 tz4Var = uz4.a;
                    uz4.b(new kz4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    uz4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    qac.g(jz6.n("Fragment ", attributeValue, " did not create a view."));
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
