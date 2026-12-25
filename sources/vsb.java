// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class vsb extends ScrollView implements w6c {
    public final io H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public int O;
    public boolean P;
    public final z6c a;
    public final n7 b;
    public final int c;
    public final mka d;
    public final ArrayList e;
    public hp5 f;
    public final jsb h;
    public boolean n;
    public cxc r;
    public final io s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public vsb(Context context, z6c z6cVar, jsb jsbVar) {
        super(context);
        this.e = new ArrayList();
        k93 k93Var = k93.h;
        this.s = new io(this, 0L, 300L, k93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new io(this, 0L, 300L, k93Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = z6cVar;
        this.h = jsbVar;
        setVerticalScrollBarEnabled(false);
        cn.y3(this, d7c.v0(null, d7c.X5, false));
        mka mkaVar = new mka(this, context);
        this.d = mkaVar;
        addView(mkaVar, eff.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        f8c.l(n7Var, 34, d7c.Gi, z6cVar);
        f8c.X(n7Var, d7c.A6, z6cVar);
        int i = d7c.Hi;
        f8c.l(n7Var, 30, i, z6cVar);
        f8c.l(n7Var, 36, i, z6cVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | v28.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((uo6.a0 ? 5 : 3) | 16);
        mkaVar.addView(n7Var);
        n7Var.setHintText(uo6.M0(2131745398, null));
        this.c = (int) n7Var.getPaint().measureText(uo6.M0(2131745398, null));
        n7Var.addTextChangedListener(new ms6(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, v28.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), cn.M(8.0f) + r0, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - cn.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - cn.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = hd9.v(20.0f, this.M, rect.top);
        rect.bottom = hd9.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        mka mkaVar = this.d;
        if (mkaVar != null) {
            mkaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(cxc cxcVar) {
        this.r = cxcVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override // w6c
    public final void updateColors() {
        z6c z6cVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(d7c.u0(d7c.Gi, z6cVar));
                int i = d7c.Hi;
                n7Var.setCursorColor(d7c.u0(i, z6cVar));
                n7Var.setHandlesColor(d7c.u0(i, z6cVar));
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        cn.y3(this, d7c.v0(null, d7c.X5, false));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
