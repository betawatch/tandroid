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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zw6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ hx6 b;

    public zw6(hx6 hx6Var, boolean z) {
        this.b = hx6Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        hx6 hx6Var = this.b;
        hx6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (hx6Var.w0) {
            hx6Var.x0 = true;
            return;
        }
        oy6 oy6Var = hx6Var.r;
        int i2 = hx6Var.R.getLayoutParams().height;
        hx6.o(-1, hx6Var.R);
        hx6Var.u(hx6Var.h());
        View decorView = hx6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(hx6Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        hx6.o(i2, hx6Var.R);
        if (!(hx6Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) hx6Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = hx6Var.k(bitmap.getWidth(), bitmap.getHeight());
            hx6Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = hx6Var.l(hx6Var.h());
        int size = hx6Var.X.size();
        int size2 = hx6Var.n() ? DesugarCollections.unmodifiableList(oy6Var.v).size() * hx6Var.f0 : 0;
        if (size > 0) {
            size2 += hx6Var.h0;
        }
        int min = Math.min(size2, hx6Var.g0);
        if (!hx6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (hx6Var.J.getMeasuredHeight() - hx6Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (hx6Var.R.getMeasuredHeight() + hx6Var.V.getLayoutParams().height >= hx6Var.K.getMeasuredHeight()) {
                hx6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            hx6Var.L.setVisibility(0);
            hx6.o(i, hx6Var.L);
        }
        if (!hx6Var.h() || max > height) {
            hx6Var.S.setVisibility(8);
        } else {
            hx6Var.S.setVisibility(0);
        }
        hx6Var.u(hx6Var.S.getVisibility() == 0);
        int l2 = hx6Var.l(hx6Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        hx6Var.R.clearAnimation();
        hx6Var.V.clearAnimation();
        hx6Var.K.clearAnimation();
        LinearLayout linearLayout = hx6Var.R;
        boolean z = this.a;
        if (z) {
            hx6Var.f(l2, linearLayout);
            hx6Var.f(min, hx6Var.V);
            hx6Var.f(height, hx6Var.K);
        } else {
            hx6.o(l2, linearLayout);
            hx6.o(min, hx6Var.V);
            hx6.o(height, hx6Var.K);
        }
        hx6.o(rect.height(), hx6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(oy6Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = hx6Var.X;
        if (isEmpty) {
            arrayList.clear();
            hx6Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            hx6Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = hx6Var.V;
            gx6 gx6Var = hx6Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = gx6Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = hx6Var.s;
            OverlayListView overlayListView2 = hx6Var.V;
            gx6 gx6Var2 = hx6Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = gx6Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = hx6Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        hx6Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(hx6Var.X);
        hashSet2.removeAll(unmodifiableList);
        hx6Var.Z = hashSet2;
        hx6Var.X.addAll(0, hx6Var.Y);
        hx6Var.X.removeAll(hx6Var.Z);
        hx6Var.W.notifyDataSetChanged();
        if (z && hx6Var.v0) {
            if (hx6Var.Z.size() + hx6Var.Y.size() > 0) {
                hx6Var.V.setEnabled(false);
                hx6Var.V.requestLayout();
                hx6Var.w0 = true;
                hx6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new bx6(hx6Var, hashMap, hashMap2));
                return;
            }
        }
        hx6Var.Y = null;
        hx6Var.Z = null;
    }
}
