// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v72 extends p22 {
    public static final HashMap k0 = new HashMap();
    public ewb J;
    public bv K;
    public pa6 L;
    public u72 M;
    public UndoView N;
    public TextView O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public s72 V;
    public boolean W;
    public ValueAnimator a0;
    public float b0;
    public Drawable c0;
    public ViewPropertyAnimator d0;
    public ChatAttachAlertPhotoLayout e0;
    public boolean f0;
    public int g0;
    public int h0;
    public boolean i0;
    public boolean j0;

    /* JADX INFO: Access modifiers changed from: private */
    public int getColumnWidth() {
        b32 b32Var = this.d;
        hz hzVar = b32Var.f3;
        int i = hzVar.i - hzVar.h;
        if (i <= 0) {
            i = b32Var.g0 - (b32Var.w << 1);
        }
        return Math.max(1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGroupHeightUnit() {
        b32 b32Var = this.d;
        return Math.max(1, Math.max(b32Var.g0, b32Var.h0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        fw1 fw1Var = this.d.z0;
        if (fw1Var != null) {
            return fw1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        b32 b32Var = this.d;
        int i = b32Var.m() ? 16 : b32Var.o() ? 6 : 12;
        if (currentItemTop < b32Var.N0()) {
            currentItemTop -= am.M((1.0f - (currentItemTop / b32Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.h0 = TLObject.FLAG_31;
            this.L.g1(0, 0);
        } else {
            if (i <= am.M(7.0f)) {
                i = -2147483647;
            }
            this.h0 = i;
            requestLayout();
        }
    }

    @Override // p22
    public final void B() {
        vt6 vt6Var;
        this.V = null;
        UndoView undoView = this.N;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.M.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((t72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                s72 s72Var = (s72) obj2;
                if (s72Var.e && (vt6Var = s72Var.b) != null) {
                    vt6Var.R = false;
                }
            }
        }
    }

    @Override // p22
    public final void C() {
        this.f0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63.j);
        this.d0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            f0();
        }
        this.M.i(this.e0, true);
    }

    @Override // p22
    public final void J(int i) {
        try {
            this.d.p1.J(i);
        } catch (Exception unused) {
        }
    }

    @Override // p22
    public final void N(int i, int i2) {
        int i3;
        bv bvVar = this.K;
        this.i0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        b32 b32Var = this.d;
        layoutParams.topMargin = b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.g0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.g0 = i3;
        }
        int M = i3 - am.M(52.0f);
        this.g0 = M;
        if (M < 0) {
            this.g0 = 0;
        }
        if (bvVar.getPaddingTop() != this.g0 || bvVar.getPaddingBottom() != this.f) {
            bvVar.x1(bvVar.getPaddingLeft(), this.g0, bvVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.h0;
        if (i4 != Integer.MIN_VALUE) {
            this.L.g1(0, i4 == -2147483647 ? -this.g0 : Math.min(0, (i4 - layoutParams.topMargin) - this.g0));
        }
        this.O.setTextSize(b32Var.l() ? 18.0f : 20.0f);
        this.i0 = false;
    }

    @Override // p22
    public final void P(int i) {
        b32 b32Var = this.d;
        if (i > 1) {
            b32Var.q2.S(0);
        } else {
            b32Var.q2.u(0);
        }
    }

    @Override // p22
    public final void T(p22 p22Var) {
        u72 u72Var = this.M;
        this.f0 = true;
        if (p22Var instanceof ChatAttachAlertPhotoLayout) {
            this.e0 = (ChatAttachAlertPhotoLayout) p22Var;
            u72Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
            u72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            u72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            u72Var.c();
            u72Var.requestLayout();
            setAnchor(p22Var.getCurrentItemTop());
            postDelayed(new jp1(this, (byte) 26), 250L);
            u72Var.i(this.e0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63.f);
        this.d0 = interpolator;
        interpolator.start();
        this.d.E(true);
    }

    @Override // p22
    public final void V() {
        this.K.C0(0);
    }

    @Override // p22
    public final boolean X() {
        return true;
    }

    @Override // p22
    public final void b0(hr hrVar) {
        hrVar.a(getWallpaperTop());
    }

    @Override // p22
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.c(editable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e0 = e0(canvas);
        super.dispatchDraw(canvas);
        if (e0) {
            canvas.restore();
        }
    }

    public final boolean e0(Canvas canvas) {
        Drawable wallpaper;
        b32 b32Var = this.d;
        if (b32Var.z0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), b32Var.h0 + wallpaperTop);
        wallpaper.draw(canvas);
        return true;
    }

    @Override // p22
    public final void f(Canvas canvas, RectF rectF) {
        boolean e0 = e0(canvas);
        super.f(canvas, rectF);
        if (e0) {
            canvas.restore();
        }
    }

    public final void f0() {
        b32 b32Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r1.setIcon(R.drawable.msg_view_file);
            b32Var.p1.r1.setText(jh6.M0(2131753942, null));
            b32Var.p1.r1.setRightIcon(R.drawable.msg_arrowright);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.M.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((t72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                s72 s72Var = (s72) obj2;
                RectF b = s72Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                s72Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = s72Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    s72Var.v.recycle();
                }
                s72Var.v = createBitmap;
                s72Var.w = 0.0f;
                s72Var.O.z.invalidate();
            }
        }
    }

    @Override // p22
    public int getCurrentItemTop() {
        bv bvVar = this.K;
        if (bvVar.getChildCount() <= 0) {
            bvVar.setTopGlowOffset(bvVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = bvVar.getChildAt(0);
        ie9 ie9Var = (ie9) bvVar.H(childAt);
        int top = childAt.getTop();
        int M = am.M(8.0f);
        if (top < am.M(8.0f) || ie9Var == null || ie9Var.b() != 0) {
            top = M;
        }
        bvVar.setTopGlowOffset(top);
        return top;
    }

    @Override // p22
    public int getFirstOffset() {
        return am.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public w22 getHeaderSpec() {
        w22 headerSpec = super.getHeaderSpec();
        TextView textView = this.O;
        headerSpec.a = textView != null ? textView.getText() : null;
        this.d.c0(headerSpec, true);
        return headerSpec;
    }

    @Override // p22
    public RecyclerView getKeyboardList() {
        return this.K;
    }

    @Override // p22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    public float getPreviewScale() {
        return !this.d.o() ? 0.8f : 0.45f;
    }

    @Override // p22
    public int getSelectedItemsCount() {
        p72 p72Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.M.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t72 t72Var = (t72) arrayList2.get(i2);
            if (t72Var != null && (p72Var = t72Var.k) != null && (arrayList = (ArrayList) p72Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    @Override // p22
    public final boolean k() {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u72 u72Var = this.M;
        super.onLayout(z, i, i2, i3, i4);
        if (this.h0 != Integer.MIN_VALUE && this.K.getChildCount() > 0) {
            this.h0 = TLObject.FLAG_31;
        }
        boolean z2 = !this.d.o();
        if (this.j0 != z2) {
            this.j0 = z2;
            int size = u72Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                t72 t72Var = (t72) u72Var.b.get(i5);
                if (((ArrayList) t72Var.k.f).size() == 1) {
                    t72Var.b(t72Var.k, true);
                }
            }
        }
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }

    @Override // p22
    public final boolean s() {
        this.d.s1(false);
        return true;
    }
}
