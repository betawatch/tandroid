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
import org.telegram.ui.Components.AnimatedArrowDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zf9 extends FrameLayout implements xue, ete {
    public final ave a;
    public final zf8 b;
    public final AnimatedArrowDrawable c;
    public final kg9 d;
    public final Paint e;
    public em0 f;
    public zh9 h;
    public boolean n;

    public zf9(Context context, ave aveVar) {
        super(context);
        this.e = new Paint();
        this.a = aveVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(eve.u0(eve.ml, aveVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new yo(this, (byte) 9));
        zf8 zf8Var = new zf8((byte) 6, context, this);
        this.b = zf8Var;
        zf8Var.setOnClickListener(new cl8(this, (byte) 15));
        addView(zf8Var, f2i.e(53, -1, 51));
        kg9 kg9Var = new kg9(context, aveVar);
        this.d = kg9Var;
        kg9Var.setAllowNewlines(false);
        kg9Var.setTextSize(1, yda.S0);
        kg9Var.setHint(md6.M0(2131753971, null));
        kg9Var.setPadding(0, pm.M(14.0f), 0, pm.M(12.66f));
        kg9Var.setListener(new mq6((Object) this, (byte) 18));
        kg9Var.setDelegate(new jx8((Object) this, (byte) 11));
        addView(kg9Var, f2i.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.ml));
        hashSet.add(Integer.valueOf(eve.ol));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zh9 zh9Var = this.h;
        fte textSelectionHelper = zh9Var != null ? zh9Var.a.getTextSelectionHelper() : null;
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

    public kg9 getEditText() {
        return this.d;
    }

    public em0 getRow() {
        return this.f;
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        kg9 kg9Var = this.d;
        Layout layout = kg9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new rf9(this, layout, kg9Var.getPaddingLeft() + kg9Var.getLeft(), kg9Var.getPaddingTop() + kg9Var.getTop(), (byte) 1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        em0 em0Var = this.f;
        if (em0Var != null) {
            oic oicVar = em0Var.b;
            if ((oicVar instanceof ejc) && ((ejc) oicVar).open) {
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

    @Override // xue
    public final void updateColors() {
        this.d.updateColors();
        int i = eve.ml;
        ave aveVar = this.a;
        int u0 = eve.u0(i, aveVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(eve.u0(eve.ol, aveVar));
    }
}
