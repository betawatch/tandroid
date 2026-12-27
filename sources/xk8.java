// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xk8 extends FrameLayout {
    public int H;
    public int I;
    public hk8 J;
    public eo0 K;
    public eo0 L;
    public boolean M;
    private Path N;
    public int O;
    public final cw a;
    public final xh6 b;
    public final jt c;
    public int d;
    public final go e;
    public final ArrayList f;
    public jk8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public xk8(Context context, krd krdVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.N = new Path();
        this.O = TLObject.FLAG_31;
        cw cwVar = new cw(this, context, krdVar, (byte) 28);
        this.a = cwVar;
        cwVar.setClipToPadding(false);
        cwVar.setClipChildren(false);
        cwVar.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        cwVar.setOverScrollMode(2);
        cwVar.setHorizontalScrollBarEnabled(false);
        cwVar.setItemAnimator(null);
        xh6 xh6Var = new xh6(0, false);
        this.b = xh6Var;
        cwVar.setLayoutManager(xh6Var);
        jt jtVar = new jt(this, (byte) 6);
        this.c = jtVar;
        cwVar.setAdapter(jtVar);
        cwVar.setOnItemClickListener(new uo4(this, (byte) 19));
        addView(cwVar, tzg.e(-1, -1, e38.D1));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new go(cwVar, 0L, 320L, d93.h);
    }

    public final void a(int i, boolean z) {
        int i2 = this.d;
        this.d = i;
        if (!z) {
            this.e.f(true, i);
        }
        b(i2);
        if (i != i2) {
            b(i);
        }
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        cw cwVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                cwVar.E0(j);
            } else {
                cwVar.B0(j);
            }
        }
        cwVar.invalidate();
    }

    public final void b(int i) {
        View m = this.b.m(i);
        if (m instanceof TextView) {
            ((TextView) m).setTextColor(i == this.d ? this.I : this.H);
            m.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sx3.g(this.K, 0, 0, getWidth(), getHeight());
        sx3.g(this.L, 0, 0, getWidth(), getHeight());
        (this.M ? this.L : this.K).draw(canvas);
        canvas.save();
        canvas.clipPath(this.N);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = an.M(3.0f);
        this.N.rewind();
        float f = M;
        this.N.addRoundRect(f, f, i - M, i2 - M, an.M(18.0f) - M, an.M(18.0f) - M, Path.Direction.CW);
    }
}
