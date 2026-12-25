// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class xbd extends o4d {
    public boolean c0;
    public final wbd d0;
    public final /* synthetic */ ArrayList e0;
    public final /* synthetic */ b f0;
    public final /* synthetic */ int g0;
    public final /* synthetic */ Rect h0;
    public final /* synthetic */ View[] i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [wbd] */
    public xbd(Context context, z6c z6cVar, final ArrayList arrayList, final b bVar, int i, Rect rect, View[] viewArr) {
        super(context, z6cVar);
        this.e0 = arrayList;
        this.f0 = bVar;
        this.g0 = i;
        this.h0 = rect;
        this.i0 = viewArr;
        this.d0 = new r28() { // from class: wbd
            @Override // r28
            public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = bVar.c;
                c[] cVarArr = c.U;
                IdentityHashMap identityHashMap = new IdentityHashMap();
                HashMap hashMap = new HashMap();
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    c.N(identityHashMap, hashMap, i4, (TL_wallet.walletTransaction) arrayList2.get(i4), true);
                }
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList3.get(i5);
                    i5++;
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                    TreeSet treeSet = (TreeSet) identityHashMap.get(wallettransaction);
                    int intValue = (treeSet == null || treeSet.isEmpty()) ? -1 : ((Integer) treeSet.first()).intValue();
                    ArrayList C0 = c.C0(wallettransaction);
                    int size2 = C0.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = C0.get(i6);
                        i6++;
                        TreeSet treeSet2 = (TreeSet) hashMap.get((String) obj2);
                        if (treeSet2 != null && !treeSet2.isEmpty()) {
                            int intValue2 = ((Integer) treeSet2.first()).intValue();
                            intValue = intValue < 0 ? intValue2 : Math.min(intValue, intValue2);
                        }
                    }
                    if (intValue >= 0) {
                        TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) arrayList2.get(intValue);
                        if (wallettransaction2 != wallettransaction) {
                            c.N(identityHashMap, hashMap, intValue, wallettransaction2, false);
                            arrayList2.set(intValue, wallettransaction);
                            c.N(identityHashMap, hashMap, intValue, wallettransaction, true);
                        }
                    } else {
                        arrayList2.add(wallettransaction);
                        c.N(identityHashMap, hashMap, arrayList2.size() - 1, wallettransaction, true);
                    }
                }
            }
        };
    }

    @Override // o4d
    public final void F(View view, float f) {
        view.setTranslationX(f);
        if (getMeasuredWidth() > 0) {
            float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
            view.setTranslationX(f - ((2.0f * i) * this.h0.left));
            view.setPivotX(i > 0.0f ? 0.0f : view.getMeasuredWidth());
            view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
            view.setScaleX(1.0f - Math.abs(0.25f * i));
            view.setRotationY(10.0f * i);
            ded dedVar = (ded) view.findViewWithTag(ded.class);
            if (dedVar != null) {
                boolean z = this.c0;
                long nanoTime = System.nanoTime();
                if (!dedVar.W) {
                    dedVar.W = true;
                    dedVar.R = i;
                    dedVar.V = nanoTime;
                    return;
                }
                float f2 = i - dedVar.R;
                dedVar.R = i;
                if (!z) {
                    dedVar.U = 0.0f;
                    dedVar.V = nanoTime;
                } else if (f2 != 0.0f) {
                    float y = jz6.y(nanoTime - dedVar.V, 1.0E9f, 0.033333335f, 0.008333334f);
                    dedVar.V = nanoTime;
                    float f3 = f2 / y;
                    float M = (-(f3 - dedVar.U)) * cn.M(140.0f);
                    dedVar.U = f3;
                    if (dedVar.S == null) {
                        h8b h8bVar = new h8b(dedVar, h8b.o);
                        dedVar.S = h8bVar;
                        i8b i8bVar = new i8b(0.0f);
                        i8bVar.a(0.32f);
                        i8bVar.b(300.0f);
                        h8bVar.m = i8bVar;
                        dedVar.S.b(new ydd(dedVar, (byte) 1));
                    }
                    float y2 = bxb.y(dedVar.T, M, cn.M(1600.0f), -cn.M(1600.0f));
                    dedVar.T = y2;
                    h8b h8bVar2 = dedVar.S;
                    h8bVar2.a = y2;
                    h8bVar2.c(0.0f);
                }
                if (f2 != 0.0f) {
                    dedVar.b0 = Math.max(-720.0f, Math.min(720.0f, dedVar.b0 - (f2 * 300.0f)));
                    if (dedVar.d0 || !dedVar.n) {
                        return;
                    }
                    dedVar.d0 = true;
                    dedVar.c0 = 0L;
                    Choreographer.getInstance().postFrameCallback(dedVar.e0);
                }
            }
        }
    }

    public final void L() {
        if (this.b >= this.e0.size() - 2) {
            b bVar = this.f0;
            if (bVar.l || bVar.i) {
                return;
            }
            bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Rect rect = this.h0;
        canvas.clipRect(rect.left, -getHeight(), getWidth() - rect.right, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = true;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // o4d
    public final float getAvailableTranslationX() {
        int measuredWidth = getMeasuredWidth();
        Rect rect = this.h0;
        return Math.max(1, (measuredWidth - rect.left) - rect.right);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.g0).b(this.d0, v28.j4);
        L();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.g0).n(this.d0, v28.j4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = getViewPages()[0];
        if (view != null) {
            view.measure(i, 0);
            int measuredHeight = view.getMeasuredHeight();
            View view2 = getViewPages()[1];
            if (view2 != null && view2.getVisibility() == 0 && getMeasuredWidth() > 0) {
                view2.measure(i, 0);
                measuredHeight = cn.Y1(Utilities.i(Math.abs(view.getTranslationX()) / getAvailableTranslationX(), 1.0f, 0.0f), measuredHeight, view2.getMeasuredHeight());
            }
            i2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // o4d
    public final void t(View view, View view2, int i, int i2) {
        requestLayout();
        View childAt = ((FrameLayout) view).getChildAt(0);
        if (childAt != null && (childAt.getTag() instanceof Runnable)) {
            ((Runnable) childAt.getTag()).run();
        }
        L();
        u51 u51Var = u51.x;
        if (u51Var != null) {
            u51Var.c(0L, false);
        }
    }

    @Override // o4d
    public final void w(boolean z) {
        requestLayout();
        View view = this.i0[0];
        if (view != null) {
            view.invalidate();
        }
    }
}
