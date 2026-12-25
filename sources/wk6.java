// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class wk6 implements i2b {
    public static final Method T;
    public static final Method U;
    public static final Method V;
    public u93 H;
    public View I;
    public AdapterView.OnItemClickListener J;
    public final Handler O;
    public Rect Q;
    public boolean R;
    public final or S;
    public final Context a;
    public ListAdapter b;
    public py3 c;
    public int f;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int d = -2;
    public int e = -2;
    public final short n = 1002;
    public int x = 0;
    public final int y = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public final uk6 K = new uk6(this, 1);
    public final j84 L = new j84(this, 3);
    public final vk6 M = new vk6(this);
    public final uk6 N = new uk6(this, 0);
    public final Rect P = new Rect();

    static {
        int i = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i <= 28) {
            try {
                T = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                V = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                U = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public wk6(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.a = context;
        this.O = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qi9.o, i, 0);
        this.f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.r = true;
        }
        obtainStyledAttributes.recycle();
        or orVar = new or(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, qi9.s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            orVar.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        orVar.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : fee.a(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.S = orVar;
        orVar.setInputMethodMode(1);
    }

    @Override // i2b
    public final boolean a() {
        return this.S.isShowing();
    }

    public final int b() {
        return this.f;
    }

    public final void c(int i) {
        this.f = i;
    }

    @Override // i2b
    public final py3 d() {
        return this.c;
    }

    @Override // i2b
    public final void dismiss() {
        or orVar = this.S;
        orVar.dismiss();
        orVar.setContentView(null);
        this.c = null;
        this.O.removeCallbacks(this.K);
    }

    public final Drawable f() {
        return this.S.getBackground();
    }

    @Override // i2b
    public final void g() {
        int i;
        int a;
        int paddingBottom;
        py3 py3Var;
        py3 py3Var2 = this.c;
        Context context = this.a;
        or orVar = this.S;
        if (py3Var2 == null) {
            py3 p = p(context, !this.R);
            this.c = p;
            p.setAdapter(this.b);
            this.c.setOnItemClickListener(this.J);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new rk6(this, (byte) 0));
            this.c.setOnScrollListener(this.M);
            orVar.setContentView(this.c);
        }
        Drawable background = orVar.getBackground();
        Rect rect = this.P;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.r) {
                this.h = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        boolean z = orVar.getInputMethodMode() == 2;
        View view = this.I;
        int i3 = this.h;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = U;
            if (method != null) {
                try {
                    a = ((Integer) method.invoke(orVar, view, Integer.valueOf(i3), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            a = orVar.getMaxAvailableHeight(view, i3);
        } else {
            a = sk6.a(orVar, view, i3, z);
        }
        int i4 = this.d;
        if (i4 == -1) {
            paddingBottom = a + i;
        } else {
            int i5 = this.e;
            int a2 = this.c.a(i5 != -2 ? i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), TLObject.FLAG_30) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), TLObject.FLAG_31), a);
            paddingBottom = a2 + (a2 > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i : 0);
        }
        boolean z2 = orVar.getInputMethodMode() == 2;
        orVar.setWindowLayoutType(this.n);
        if (orVar.isShowing()) {
            View view2 = this.I;
            WeakHashMap weakHashMap = b3d.a;
            if (view2.isAttachedToWindow()) {
                int i6 = this.e;
                if (i6 == -1) {
                    i6 = -1;
                } else if (i6 == -2) {
                    i6 = this.I.getWidth();
                }
                if (i4 == -1) {
                    i4 = z2 ? paddingBottom : -1;
                    int i7 = this.e;
                    if (z2) {
                        orVar.setWidth(i7 == -1 ? -1 : 0);
                        orVar.setHeight(0);
                    } else {
                        orVar.setWidth(i7 == -1 ? -1 : 0);
                        orVar.setHeight(-1);
                    }
                } else if (i4 == -2) {
                    i4 = paddingBottom;
                }
                orVar.setOutsideTouchable(true);
                View view3 = this.I;
                int i8 = i6;
                int i9 = this.f;
                int i10 = this.h;
                int i11 = i8 < 0 ? -1 : i8;
                if (i4 < 0) {
                    i4 = -1;
                }
                orVar.update(view3, i9, i10, i11, i4);
                return;
            }
            return;
        }
        int i12 = this.e;
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = this.I.getWidth();
        }
        if (i4 == -1) {
            i4 = -1;
        } else if (i4 == -2) {
            i4 = paddingBottom;
        }
        orVar.setWidth(i12);
        orVar.setHeight(i4);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = T;
            if (method2 != null) {
                try {
                    method2.invoke(orVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            tk6.b(orVar, true);
        }
        orVar.setOutsideTouchable(true);
        orVar.setTouchInterceptor(this.L);
        if (this.w) {
            orVar.setOverlapAnchor(this.s);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = V;
            if (method3 != null) {
                try {
                    method3.invoke(orVar, this.Q);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            tk6.a(orVar, this.Q);
        }
        orVar.showAsDropDown(this.I, this.f, this.h, this.x);
        this.c.setSelection(-1);
        if ((!this.R || this.c.isInTouchMode()) && (py3Var = this.c) != null) {
            py3Var.setListSelectionHidden(true);
            py3Var.requestLayout();
        }
        if (this.R) {
            return;
        }
        this.O.post(this.N);
    }

    public final void j(Drawable drawable) {
        this.S.setBackgroundDrawable(drawable);
    }

    public final void k(int i) {
        this.h = i;
        this.r = true;
    }

    public final int n() {
        if (this.r) {
            return this.h;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        u93 u93Var = this.H;
        if (u93Var == null) {
            this.H = new u93(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(u93Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.H);
        }
        py3 py3Var = this.c;
        if (py3Var != null) {
            py3Var.setAdapter(this.b);
        }
    }

    public py3 p(Context context, boolean z) {
        return new py3(context, z);
    }

    public final void q(int i) {
        Drawable background = this.S.getBackground();
        if (background == null) {
            this.e = i;
            return;
        }
        Rect rect = this.P;
        background.getPadding(rect);
        this.e = rect.left + rect.right + i;
    }
}
