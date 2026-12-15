// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.mediarouter.app.OverlayListView;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ f17 b;

    public x07(f17 f17Var, boolean z) {
        this.b = f17Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        f17 f17Var = this.b;
        f17Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (f17Var.w0) {
            f17Var.x0 = true;
            return;
        }
        m27 m27Var = f17Var.r;
        int i2 = f17Var.R.getLayoutParams().height;
        f17.o(-1, f17Var.R);
        f17Var.u(f17Var.h());
        View decorView = f17Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(f17Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        f17.o(i2, f17Var.R);
        if (!(f17Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) f17Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = f17Var.k(bitmap.getWidth(), bitmap.getHeight());
            f17Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = f17Var.l(f17Var.h());
        int size = f17Var.X.size();
        int size2 = f17Var.n() ? DesugarCollections.unmodifiableList(m27Var.v).size() * f17Var.f0 : 0;
        if (size > 0) {
            size2 += f17Var.h0;
        }
        int min = Math.min(size2, f17Var.g0);
        if (!f17Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (f17Var.J.getMeasuredHeight() - f17Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (f17Var.R.getMeasuredHeight() + f17Var.V.getLayoutParams().height >= f17Var.K.getMeasuredHeight()) {
                f17Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            f17Var.L.setVisibility(0);
            f17.o(i, f17Var.L);
        }
        if (!f17Var.h() || max > height) {
            f17Var.S.setVisibility(8);
        } else {
            f17Var.S.setVisibility(0);
        }
        f17Var.u(f17Var.S.getVisibility() == 0);
        int l2 = f17Var.l(f17Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        f17Var.R.clearAnimation();
        f17Var.V.clearAnimation();
        f17Var.K.clearAnimation();
        LinearLayout linearLayout = f17Var.R;
        boolean z = this.a;
        if (z) {
            f17Var.f(l2, linearLayout);
            f17Var.f(min, f17Var.V);
            f17Var.f(height, f17Var.K);
        } else {
            f17.o(l2, linearLayout);
            f17.o(min, f17Var.V);
            f17.o(height, f17Var.K);
        }
        f17.o(rect.height(), f17Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(m27Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = f17Var.X;
        if (isEmpty) {
            arrayList.clear();
            f17Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            f17Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = f17Var.V;
            e17 e17Var = f17Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = e17Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = f17Var.s;
            OverlayListView overlayListView2 = f17Var.V;
            e17 e17Var2 = f17Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = e17Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = f17Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        f17Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(f17Var.X);
        hashSet2.removeAll(unmodifiableList);
        f17Var.Z = hashSet2;
        f17Var.X.addAll(0, f17Var.Y);
        f17Var.X.removeAll(f17Var.Z);
        f17Var.W.notifyDataSetChanged();
        if (z && f17Var.v0) {
            if (f17Var.Z.size() + f17Var.Y.size() > 0) {
                f17Var.V.setEnabled(false);
                f17Var.V.requestLayout();
                f17Var.w0 = true;
                f17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new z07(f17Var, hashMap, hashMap2));
                return;
            }
        }
        f17Var.Y = null;
        f17Var.Z = null;
    }
}
