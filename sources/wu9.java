// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wu9 extends xn9 implements zxb, iwb {
    public boolean E;
    public uq9 F;
    public jtb G;
    public boolean H;
    public final LinkedHashSet I;
    public tu9 J;
    public final k92 K;
    public final cyb n;
    public final bp9 r;
    public final qr9 s;
    public final yu9 w;
    public final vu9 x;
    public final ArrayList y;

    public wu9(Context context, cyb cybVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new k92(this, (byte) 4);
        this.n = cybVar;
        setClipChildren(false);
        setClipToPadding(false);
        bp9 bp9Var = new bp9(context, cybVar);
        this.r = bp9Var;
        bp9Var.setAllowNewlines(false);
        bp9Var.setInputType(147457);
        bp9Var.setGravity(49);
        bp9Var.setTextSize(1, Math.max(8, joa.S0 - 2));
        bp9Var.setIncludeFontPadding(false);
        bp9Var.setMinHeight(0);
        bp9Var.setBackground(null);
        bp9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), 0);
        bp9Var.setHint(ki6.M0(2131753974, null));
        bp9Var.setCenterEmptyHint(true);
        bp9Var.setListener(new nx8((Object) this, (byte) 11));
        bp9Var.setDelegate(new wn9(this, (byte) 8));
        addView(bp9Var);
        qr9 qr9Var = new qr9(this, context, (byte) 1);
        this.s = qr9Var;
        qr9Var.setClipChildren(false);
        qr9Var.setClipToPadding(false);
        qr9Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(qr9Var, l3f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        yu9 yu9Var = new yu9(context, cybVar);
        this.w = yu9Var;
        vu9 vu9Var = new vu9(this, context);
        this.x = vu9Var;
        vu9Var.addView(yu9Var);
        qr9Var.addView(vu9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            yu9 yu9Var = this.w;
            if (i >= yu9Var.getChildCount()) {
                return;
            }
            View childAt = yu9Var.getChildAt(i);
            if (childAt instanceof zu9) {
                zu9 zu9Var = (zu9) childAt;
                bp9 bp9Var = zu9Var.a;
                bp9Var.setListener(new qu9(this, zu9Var));
                bp9Var.setDelegate(new se8((Object) this, (Object) zu9Var, (byte) 26));
            }
            i++;
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            uq9 uq9Var = this.F;
            jwb textSelectionHelper = uq9Var != null ? uq9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    twb twbVar = (twb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(twbVar.getX(), twbVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // xn9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        jtb jtbVar = this.G;
        if (jtbVar == null || i <= 0 || i - 1 >= jtbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public yu9 getGrid() {
        return this.w;
    }

    public jtb getModel() {
        return this.G;
    }

    public wl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public bp9 getTitleEditText() {
        return this.r;
    }

    public final void h(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.G.a((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, jtb.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            jtb jtbVar = this.G;
            if (jtbVar.b == 0 || (i2 = jtbVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = jtbVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(jtb.f());
                    pageblocktable.rows.add(pagetablerow);
                } else {
                    ArrayList<TL_iv.pageTableRow> arrayList2 = pageblocktable.rows;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_iv.pageTableRow pagetablerow2 = arrayList2.get(i5);
                        i5++;
                        TL_iv.pageTableRow pagetablerow3 = pagetablerow2;
                        ArrayList<TL_iv.pageTableCell> arrayList3 = pagetablerow3.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            pagetablerow3.cells = arrayList3;
                        }
                        arrayList3.add(jtb.f());
                    }
                }
                jtbVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[jtbVar.b];
                ArrayList arrayList4 = jtbVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = jtbVar.b(pagetablecell2);
                    int a = jtbVar.a(pagetablecell2);
                    int o = jtb.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < jtbVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = jtbVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(jtb.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                jtbVar.j(identityHashMap, i3);
                jtbVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, qwb
    public final void invalidate() {
        super.invalidate();
        yu9 yu9Var = this.w;
        if (yu9Var != null) {
            yu9Var.invalidate();
        }
    }

    @Override // iwb
    public final void j(ArrayList arrayList) {
        bp9 bp9Var;
        Layout layout;
        if (this.G != null) {
            bp9 bp9Var2 = this.r;
            Layout layout2 = bp9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new ru9(this, layout2, bp9Var2.getPaddingLeft() + bp9Var2.getLeft(), bp9Var2.getPaddingTop() + bp9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                yu9 yu9Var = this.w;
                zu9 m = yu9Var.m(pagetablecell);
                if (m != null && (layout = (bp9Var = m.a).getLayout()) != null) {
                    qr9 qr9Var = this.s;
                    int left = qr9Var.getLeft();
                    vu9 vu9Var = this.x;
                    arrayList.add(new su9(layout, bp9Var.getPaddingLeft() + bp9Var.getLeft() + m.getLeft() + ((yu9Var.getLeft() + (vu9Var.getLeft() + left)) - qr9Var.getScrollX()), bp9Var.getPaddingTop() + bp9Var.getTop() + m.getTop() + yu9Var.getTop() + vu9Var.getTop() + qr9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final void k(boolean z) {
        int i;
        int i2;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.G.b((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, jtb.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            jtb jtbVar = this.G;
            int i3 = jtbVar.b;
            if (i3 == 0 || jtbVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(jtbVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(jtb.f());
                }
                jtbVar.a.rows.add(pagetablerow);
                jtbVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[jtbVar.c];
                ArrayList arrayList = jtbVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = jtbVar.b(pagetablecell2);
                    int a = jtbVar.a(pagetablecell2);
                    int o = jtb.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < jtbVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < jtbVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(jtb.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                jtbVar.j(identityHashMap, jtbVar.b + i10);
                jtbVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        jtb jtbVar = this.G;
        if (jtbVar != null && (indexOf = jtbVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final bp9 n(int i) {
        zu9 m;
        if (i == 0) {
            return this.r;
        }
        TL_iv.pageTableCell g = g(i);
        if (g == null || (m = this.w.m(g)) == null) {
            return null;
        }
        return m.a;
    }

    public final TL_iv.pageTableCell o(int i, int i2) {
        if (this.G == null) {
            return null;
        }
        qr9 qr9Var = this.s;
        int left = i - qr9Var.getLeft();
        vu9 vu9Var = this.x;
        int left2 = left - vu9Var.getLeft();
        yu9 yu9Var = this.w;
        int scrollX = qr9Var.getScrollX() + (left2 - yu9Var.getLeft());
        int top = ((i2 - qr9Var.getTop()) - vu9Var.getTop()) - yu9Var.getTop();
        for (int i3 = 0; i3 < yu9Var.getChildCount(); i3++) {
            View childAt = yu9Var.getChildAt(i3);
            if (childAt instanceof zu9) {
                zu9 zu9Var = (zu9) childAt;
                if (scrollX >= zu9Var.getLeft() && scrollX < zu9Var.getRight() && top >= zu9Var.getTop() && top < zu9Var.getBottom()) {
                    return zu9Var.b;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.K);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.K);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = this.c;
        int d = g9f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        bp9 bp9Var = this.r;
        int measuredHeight = bp9Var.getMeasuredHeight();
        wl0 wl0Var = this.a;
        int i8 = 0;
        if (wl0Var != null && (i5 = wl0Var.l) > 0) {
            i8 = bm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        bp9Var.layout(bm.M(16.0f) + d, i8, o40.d(16.0f, i9, bm.M(16.0f) + d), i10);
        int M = bm.M(9.0f) + i10;
        qr9 qr9Var = this.s;
        qr9Var.layout(d, M, i9, qr9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - g9f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (bm.M(16.0f) << 1)), TLObject.FLAG_30);
        bp9 bp9Var = this.r;
        bp9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = bp9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        qr9 qr9Var = this.s;
        qr9Var.measure(makeMeasureSpec2, 0);
        wl0 wl0Var = this.a;
        int M = (wl0Var == null || (i4 = wl0Var.l) <= 0) ? 0 : bm.M(((i4 - 1) << 4) + 10);
        wl0 wl0Var2 = this.a;
        if (wl0Var2 != null && (i3 = wl0Var2.m) > 0) {
            i5 = bm.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, qr9Var.getMeasuredHeight() + bm.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        qr9 qr9Var = this.s;
        int left = i - qr9Var.getLeft();
        vu9 vu9Var = this.x;
        int left2 = left - vu9Var.getLeft();
        yu9 yu9Var = this.w;
        int scrollX = qr9Var.getScrollX() + (left2 - yu9Var.getLeft());
        int top = ((i2 - qr9Var.getTop()) - vu9Var.getTop()) - yu9Var.getTop();
        jtb jtbVar = yu9Var.a;
        if (jtbVar == null || top < (i3 = yu9Var.f[jtbVar.b])) {
            return -1;
        }
        if (top >= bm.M(4.0f) + bm.M(16.0f) + i3) {
            return -1;
        }
        if (yu9Var.u()) {
            int j = yu9Var.j();
            int q = yu9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = yu9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = yu9Var.a();
        if (a2 == null || (a = yu9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = yu9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, yu9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final zu9 q(bp9 bp9Var) {
        for (ViewParent parent = bp9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof zu9) {
                return (zu9) parent;
            }
            if (parent == this) {
                return null;
            }
        }
        return null;
    }

    public final int r(int i, int i2) {
        int b;
        if (this.G == null) {
            return -1;
        }
        qr9 qr9Var = this.s;
        int left = i - qr9Var.getLeft();
        vu9 vu9Var = this.x;
        int left2 = left - vu9Var.getLeft();
        yu9 yu9Var = this.w;
        int scrollX = qr9Var.getScrollX() + (left2 - yu9Var.getLeft());
        int top = ((i2 - qr9Var.getTop()) - vu9Var.getTop()) - yu9Var.getTop();
        if (yu9Var.a == null || scrollX < (yu9Var.e[0] - bm.M(16.0f)) - bm.M(4.0f) || scrollX >= yu9Var.e[0]) {
            return -1;
        }
        if (yu9Var.v()) {
            int k = yu9Var.k();
            int r = yu9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = yu9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = yu9Var.a();
        if (a == null || (b = yu9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = yu9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, yu9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        jtb jtbVar = this.G;
        if (jtbVar == null || (i3 = jtbVar.b) == 0 || jtbVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new gk9(this, pagetablecell, (byte) 20));
        }
    }

    public void setCellSelectionListener(tu9 tu9Var) {
        this.J = tu9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            yu9 yu9Var = this.w;
            if (i >= yu9Var.getChildCount()) {
                return;
            }
            View childAt = yu9Var.getChildAt(i);
            if (childAt instanceof zu9) {
                ((zu9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        jtb jtbVar = this.G;
        if (jtbVar == null || jtbVar.g.isEmpty()) {
            return false;
        }
        zu9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        bp9 bp9Var = m.a;
        bp9Var.P();
        bp9Var.setSelection(0);
        return true;
    }

    public final boolean u(zu9 zu9Var, boolean z) {
        int indexOf;
        jtb jtbVar = this.G;
        if (jtbVar == null || (indexOf = jtbVar.g.indexOf(zu9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        zu9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        bp9 bp9Var = m.a;
        bp9Var.P();
        bp9Var.setSelection(bp9Var.length());
        return true;
    }

    @Override // zxb
    public final void updateColors() {
        yu9 yu9Var;
        bp9 bp9Var = this.r;
        bp9Var.updateColors();
        int i = gyb.A6;
        cyb cybVar = this.n;
        int u0 = gyb.u0(i, cybVar);
        bp9Var.setTextColor(u0);
        bp9Var.setHintTextColor(gyb.p1(0.35f, u0));
        int i2 = 0;
        while (true) {
            yu9Var = this.w;
            if (i2 >= yu9Var.getChildCount()) {
                break;
            }
            View childAt = yu9Var.getChildAt(i2);
            if (childAt instanceof zu9) {
                ((zu9) childAt).a.updateColors();
            }
            i2++;
        }
        yu9Var.b();
        try {
            if (getBackground() instanceof tp9) {
                ((tp9) getBackground()).a(gyb.u0(gyb.X5, cybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void v() {
        z();
        tu9 tu9Var = this.J;
        if (tu9Var != null) {
            mr9 mr9Var = ((nq9) tu9Var).a;
            if (this == mr9Var.r4) {
                if (this.I.isEmpty()) {
                    mr9Var.P2();
                } else {
                    if (mr9Var.K3) {
                        return;
                    }
                    mr9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = lv9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        yu9 yu9Var = this.w;
        yu9Var.s();
        yu9Var.requestLayout();
        yu9Var.invalidate();
        A();
        uq9 uq9Var = this.F;
        if (uq9Var == null || this.a == null) {
            return;
        }
        uq9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        jtb jtbVar = this.G;
        if (jtbVar == null || pagetablecell == null) {
            return;
        }
        int b = jtbVar.b(pagetablecell);
        int a = this.G.a(pagetablecell);
        int b2 = this.G.b(pagetablecell2);
        int a2 = this.G.a(pagetablecell2);
        if (b < 0 || a < 0 || b2 < 0 || a2 < 0) {
            return;
        }
        int min = Math.min(b, b2);
        int min2 = Math.min(a, a2);
        int i2 = this.G.b - 1;
        int i3 = pagetablecell.rowspan;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = (b + i3) - 1;
        int i5 = pagetablecell2.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
        int i6 = this.G.c - 1;
        int i7 = pagetablecell.colspan;
        if (i7 == 0) {
            i7 = 1;
        }
        int i8 = (a + i7) - 1;
        int i9 = pagetablecell2.colspan;
        if (i9 == 0) {
            i9 = 1;
        }
        int min4 = Math.min(i6, Math.max(i8, (a2 + i9) - 1));
        while (true) {
            boolean z = false;
            i = min;
            while (min <= min3) {
                int i10 = min2;
                while (min2 <= min4) {
                    jtb jtbVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = jtbVar2.d[min][min2];
                    int i11 = jtbVar2.e[min][min2];
                    int i12 = jtbVar2.f[min][min2];
                    int min5 = Math.min(jtbVar2.b - 1, (jtb.o(pagetablecell3) + i11) - 1);
                    int i13 = this.G.c - 1;
                    int i14 = pagetablecell3.colspan;
                    if (i14 == 0) {
                        i14 = 1;
                    }
                    int min6 = Math.min(i13, (i14 + i12) - 1);
                    if (i11 < i) {
                        z = true;
                        i = i11;
                    }
                    if (i12 < i10) {
                        z = true;
                        i10 = i12;
                    }
                    if (min5 > min3) {
                        min3 = min5;
                        z = true;
                    }
                    if (min6 > min4) {
                        min4 = min6;
                        z = true;
                    }
                    min2++;
                }
                min++;
                min2 = i10;
            }
            if (!z) {
                break;
            } else {
                min = i;
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (i <= min3) {
            for (int i15 = min2; i15 <= min4; i15++) {
                linkedHashSet.add(this.G.d[i][i15]);
            }
            i++;
        }
        LinkedHashSet linkedHashSet2 = this.I;
        if (linkedHashSet2.equals(linkedHashSet)) {
            return;
        }
        linkedHashSet2.clear();
        linkedHashSet2.addAll(linkedHashSet);
        this.w.invalidate();
        v();
    }

    public final void z() {
        setTranslationZ((!this.I.isEmpty() || this.w.hasFocus()) ? bm.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
