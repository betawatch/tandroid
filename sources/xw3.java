// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xw3 extends a89 {
    public static final /* synthetic */ int r3 = 0;
    public ox6 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final yq p3;
    public final PorterDuffColorFilter q3;

    public xw3(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new yq((a89) this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void I1(int i, int i2) {
        if (this.i3 == null || !(getLayoutManager() instanceof z85)) {
            return;
        }
        z85 z85Var = (z85) getLayoutManager();
        View m = z85Var.m(i);
        int K0 = z85Var.K0();
        if ((m == null && Math.abs(i - K0) > z85Var.J * 9.0f) || !yda.c()) {
            this.i3.b = z85Var.K0() < i ? 0 : 1;
            this.i3.g(i, i2, false, false);
        } else {
            vw3 vw3Var = new vw3((byte) 0, getContext(), this);
            vw3Var.a = i;
            vw3Var.p = i2;
            z85Var.v0(vw3Var);
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        yq yqVar;
        ArrayList arrayList2;
        en enVar;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        float f = 0.0f;
        canvas.clipRect(0.0f, this.k3, getWidth(), this.l3);
        if (!this.j3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.I1;
        if (!rect.isEmpty()) {
            this.F1.setBounds(rect);
            canvas.save();
            dt2 dt2Var = this.q2;
            if (dt2Var != null) {
                dt2Var.accept(canvas);
            }
            this.F1.draw(canvas);
            canvas.restore();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.n3;
            int size = sparseArray.size();
            arrayList = this.o3;
            if (i3 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i3);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i3++;
        }
        sparseArray.clear();
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= getChildCount()) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof ww3) {
                ww3 ww3Var = (ww3) childAt;
                if (ww3Var.getY() < this.l3 && ww3Var.getY() + ww3Var.getHeight() > this.k3) {
                    int y = this.m3 ? (int) ww3Var.getY() : ww3Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) vd4.o(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(ww3Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            yqVar = this.p3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList5 = (ArrayList) sparseArray.valueAt(i5);
            ww3 ww3Var2 = (ww3) arrayList5.get(i2);
            yqVar.c = arrayList5;
            canvas.save();
            canvas.translate(ww3Var2.getLeft(), ww3Var2.getY());
            yqVar.b = ww3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (ww3Var2.getLeft() << i);
            int measuredHeight = ww3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((xw3) yqVar.d).q3;
                if (((ArrayList) yqVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) yqVar.c).size();
                        arrayList2 = (ArrayList) yqVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        ww3 ww3Var3 = (ww3) arrayList2.get(i6);
                        ww3Var3.getClass();
                        en enVar2 = ww3Var3.d;
                        ImageReceiver imageReceiver = enVar2 != null ? enVar2.k : ww3Var3.f;
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(ww3Var3.getAlpha());
                            en enVar3 = ww3Var3.d;
                            if (enVar3 != null) {
                                enVar3.setColorFilter(porterDuffColorFilter);
                            }
                            ww3Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                ww3Var3.n.x().R(currentTimeMillis);
                            }
                            if (ww3Var3.n.l() != null) {
                                ww3Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-yqVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) yqVar.c).size()) {
                            ww3 ww3Var4 = (ww3) ((ArrayList) yqVar.c).get(i7);
                            ww3Var4.getClass();
                            float scale = ww3Var4.getScale();
                            float alpha2 = ww3Var4.getAlpha() * alpha;
                            Rect rect2 = pm.Q;
                            int i8 = i7;
                            rect2.set(ww3Var4.getPaddingLeft() + ((int) ww3Var4.getX()), ww3Var4.getPaddingTop(), (ww3Var4.getWidth() + ((int) ww3Var4.getX())) - ww3Var4.getPaddingRight(), ww3Var4.getHeight() - ww3Var4.getPaddingBottom());
                            en enVar4 = ww3Var4.d;
                            if (enVar4 != null) {
                                enVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = ww3Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.h0(rect2);
                            }
                            if (porterDuffColorFilter != null && (enVar = ww3Var4.d) != null) {
                                enVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                yq.o(canvas, enVar4, ww3Var4, alpha2);
                                canvas.restore();
                            } else {
                                yq.o(canvas, enVar4, ww3Var4, alpha2);
                            }
                            i7 = i8 + 1;
                        }
                        canvas.restore();
                    }
                }
            }
            canvas.restore();
            i5++;
            i2 = 0;
            f = 0.0f;
            i = 1;
        }
        yqVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof ww3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
                canvas.save();
                canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                childAt2.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
        canvas.restoreToCount(saveCount);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void setLayoutManager(k89 k89Var) {
        super.setLayoutManager(k89Var);
        this.i3 = null;
        if (k89Var instanceof h66) {
            ox6 ox6Var = new ox6(this, (h66) k89Var);
            this.i3 = ox6Var;
            ox6Var.d = new uw3(this, (byte) 0);
            ox6Var.i = new ur3(this, (byte) 4);
        }
    }
}
