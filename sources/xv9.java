// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xv9 extends FrameLayout implements ypd, god {
    public final bqd a;
    public final v69 b;
    public final AnimatedArrowDrawable c;
    public final jw9 d;
    public final Paint e;
    public jn0 f;
    public dy9 h;
    public boolean n;

    public xv9(Context context, bqd bqdVar) {
        super(context);
        this.e = new Paint();
        this.a = bqdVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(fqd.u0(fqd.ml, bqdVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new jp(this, (byte) 9));
        v69 v69Var = new v69((byte) 2, context, this);
        this.b = v69Var;
        v69Var.setOnClickListener(new py8(this, (byte) 15));
        addView(v69Var, hyg.e(53, -1, 51));
        jw9 jw9Var = new jw9(context, bqdVar);
        this.d = jw9Var;
        jw9Var.setAllowNewlines(false);
        jw9Var.setTextSize(1, pwa.S0);
        jw9Var.setHint(oo6.M0(2131753971, null));
        jw9Var.setPadding(0, an.M(14.0f), 0, an.M(12.66f));
        jw9Var.setListener(new uv9(this));
        jw9Var.setDelegate(new uj9((Object) this, (byte) 5));
        addView(jw9Var, hyg.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.ml));
        hashSet.add(Integer.valueOf(fqd.ol));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dy9 dy9Var = this.h;
        hod textSelectionHelper = dy9Var != null ? dy9Var.a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            if (this.d.getLayout() != null) {
                canvas.save();
                canvas.translate(r1.getPaddingLeft() + r1.getLeft(), r1.getPaddingTop() + r1.getTop());
                textSelectionHelper.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        jw9 jw9Var = this.d;
        Layout layout = jw9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new vv9(this, layout, jw9Var.getPaddingLeft() + jw9Var.getLeft(), jw9Var.getPaddingTop() + jw9Var.getTop()));
    }

    public jw9 getEditText() {
        return this.d;
    }

    public jn0 getRow() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jn0 jn0Var = this.f;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockDetails) && ((TL_iv.pageBlockDetails) pageBlock).open) {
                return;
            }
        }
        canvas.drawRect(0.0f, r0 - 1, getMeasuredWidth(), getMeasuredHeight(), this.e);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setLocked(boolean z) {
        this.d.setLocked(z);
    }

    @Override // ypd
    public final void updateColors() {
        this.d.updateColors();
        int i = fqd.ml;
        bqd bqdVar = this.a;
        int u0 = fqd.u0(i, bqdVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(fqd.u0(fqd.ol, bqdVar));
    }
}
