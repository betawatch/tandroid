// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v53 extends ViewGroup {
    public final t53 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final s53 h;
    public boolean n;
    public final s53 r;
    public int s;
    public int w;

    public v53(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        this.h = new s53(this, (byte) 0);
        byte b = 1;
        this.r = new s53(this, (byte) 1);
        int i2 = 0;
        while (i2 < 11) {
            if (i2 != 9) {
                switch (i2) {
                    case 1:
                        str = "ABC";
                        break;
                    case 2:
                        str = "DEF";
                        break;
                    case 3:
                        str = "GHI";
                        break;
                    case 4:
                        str = "JKL";
                        break;
                    case 5:
                        str = "MNO";
                        break;
                    case 6:
                        str = "PQRS";
                        break;
                    case 7:
                        str = "TUV";
                        break;
                    case 8:
                        str = "WXYZ";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "+";
                        break;
                }
                String valueOf = String.valueOf(i2 != 10 ? i2 + 1 : 0);
                this.c[i2] = new u53(context, valueOf, str);
                this.c[i2].setOnClickListener(new ub1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        t53 t53Var = new t53(this, context, new bj4(context, new l22(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)));
        this.a = t53Var;
        t53Var.setImageResource(R.drawable.msg_clear_input);
        vsb.s(t53Var, xrb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = hl.M(11.0f);
        t53Var.setPadding(M, M, M, M);
        t53Var.setOnClickListener(new x00(b));
        this.c[11] = t53Var;
        addView(t53Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                c3f.b(view, 0.02f, 1.2f);
                a(i, view);
            }
            i++;
        }
    }

    public static void a(int i, View view) {
        boolean z = i < 3;
        int i2 = i % 3;
        boolean z2 = i2 == 0;
        boolean z3 = i2 == 2;
        boolean z4 = i > 8;
        int i3 = xrb.i6;
        int w0 = xrb.w0(null, i3, false);
        int o = fn2.o(xrb.w0(null, i3, false), 30);
        float f = 12.0f;
        int M = hl.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = hl.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = hl.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        hf0 i0 = xrb.i0(M, M2, M3, hl.M(f), w0, o, o);
        rsb M4 = vsb.M(i3);
        rsb g = vsb.g(i3, 30);
        view.setBackground(i0);
        vsb.j(view, i0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int D = tn8.D(32.0f, getWidth(), 3);
        int D2 = tn8.D(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = hl.M(6.0f) + D;
            int M2 = hl.M(10.0f) + (M * (i5 % 3));
            int M3 = hl.M(6.0f) + D2;
            int M4 = hl.M(10.0f) + (M3 * (i5 / 3));
            View view = viewArr[i5];
            if (view != null) {
                view.layout(M2, M4, M2 + D, M4 + D2);
            }
            i5++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int D = tn8.D(32.0f, getWidth(), 3);
        int D2 = tn8.D(42.0f, getHeight(), 4);
        for (View view : this.c) {
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(D, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(D2, TLObject.FLAG_30));
            }
        }
    }

    public void setDispatchBackWhenEmpty(boolean z) {
        this.e = z;
    }

    public void setEditText(EditText editText) {
        this.b = editText;
        this.e = false;
    }

    public void setViewToFindFocus(View view) {
        this.d = view;
    }
}
