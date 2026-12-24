// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xy4 implements LayoutInflater.Factory2 {
    public final hz4 a;

    public xy4(hz4 hz4Var) {
        this.a = hz4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        uz4 g;
        boolean equals = iy4.class.getName().equals(str);
        hz4 hz4Var = this.a;
        if (equals) {
            return new iy4(context, attributeSet, hz4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oj9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = ey4.class.isAssignableFrom(bz4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    ey4 C = resourceId != -1 ? hz4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = hz4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = hz4Var.C(id);
                    }
                    if (C == null) {
                        bz4 H = hz4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = hz4Var;
                        gy4 gy4Var = hz4Var.w;
                        C.O = gy4Var;
                        Context context2 = gy4Var.b;
                        C.Y = true;
                        if ((gy4Var == null ? null : gy4Var.a) != null) {
                            C.Y = true;
                        }
                        g = hz4Var.a(C);
                        if (hz4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = hz4Var;
                        gy4 gy4Var2 = hz4Var.w;
                        C.O = gy4Var2;
                        Context context3 = gy4Var2.b;
                        C.Y = true;
                        if ((gy4Var2 == null ? null : gy4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = hz4Var.g(C);
                        if (hz4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    vz4 vz4Var = wz4.a;
                    wz4.b(new mz4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    wz4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    w5c.h(yz6.m("Fragment ", attributeValue, " did not create a view."));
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
