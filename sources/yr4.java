// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class yr4 implements LayoutInflater.Factory2 {
    public final is4 a;

    public yr4(is4 is4Var) {
        this.a = is4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        vs4 g;
        boolean equals = jr4.class.getName().equals(str);
        is4 is4Var = this.a;
        if (equals) {
            return new jr4(context, attributeSet, is4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m69.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = fr4.class.isAssignableFrom(cs4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    fr4 C = resourceId != -1 ? is4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = is4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = is4Var.C(id);
                    }
                    if (C == null) {
                        cs4 H = is4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = is4Var;
                        hr4 hr4Var = is4Var.w;
                        C.L = hr4Var;
                        Context context2 = hr4Var.b;
                        C.V = true;
                        if ((hr4Var == null ? null : hr4Var.a) != null) {
                            C.V = true;
                        }
                        g = is4Var.a(C);
                        if (is4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = is4Var;
                        hr4 hr4Var2 = is4Var.w;
                        C.L = hr4Var2;
                        Context context3 = hr4Var2.b;
                        C.V = true;
                        if ((hr4Var2 == null ? null : hr4Var2.a) != null) {
                            C.V = true;
                        }
                        g = is4Var.g(C);
                        if (is4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    ws4 ws4Var = xs4.a;
                    xs4.b(new ns4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    xs4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    rmb.g(rw6.o("Fragment ", attributeValue, " did not create a view."));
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
