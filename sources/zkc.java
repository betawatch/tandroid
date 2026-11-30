// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class zkc extends e {
    public final SparseArray a;
    public f36 b;
    public ykc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public zkc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    public final void X() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    float f2 = xkcVar.f;
                    float f3 = f * p;
                    xkcVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!xkcVar.d && p > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        xkcVar.d = true;
                    }
                    if (!xkcVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        xkcVar.e = true;
                    }
                    if (xkcVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (xkcVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        xkcVar.e = false;
                    }
                    boolean z5 = xkcVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        xkcVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        xkcVar.c = false;
                    }
                    if (xkcVar.d && ((f3 == 0.0f && !z) || p == 0.0f)) {
                        eVar.onPause();
                        xkcVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e Y(int i);

    public final void Z(int i) {
        SparseArray sparseArray = this.a;
        xkc xkcVar = (xkc) sparseArray.get(i);
        if (xkcVar != null) {
            e eVar = xkcVar.a;
            if (xkcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (xkcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e a0() {
        ykc ykcVar = this.c;
        if (ykcVar == null) {
            return null;
        }
        xkc xkcVar = (xkc) this.a.get(ykcVar.getCurrentPosition());
        if (xkcVar != null) {
            return xkcVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        ykc ykcVar = this.c;
        if (ykcVar != null) {
            this.d = ykcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (xkcVar.d) {
                    eVar.onPause();
                    xkcVar.d = false;
                }
                eVar.clearViews();
            }
        }
        super.clearViews();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        this.hasOwnBackground = true;
        kk6 kk6Var = (kk6) this;
        this.b = new f36((byte) 2, context, kk6Var);
        ykc ykcVar = new ykc(this, context);
        this.c = ykcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = kk6Var.w;
            this.d = r2;
            i2 = r2;
        }
        ykcVar.setPosition(i2);
        this.c.setAdapter(new bn0((byte) 10, context, this));
        this.b.addView(this.c, que.c(-1.0f, -1));
        f36 f36Var = this.b;
        this.fragmentView = f36Var;
        lvb lvbVar = new lvb(this, (byte) 14);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(f36Var, lvbVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        e a0 = a0();
        return (a0 == null || a0.fragmentView == null) ? super.isLightStatusBar() : a0.isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e a0 = a0();
            vna simpleActionBar = a0 != null ? a0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.a0 == null && (simpleActionBar.M || !simpleActionBar.L))) {
                if (a0 == null || a0.onBackPressed(z)) {
                    return super.onBackPressed(z);
                }
            } else if (z) {
                simpleActionBar.E();
                return false;
            }
        } else if (z) {
            closeSheet();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        this.e = 0.0f;
        this.h = false;
        X();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        X();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            boolean z = xkcVar.b;
            e eVar = xkcVar.a;
            if (z) {
                eVar.onFragmentDestroy();
                eVar.setParentLayout(null);
            }
        }
        sparseArray.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onPause() {
        super.onPause();
        this.f = false;
        X();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e a0 = a0();
        if (a0 != null) {
            a0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        X();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        if (!z) {
            f = 1.0f - f;
        }
        this.e = f;
        X();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        super.setTitleOverlayText(str, i, runnable);
        this.n = str;
        this.r = i;
        this.s = runnable;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i2);
            if (xkcVar != null) {
                xkcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
