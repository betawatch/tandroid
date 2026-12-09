// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class zqc extends e {
    public final SparseArray a;
    public i46 b;
    public yqc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public zqc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (xqcVar.g <= 0.0f && o > 0.0f && z) {
                        ((bp6) eVar).H();
                    }
                    xqcVar.g = o;
                    float f2 = xqcVar.f;
                    float f3 = f * o;
                    xqcVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!xqcVar.d && o > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        xqcVar.d = true;
                    }
                    if (!xqcVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        xqcVar.e = true;
                    }
                    if (xqcVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (xqcVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        xqcVar.e = false;
                    }
                    boolean z5 = xqcVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        xqcVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        xqcVar.c = false;
                    }
                    if (xqcVar.d && ((f3 == 0.0f && !z) || o == 0.0f)) {
                        eVar.onPause();
                        xqcVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e a0(int i);

    @Override // org.telegram.ui.ActionBar.e
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        xqc xqcVar = (xqc) sparseArray.get(i);
        if (xqcVar != null) {
            e eVar = xqcVar.a;
            if (xqcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (xqcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        yqc yqcVar = this.c;
        if (yqcVar == null) {
            return null;
        }
        xqc xqcVar = (xqc) this.a.get(yqcVar.getCurrentPosition());
        if (xqcVar != null) {
            return xqcVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        yqc yqcVar = this.c;
        if (yqcVar != null) {
            this.d = yqcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (xqcVar.d) {
                    eVar.onPause();
                    xqcVar.d = false;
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
        cp6 cp6Var = (cp6) this;
        this.b = new i46((byte) 3, context, cp6Var);
        yqc yqcVar = new yqc(this, context);
        this.c = yqcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = cp6Var.w;
            this.d = r2;
            i2 = r2;
        }
        yqcVar.setPosition(i2);
        this.c.setAdapter(new jo0((byte) 10, context, this));
        this.b.addView(this.c, k1f.c(-1.0f, -1));
        i46 i46Var = this.b;
        this.fragmentView = i46Var;
        j1c j1cVar = new j1c(this, (byte) 14);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(i46Var, j1cVar);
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        e c0 = c0();
        return (c0 == null || c0.fragmentView == null) ? super.isLightStatusBar() : c0.isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e c0 = c0();
            xta simpleActionBar = c0 != null ? c0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.f0 == null && (simpleActionBar.O || !simpleActionBar.N))) {
                if (c0 == null || c0.onBackPressed(z)) {
                    return super.onBackPressed(z);
                }
            } else if (z) {
                simpleActionBar.R();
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
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        Z();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            boolean z = xqcVar.b;
            e eVar = xqcVar.a;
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
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e c0 = c0();
        if (c0 != null) {
            c0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        mf4.g(e, true);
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
        Z();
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i2);
            if (xqcVar != null) {
                xqcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
