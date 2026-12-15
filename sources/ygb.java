// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class ygb extends rsc {
    public final wgb A0;
    public ArrayList B0;
    public df8 C0;
    public boolean D0;
    public boolean E0;
    public int F0;
    public int G0;
    public Runnable H0;
    public final ff8 I0;
    public int J0;
    public int K0;
    public float L0;
    public boolean M0;
    public final dua N0;
    public final smb O0;
    public int P0;
    public final ArrayList Q0;
    public float R0;
    public long x0;
    public ArrayList y0;
    public int z0;

    public ygb(int i, Context context, smb smbVar, s83 s83Var) {
        super(context);
        this.B0 = new ArrayList();
        byte b = 1;
        this.E0 = true;
        imb imbVar = (imb) this;
        this.N0 = new dua((Object) imbVar, (byte) 5);
        this.P0 = -1;
        this.Q0 = new ArrayList();
        this.z0 = i;
        this.I0 = new ff8(context);
        this.O0 = smbVar;
        wgb wgbVar = new wgb(imbVar, context, smbVar, s83Var);
        this.A0 = wgbVar;
        setAdapter(wgbVar);
        ppa ppaVar = new ppa(imbVar, (byte) 19);
        boolean z = this.n0 == null;
        this.n0 = ppaVar;
        setChildrenDrawingOrderEnabled(true);
        this.p0 = (byte) 1;
        this.o0 = (byte) 2;
        if (z) {
            s();
        }
        setOffscreenPageLimit(0);
        b(new rt8(imbVar, smbVar, b));
        setOverScrollMode(2);
    }

    public static boolean C(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                return false;
            }
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != arrayList2.get(i)) {
                    return false;
                }
            }
            return true;
        }
        if (arrayList2 == null) {
            return true;
        }
        return false;
    }

    public final void A() {
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= getChildCount()) {
                z = true;
                break;
            }
            xgb xgbVar = (xgb) getChildAt(i);
            if (xgbVar.d && !xgbVar.a.p1.a()) {
                break;
            } else {
                i++;
            }
        }
        this.O0.c(z);
    }

    public final void B() {
        if (this.P0 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && getCurrentItem() == this.P0) {
                    xgb xgbVar = (xgb) getChildAt(i);
                    if (!xgbVar.d) {
                        this.P0 = -1;
                        xgbVar.a(true);
                        ArrayList arrayList = this.y0;
                        hf8 hf8Var = xgbVar.a;
                        long j = xgbVar.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = xgbVar.c;
                            hf8Var.c1 = j;
                            hf8Var.a1 = arrayList2;
                            hf8Var.Y(0);
                        } else {
                            hf8Var.J0(0, j);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        if (r10 == null) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(int i, long j, ArrayList arrayList) {
        boolean z;
        wgb wgbVar;
        int size;
        smb smbVar;
        ArrayList arrayList2;
        int i2 = 0;
        if (this.x0 == j) {
            ArrayList arrayList3 = this.y0;
            if (arrayList3 != null) {
                if (arrayList != null && arrayList3.size() == arrayList.size()) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        if (!C((ArrayList) arrayList3.get(i3), (ArrayList) arrayList.get(i3))) {
                            break;
                        }
                    }
                    if (this.z0 == i) {
                        return;
                    }
                }
            }
        }
        if (this.x0 == j && this.z0 == i && (arrayList2 = this.y0) != null && arrayList != null && arrayList.size() > arrayList2.size()) {
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (C((ArrayList) arrayList2.get(i4), (ArrayList) arrayList.get(i4))) {
                }
            }
            z = true;
            this.x0 = j;
            this.y0 = arrayList;
            this.z0 = i;
            wgbVar = this.A0;
            if (!z && wgbVar != null) {
                wgbVar.g();
                this.D0 = true;
                return;
            }
            setAdapter(null);
            setAdapter(wgbVar);
            while (true) {
                size = arrayList.size();
                smbVar = this.O0;
                if (i2 < size || ((ArrayList) arrayList.get(i2)).contains(Integer.valueOf(smbVar.P0))) {
                    break;
                } else {
                    i2++;
                }
            }
            if (smbVar.R0) {
                i2 = (arrayList.size() - 1) - i2;
            }
            setCurrentItem(i2);
            this.D0 = true;
        }
        z = false;
        this.x0 = j;
        this.y0 = arrayList;
        this.z0 = i;
        wgbVar = this.A0;
        if (!z) {
        }
        setAdapter(null);
        setAdapter(wgbVar);
        while (true) {
            size = arrayList.size();
            smbVar = this.O0;
            if (i2 < size) {
                break;
            } else {
                break;
            }
            i2++;
        }
        if (smbVar.R0) {
        }
        setCurrentItem(i2);
        this.D0 = true;
    }

    public final boolean E(boolean z) {
        smb smbVar = this.O0;
        boolean z2 = false;
        if (z) {
            int currentItem = getCurrentItem();
            ArrayList arrayList = this.y0;
            if (arrayList == null) {
                arrayList = this.B0;
            }
            if (currentItem < arrayList.size() - 1) {
                int currentItem2 = getCurrentItem() + 1;
                if (smbVar.a && Build.VERSION.SDK_INT < 33) {
                    z2 = true;
                }
                x(currentItem2, !z2);
                return true;
            }
        }
        if (z || getCurrentItem() <= 0) {
            return false;
        }
        int currentItem3 = getCurrentItem() - 1;
        if (smbVar.a && Build.VERSION.SDK_INT < 33) {
            z2 = true;
        }
        x(currentItem3, !z2);
        return true;
    }

    public final void F() {
        for (int i = 0; i < getChildCount(); i++) {
            hf8 hf8Var = (hf8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            hf8Var.setActive(((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && !hf8Var.u3);
        }
    }

    public long getCurrentDialogId() {
        if (this.y0 != null) {
            return this.x0;
        }
        if (getCurrentItem() < this.B0.size()) {
            return ((Long) this.B0.get(getCurrentItem())).longValue();
        }
        return 0L;
    }

    public hf8 getCurrentPeerView() {
        for (int i = 0; i < getChildCount(); i++) {
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem()) {
                return (hf8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            }
        }
        return null;
    }

    public ArrayList<Long> getDialogIds() {
        return this.B0;
    }

    @Override // rsc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.E0 && !this.M0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return false;
    }

    @Override // rsc, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.D0) {
            this.D0 = false;
            hf8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                df8 df8Var = this.C0;
                jmb jmbVar = (jmb) df8Var;
                jmbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
            }
        }
        B();
        F();
    }

    @Override // rsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.E0 && !this.M0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.M0) {
            return motionEvent.getAction() == 0 || motionEvent.getAction() == 2;
        }
        return false;
    }

    public void setDelegate(df8 df8Var) {
        this.C0 = df8Var;
    }

    public void setHorizontalProgressToDismiss(float f) {
        if (Math.abs(f) > 1.0f || this.R0 == f) {
            return;
        }
        this.R0 = f;
        setCameraDistance(getWidth() * 15);
        setPivotX(f < 0.0f ? getWidth() : 0.0f);
        setPivotY(getHeight() * 0.5f);
        setRotationY(f * 90.0f);
    }

    public void setKeyboardHeight(int i) {
        if (this.F0 != i) {
            this.F0 = i;
            hf8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.requestLayout();
            }
        }
    }

    public void setPaused(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            ((hf8) ((FrameLayout) getChildAt(i)).getChildAt(0)).setPaused(z);
        }
    }
}
