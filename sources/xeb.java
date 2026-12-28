// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class xeb extends dff {
    public long A0;
    public ArrayList B0;
    public int C0;
    public final veb D0;
    public ArrayList E0;
    public xe8 F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public int J0;
    public Runnable K0;
    public final ze8 L0;
    public int M0;
    public int N0;
    public float O0;
    public boolean P0;
    public final uaa Q0;
    public final qkb R0;
    public int S0;
    public final ArrayList T0;
    public float U0;

    public xeb(int i, Context context, qkb qkbVar, x73 x73Var) {
        super(context);
        this.E0 = new ArrayList();
        byte b = 1;
        this.H0 = true;
        gkb gkbVar = (gkb) this;
        this.Q0 = new uaa((Object) gkbVar, (byte) 9);
        this.S0 = -1;
        this.T0 = new ArrayList();
        this.C0 = i;
        this.L0 = new ze8(context);
        this.R0 = qkbVar;
        veb vebVar = new veb(gkbVar, context, qkbVar, x73Var);
        this.D0 = vebVar;
        setAdapter(vebVar);
        saa saaVar = new saa(gkbVar, (byte) 24);
        boolean z = this.q0 == null;
        this.q0 = saaVar;
        setChildrenDrawingOrderEnabled(true);
        this.s0 = (byte) 1;
        this.r0 = (byte) 2;
        if (z) {
            s();
        }
        setOffscreenPageLimit(0);
        b(new it8(gkbVar, qkbVar, b));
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
            web webVar = (web) getChildAt(i);
            if (webVar.d && !webVar.a.s1.a()) {
                break;
            } else {
                i++;
            }
        }
        this.R0.c(z);
    }

    public final void B() {
        if (this.S0 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && getCurrentItem() == this.S0) {
                    web webVar = (web) getChildAt(i);
                    if (!webVar.d) {
                        this.S0 = -1;
                        webVar.a(true);
                        ArrayList arrayList = this.B0;
                        bf8 bf8Var = webVar.a;
                        long j = webVar.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = webVar.c;
                            bf8Var.f1 = j;
                            bf8Var.d1 = arrayList2;
                            bf8Var.Y(0);
                        } else {
                            bf8Var.J0(0, j);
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
        veb vebVar;
        int size;
        qkb qkbVar;
        ArrayList arrayList2;
        int i2 = 0;
        if (this.A0 == j) {
            ArrayList arrayList3 = this.B0;
            if (arrayList3 != null) {
                if (arrayList != null && arrayList3.size() == arrayList.size()) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        if (!C((ArrayList) arrayList3.get(i3), (ArrayList) arrayList.get(i3))) {
                            break;
                        }
                    }
                    if (this.C0 == i) {
                        return;
                    }
                }
            }
        }
        if (this.A0 == j && this.C0 == i && (arrayList2 = this.B0) != null && arrayList != null && arrayList.size() > arrayList2.size()) {
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (C((ArrayList) arrayList2.get(i4), (ArrayList) arrayList.get(i4))) {
                }
            }
            z = true;
            this.A0 = j;
            this.B0 = arrayList;
            this.C0 = i;
            vebVar = this.D0;
            if (!z && vebVar != null) {
                vebVar.g();
                this.G0 = true;
                return;
            }
            setAdapter(null);
            setAdapter(vebVar);
            while (true) {
                size = arrayList.size();
                qkbVar = this.R0;
                if (i2 < size || ((ArrayList) arrayList.get(i2)).contains(Integer.valueOf(qkbVar.S0))) {
                    break;
                } else {
                    i2++;
                }
            }
            if (qkbVar.U0) {
                i2 = (arrayList.size() - 1) - i2;
            }
            setCurrentItem(i2);
            this.G0 = true;
        }
        z = false;
        this.A0 = j;
        this.B0 = arrayList;
        this.C0 = i;
        vebVar = this.D0;
        if (!z) {
        }
        setAdapter(null);
        setAdapter(vebVar);
        while (true) {
            size = arrayList.size();
            qkbVar = this.R0;
            if (i2 < size) {
                break;
            } else {
                break;
            }
            i2++;
        }
        if (qkbVar.U0) {
        }
        setCurrentItem(i2);
        this.G0 = true;
    }

    public final boolean E(boolean z) {
        qkb qkbVar = this.R0;
        boolean z2 = false;
        if (z) {
            int currentItem = getCurrentItem();
            ArrayList arrayList = this.B0;
            if (arrayList == null) {
                arrayList = this.E0;
            }
            if (currentItem < arrayList.size() - 1) {
                int currentItem2 = getCurrentItem() + 1;
                if (qkbVar.a && Build.VERSION.SDK_INT < 33) {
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
        if (qkbVar.a && Build.VERSION.SDK_INT < 33) {
            z2 = true;
        }
        x(currentItem3, !z2);
        return true;
    }

    public final void F() {
        for (int i = 0; i < getChildCount(); i++) {
            bf8 bf8Var = (bf8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            bf8Var.setActive(((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && !bf8Var.x3);
        }
    }

    public long getCurrentDialogId() {
        if (this.B0 != null) {
            return this.A0;
        }
        if (getCurrentItem() < this.E0.size()) {
            return ((Long) this.E0.get(getCurrentItem())).longValue();
        }
        return 0L;
    }

    public bf8 getCurrentPeerView() {
        for (int i = 0; i < getChildCount(); i++) {
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem()) {
                return (bf8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            }
        }
        return null;
    }

    public ArrayList<Long> getDialogIds() {
        return this.E0;
    }

    @Override // dff, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        return false;
    }

    @Override // dff, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.G0) {
            this.G0 = false;
            bf8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                xe8 xe8Var = this.F0;
                hkb hkbVar = (hkb) xe8Var;
                hkbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
            }
        }
        B();
        F();
    }

    @Override // dff, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.P0) {
            return motionEvent.getAction() == 0 || motionEvent.getAction() == 2;
        }
        return false;
    }

    public void setDelegate(xe8 xe8Var) {
        this.F0 = xe8Var;
    }

    public void setHorizontalProgressToDismiss(float f) {
        if (Math.abs(f) > 1.0f || this.U0 == f) {
            return;
        }
        this.U0 = f;
        setCameraDistance(getWidth() * 15);
        setPivotX(f < 0.0f ? getWidth() : 0.0f);
        setPivotY(getHeight() * 0.5f);
        setRotationY(f * 90.0f);
    }

    public void setKeyboardHeight(int i) {
        if (this.I0 != i) {
            this.I0 = i;
            bf8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.requestLayout();
            }
        }
    }

    public void setPaused(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            ((bf8) ((FrameLayout) getChildAt(i)).getChildAt(0)).setPaused(z);
        }
    }
}
