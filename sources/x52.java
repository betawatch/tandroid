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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x52 extends t02 {
    public static final HashMap n0 = new HashMap();
    public ave M;
    public pv N;
    public h66 O;
    public w52 P;
    public UndoView Q;
    public TextView R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float a0;
    public u52 b0;
    public boolean c0;
    public ValueAnimator d0;
    public float e0;
    public Drawable f0;
    public ViewPropertyAnimator g0;
    public ChatAttachAlertPhotoLayout h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean l0;
    public boolean m0;

    /* JADX INFO: Access modifiers changed from: private */
    public int getColumnWidth() {
        f12 f12Var = this.d;
        tz tzVar = f12Var.i3;
        int i = tzVar.i - tzVar.h;
        if (i <= 0) {
            i = f12Var.j0 - (f12Var.w << 1);
        }
        return Math.max(1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGroupHeightUnit() {
        f12 f12Var = this.d;
        return Math.max(1, Math.max(f12Var.j0, f12Var.k0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        iu1 iu1Var = this.d.C0;
        if (iu1Var != null) {
            return iu1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        f12 f12Var = this.d;
        int i = f12Var.m() ? 16 : f12Var.o() ? 6 : 12;
        if (currentItemTop < f12Var.N0()) {
            currentItemTop -= pm.M((1.0f - (currentItemTop / f12Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.k0 = TLObject.FLAG_31;
            this.O.g1(0, 0);
        } else {
            if (i <= pm.M(7.0f)) {
                i = -2147483647;
            }
            this.k0 = i;
            requestLayout();
        }
    }

    @Override // t02
    public final void B() {
        vp6 vp6Var;
        this.b0 = null;
        UndoView undoView = this.Q;
        if (undoView != null) {
            undoView.d(false, 0);
        }
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((v52) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                u52 u52Var = (u52) obj2;
                if (u52Var.e && (vp6Var = u52Var.b) != null) {
                    vp6Var.R = false;
                }
            }
        }
    }

    @Override // t02
    public final void C() {
        this.i0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33.j);
        this.g0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            g0();
        }
        this.P.i(this.h0, true);
    }

    @Override // t02
    public final void I(int i) {
        try {
            this.d.s1.I(i);
        } catch (Exception unused) {
        }
    }

    @Override // t02
    public final void M(int i, int i2) {
        int i3;
        pv pvVar = this.N;
        this.l0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        f12 f12Var = this.d;
        layoutParams.topMargin = f12Var.N0();
        if (f12Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.j0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.j0 = i3;
        }
        int M = i3 - pm.M(52.0f);
        this.j0 = M;
        if (M < 0) {
            this.j0 = 0;
        }
        if (pvVar.getPaddingTop() != this.j0 || pvVar.getPaddingBottom() != this.f) {
            pvVar.y1(pvVar.getPaddingLeft(), this.j0, pvVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.k0;
        if (i4 != Integer.MIN_VALUE) {
            this.O.g1(0, i4 == -2147483647 ? -this.j0 : Math.min(0, (i4 - layoutParams.topMargin) - this.j0));
        }
        this.R.setTextSize(f12Var.l() ? 18.0f : 20.0f);
        this.l0 = false;
    }

    @Override // t02
    public final void O(int i) {
        f12 f12Var = this.d;
        if (i > 1) {
            f12Var.t2.T(0);
        } else {
            f12Var.t2.u(0);
        }
    }

    @Override // t02
    public final void T(t02 t02Var) {
        w52 w52Var = this.P;
        this.i0 = true;
        if (t02Var instanceof ChatAttachAlertPhotoLayout) {
            this.h0 = (ChatAttachAlertPhotoLayout) t02Var;
            w52Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
            w52Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            w52Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            w52Var.c();
            w52Var.requestLayout();
            setAnchor(t02Var.getCurrentItemTop());
            postDelayed(new ko1(this, (byte) 28), 250L);
            w52Var.i(this.h0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33.f);
        this.g0 = interpolator;
        interpolator.start();
        this.d.D(true);
    }

    @Override // t02
    public final void V() {
        this.N.E0(0);
    }

    @Override // t02
    public final boolean X() {
        return true;
    }

    @Override // t02
    public final void b0(wr wrVar) {
        wrVar.a(getWallpaperTop());
    }

    @Override // t02
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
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
        f12 f12Var = this.d;
        if (f12Var.C0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), f12Var.k0 + wallpaperTop);
        wallpaper.draw(canvas);
        return true;
    }

    @Override // t02
    public final void f(Canvas canvas, RectF rectF) {
        boolean e0 = e0(canvas);
        super.f(canvas, rectF);
        if (e0) {
            canvas.restore();
        }
    }

    public final void g0() {
        f12 f12Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A1.setIcon(R.drawable.msg_view_file);
            f12Var.s1.A1.setText(md6.M0(2131753910, null));
            f12Var.s1.A1.setRightIcon(R.drawable.msg_arrowright);
        }
    }

    @Override // t02
    public int getCurrentItemTop() {
        pv pvVar = this.N;
        if (pvVar.getChildCount() <= 0) {
            pvVar.setTopGlowOffset(pvVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = pvVar.getChildAt(0);
        k79 k79Var = (k79) pvVar.J(childAt);
        int top = childAt.getTop();
        int M = pm.M(8.0f);
        if (top < pm.M(8.0f) || k79Var == null || k79Var.b() != 0) {
            top = M;
        }
        pvVar.setTopGlowOffset(top);
        return top;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // t02
    public a12 getHeaderSpec() {
        a12 headerSpec = super.getHeaderSpec();
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        this.d.b0(headerSpec, true);
        return headerSpec;
    }

    @Override // t02
    public RecyclerView getKeyboardList() {
        return this.N;
    }

    @Override // t02
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    public float getPreviewScale() {
        return !this.d.o() ? 0.8f : 0.45f;
    }

    @Override // t02
    public int getSelectedItemsCount() {
        r52 r52Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.P.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            v52 v52Var = (v52) arrayList2.get(i2);
            if (v52Var != null && (r52Var = v52Var.k) != null && (arrayList = (ArrayList) r52Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    public final void h0() {
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((v52) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                u52 u52Var = (u52) obj2;
                RectF b = u52Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                u52Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = u52Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    u52Var.v.recycle();
                }
                u52Var.v = createBitmap;
                u52Var.w = 0.0f;
                u52Var.O.z.invalidate();
            }
        }
    }

    @Override // t02
    public final boolean k() {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w52 w52Var = this.P;
        super.onLayout(z, i, i2, i3, i4);
        if (this.k0 != Integer.MIN_VALUE && this.N.getChildCount() > 0) {
            this.k0 = TLObject.FLAG_31;
        }
        boolean z2 = !this.d.o();
        if (this.m0 != z2) {
            this.m0 = z2;
            int size = w52Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                v52 v52Var = (v52) w52Var.b.get(i5);
                if (((ArrayList) v52Var.k.f).size() == 1) {
                    v52Var.b(v52Var.k, true);
                }
            }
        }
    }

    @Override // t02
    public final int r() {
        return 1;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.l0) {
            return;
        }
        super.requestLayout();
    }

    @Override // t02
    public final boolean s() {
        this.d.s1(false);
        return true;
    }
}
