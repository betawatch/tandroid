// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class we1 extends z97 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public ia7 Q;
    public ViewTreeObserver R;
    public aa7 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final gr r = new gr(this, 2);
    public final ge s = new ge(this, 5);
    public final kq6 w = new kq6(this, 13);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public we1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = cif.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // vta
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((ve1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // ja7
    public final boolean b(nob nobVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ve1 ve1Var = (ve1) obj;
            if (nobVar == ve1Var.b) {
                ve1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!nobVar.hasVisibleItems()) {
            return false;
        }
        l(nobVar);
        ia7 ia7Var = this.Q;
        if (ia7Var != null) {
            ia7Var.z0(nobVar);
        }
        return true;
    }

    @Override // ja7
    public final boolean c() {
        return false;
    }

    @Override // vta
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ve1[] ve1VarArr = (ve1[]) arrayList.toArray(new ve1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ve1 ve1Var = ve1VarArr[i];
                if (ve1Var.a.S.isShowing()) {
                    ve1Var.a.dismiss();
                }
            }
        }
    }

    @Override // ja7
    public final void e(p97 p97Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (p97Var == ((ve1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((ve1) arrayList.get(i2)).b.c(false);
            }
            ve1 ve1Var = (ve1) arrayList.remove(i);
            p97 p97Var2 = ve1Var.b;
            ha7 ha7Var = ve1Var.a;
            zq zqVar = ha7Var.S;
            p97Var2.r(this);
            if (this.T) {
                da7.b(zqVar, null);
                zqVar.setAnimationStyle(0);
            }
            ha7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((ve1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = cif.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((ve1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            ia7 ia7Var = this.Q;
            if (ia7Var != null) {
                ia7Var.e(p97Var, true);
            }
            ViewTreeObserver viewTreeObserver = this.R;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.R.removeGlobalOnLayoutListener(this.r);
                }
                this.R = null;
            }
            this.I.removeOnAttachStateChangeListener(this.s);
            this.S.onDismiss();
        }
    }

    @Override // vta
    public final lv3 f() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ve1) h50.g(1, arrayList)).a.c;
    }

    @Override // vta
    public final void g() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((p97) obj);
        }
        arrayList.clear();
        View view = this.H;
        this.I = view;
        if (view != null) {
            boolean z = this.R == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.R = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.r);
            }
            this.I.addOnAttachStateChangeListener(this.s);
        }
    }

    @Override // ja7
    public final void h(ia7 ia7Var) {
        this.Q = ia7Var;
    }

    @Override // ja7
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ve1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((m97) adapter).notifyDataSetChanged();
        }
    }

    @Override // z97
    public final void l(p97 p97Var) {
        p97Var.b(this, this.b);
        if (a()) {
            u(p97Var);
        } else {
            this.h.add(p97Var);
        }
    }

    @Override // z97
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = cif.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // z97
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ve1 ve1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ve1Var = null;
                break;
            }
            ve1Var = (ve1) arrayList.get(i);
            if (!ve1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (ve1Var != null) {
            ve1Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // z97
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = cif.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // z97
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // z97
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (aa7) onDismissListener;
    }

    @Override // z97
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // z97
    public final void t(int i) {
        this.L = true;
        this.N = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016a  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.LayoutInflater] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(p97 p97Var) {
        boolean z;
        boolean z2;
        View view;
        ve1 ve1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        m97 m97Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        m97 m97Var2 = new m97(p97Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            m97Var2.c = true;
        } else if (a()) {
            int size = p97Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = p97Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            m97Var2.c = z;
        }
        int m = z97.m(m97Var2, context, this.c);
        ha7 ha7Var = new ha7(context, null, this.d);
        ha7Var.W = this.w;
        ha7Var.J = this;
        zq zqVar = ha7Var.S;
        zqVar.setOnDismissListener(this);
        ha7Var.I = this.H;
        ha7Var.x = this.y;
        ha7Var.R = true;
        zqVar.setFocusable(true);
        zqVar.setInputMethodMode(2);
        ha7Var.p(m97Var2);
        ha7Var.r(m);
        ha7Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            ve1Var = (ve1) h50.g(1, arrayList);
            p97 p97Var2 = ve1Var.b;
            int size2 = p97Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = p97Var2.getItem(i6);
                if (menuItem.hasSubMenu() && p97Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                lv3 lv3Var = ve1Var.a.c;
                ListAdapter adapter = lv3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    m97Var = (m97) headerViewListAdapter.getWrappedAdapter();
                } else {
                    m97Var = (m97) adapter;
                    i4 = 0;
                }
                int count = m97Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == m97Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - lv3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= lv3Var.getChildCount()) ? null : lv3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            ve1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = ha7.X;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(zqVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                ea7.a(zqVar, z2);
            }
            da7.a(zqVar, null);
            lv3 lv3Var2 = ((ve1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            lv3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (lv3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        ha7Var.I = view;
                        i2 = 0;
                        i3 = 0;
                    } else {
                        int[] iArr2 = new int[2];
                        this.H.getLocationOnScreen(iArr2);
                        int[] iArr3 = new int[2];
                        view.getLocationOnScreen(iArr3);
                        if ((this.y & 7) == 5) {
                            iArr2[0] = this.H.getWidth() + iArr2[0];
                            iArr3[0] = view.getWidth() + iArr3[0];
                        }
                        int i8 = iArr3[0] - iArr2[0];
                        i2 = iArr3[1] - iArr2[1];
                        i3 = i8;
                    }
                    if ((this.y & 5) == 5) {
                        if (z3) {
                            width = i3 + view.getWidth();
                            ha7Var.f = width;
                            ha7Var.w = true;
                            ha7Var.s = true;
                            ha7Var.l(i2);
                        }
                        width = i3 - m;
                        ha7Var.f = width;
                        ha7Var.w = true;
                        ha7Var.s = true;
                        ha7Var.l(i2);
                    } else if (z3) {
                        width = i3 + m;
                        ha7Var.f = width;
                        ha7Var.w = true;
                        ha7Var.s = true;
                        ha7Var.l(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        ha7Var.f = width;
                        ha7Var.w = true;
                        ha7Var.s = true;
                        ha7Var.l(i2);
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.J = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.y & 5) == 5) {
                }
            } else {
                if (iArr[0] - m >= 0) {
                    i = 0;
                    if (i != 1) {
                    }
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                    }
                    if ((this.y & 5) == 5) {
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.J = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.y & 5) == 5) {
                }
            }
        } else {
            if (this.K) {
                ha7Var.f = this.M;
            }
            if (this.L) {
                ha7Var.l(this.N);
            }
            Rect rect2 = this.a;
            ha7Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ve1(ha7Var, p97Var, this.J));
        ha7Var.g();
        lv3 lv3Var3 = ha7Var.c;
        lv3Var3.setOnKeyListener(this);
        if (ve1Var == null && this.P && p97Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, lv3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(p97Var.m);
            lv3Var3.addHeaderView(frameLayout, null, false);
            ha7Var.g();
        }
    }
}
